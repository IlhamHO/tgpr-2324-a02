package tgpr.tricount.view;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.gui2.menu.Menu;
import com.googlecode.lanterna.gui2.menu.MenuBar;
import com.googlecode.lanterna.gui2.menu.MenuItem;
import com.googlecode.lanterna.input.KeyStroke;
import tgpr.framework.*;
import tgpr.tricount.controller.AddTricountController;
import tgpr.tricount.controller.EditTricountController;
import tgpr.tricount.controller.ListTricountsController;
import tgpr.tricount.controller.ViewTricountController;
import tgpr.tricount.model.Tricount;
import tgpr.tricount.model.User;

import static tgpr.framework.Controller.navigateTo;
import static tgpr.tricount.model.Security.*;

import tgpr.tricount.model.Security;
import tgpr.tricount.model.Tricount;
import tgpr.tricount.model.User;

import java.util.List;
import java.util.function.Consumer;

public class ListTricountsView extends BasicWindow {
    //ATTRIBUTES
    private final ListTricountsController controller;

    //GRAPHICAL ELEMENTS
        //ROOT PANEL
        private Panel root = Panel.verticalPanel(1);

        //MENU
        private final Menu menuFile = new Menu("File");

        //Filter Line
        private final Label lblFilter = new Label("Filter: ");
        private final TextBox filterBox = new TextBox();

        //TRICOUNTS GRID
        private Panel tricountsGrid = Panel.gridPanel(3,
                Margin.of(0),Spacing.of(0)).center();
        private Label noTricountToDisplay = new Label("No tricount found")
                .addStyle(SGR.BOLD).setForegroundColor(TextColor.ANSI.RED);

        //PAGINATION LINE
        private final Button btnCreateTricount = new Button("Create a new Tricount",this::createTricount);
        private Paginator paginator;

    //CONSTRUCTORS
    public ListTricountsView(ListTricountsController controller){
        this.controller = controller;
        this.paginator = new Paginator(this, 12,page -> {updateList();});

        //Fenêtre principale
        setTitle(getTitleMailAndRole());
        setHints(List.of(Hint.EXPANDED));

        setComponent(root);

            //Menu
            createMenu().addTo(root);

            //Ligne avec filtre
            createSearchLine().addTo(root);

            //Grille de tricounts
            followsTxtBoxFilter();
            tricountsGrid.addTo(root);

            //Ligne avec pagination
            createPaginationLine().addTo(root);

            filterBox.takeFocus();
    }

    //METHODS
    private MenuBar createMenu() {
        MenuBar menuBar = new MenuBar();

        menuBar.add(menuFile);
        addShortcut(menuFile, KeyStroke.fromString("<A-f>"));

        MenuItem menuViewProfile = new MenuItem("View Profile", () -> controller.viewProfile(this));
        menuFile.add(menuViewProfile);

        MenuItem menuLogout = new MenuItem("Logout", controller::logout);
        menuFile.add(menuLogout);

        MenuItem menuExit = new MenuItem("Exit", controller::exit);
        menuFile.add(menuExit);

        return menuBar;
    }
    private Panel createSearchLine(){
        Panel searchLine = Panel.gridPanel(2);
        lblFilter.addTo(searchLine);
        filterBox.addTo(searchLine).sizeTo(30)
                .setTextChangeListener((txt, byUser) -> followsTxtBoxFilter());
        return searchLine;
    }
    private Panel createPaginationLine(){
        Panel paginationLine = Panel.horizontalPanel();

        //LEFT PART : CREATE NEW TRICOUT
        Panel paginationLineLeft = new Panel().addTo(paginationLine).sizeTo(70);
        btnCreateTricount.addTo(paginationLineLeft);

        //RIGHT PART : PAGINATION
        paginator.addTo(paginationLine).sizeTo(100);

        return paginationLine;
    }
    protected String getTitleMailAndRole(){
        return "Tricount (" + getLoggedUser().getMail() + " - " + getLoggedUser().getRole() + ")";
    }
    private void createTricount(){
        navigateTo(new AddTricountController(this));
    }
    private void editTricount(){
        Controller.navigateTo(new EditTricountController(Tricount.getByKey(4), User.getByKey(2)));
    }
    public void followsTxtBoxFilter(){
        //RUN QUERY
        if (Security.getLoggedUser().isAdmin()) {
            // Si l'utilisateur connecté est un admin, récupérer tous les tricounts
            controller.getTricountsByPatternForAdmin(filterBox.getText());
        } else {
            // Sinon, récupérer uniquement les tricounts associés à l'utilisateur connecté
            controller.getTricountsByPattern(filterBox.getText(), Security.getLoggedUser());
        }
        var tricountList = controller.getTricountsList();

        //TELLS PAGINATOR HOW MANY OBJECTS AND SET PAGE TO 0
        paginator.setCount(tricountList.size());
        paginator.setPage(0);

        //LOAD THE FIRST LIST INTO GRID
        updateList();
    }
    private void updateList(){
        //MAIN CONTAINER RESET
        tricountsGrid.removeAllComponents();
        var tricountList = controller.getTricountsList();

        //INDIVIDUAL TRICOUNT DISPLAY
        for (int i = paginator.getStart(); i < paginator.getStart() + paginator.getPageSize(); ++i) {

            //TRICOUNT CONTAINER
            Panel tricount = Panel.verticalPanel().sizeTo(33, 5);
            Border border = tricount.withBorder(Borders.singleLine());



            //No tricount
            if (i == paginator.getStart() && tricountList.isEmpty()) {
                noTricountToDisplay.addTo(tricount);
                tricount.addTo(tricountsGrid);
            }

            //Normal tricount
            else if (i < tricountList.size()){

                //GET CONTEXT TRICOUNT
                Tricount objTricount = tricountList.get(i);

                //Fullfill the tricount panel
                makeTricountForList(objTricount,tricount);

                border.addTo(tricountsGrid);
            }

            //Empty tricount
            else {
                border.setVisible(false).addTo(tricountsGrid);
            }
        }
    }
    public void makeTricountForList(Tricount objTricount, Panel tricount){
        tricount.removeAllComponents();

        //VARS
        String title = objTricount.getTitle();
        //modifcation du code ajout de || tricountList.get(i).getDescription().isEmpty() ?
        String description = objTricount.getDescription() == null || objTricount.getDescription().isEmpty() ?
                "No description": objTricount.getDescription();
        String creator = objTricount.getCreator().getFullName();
        int participants = objTricount.getParticipants().size();

        //CONTENT
        Label tricountTitle = new Label(title).setForegroundColor(TextColor.ANSI.BLUE_BRIGHT).addStyle(SGR.BOLD)
                .center().addTo(tricount);
        Label tricountDescription = new Label(description).setForegroundColor(TextColor.ANSI.BLACK_BRIGHT)
                .addStyle(SGR.ITALIC).center().addTo(tricount);
        Label tricountCreator = new Label("Created by " + creator)
                .center().addTo(tricount);
        Label tricountParicipation = new Label("With "
                + (participants == 1 ? "no":participants-1) + " friend" + (participants > 2 ? "s":""))
                .center().addTo(tricount);
        Button open = new Button("Open", () -> {
            openTricount(objTricount,getLoggedUser(),this, tricount);
        }).center().addTo(tricount).takeFocus();
    }
    private void openTricount(Tricount tricount, User user,
                              ListTricountsView listTricountsView, Panel tricountPanel) {
        if (user.isAdmin()) {
            user = tricount.getCreator();
        } else {
            user = getLoggedUser();
        }
        controller.openTricount(tricount, user, listTricountsView, tricountPanel);

//        private void openTricount (Tricount tricount) {
//            Controller.navigateTo(new ViewTricountController(tricount, Security.getLoggedUser()));
//
//        }
    }
}