package tgpr.tricount.view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.gui2.menu.Menu;
import com.googlecode.lanterna.gui2.menu.MenuBar;
import com.googlecode.lanterna.gui2.menu.MenuItem;
import com.googlecode.lanterna.input.KeyStroke;
import tgpr.framework.Controller;
import tgpr.framework.Layouts;
import tgpr.framework.Margin;
import tgpr.framework.Spacing;
import tgpr.tricount.controller.AddTricountController;
import tgpr.tricount.controller.ListTricountsController;
import tgpr.tricount.model.Tricount;

import java.util.List;

import static tgpr.tricount.model.Security.getLoggedUser;

public class ListTricountsView extends BasicWindow {
    //ATTRIBUTES
    private final ListTricountsController controller;

    //GRAPHICAL ELEMENTS
    private final Menu menuFile = new Menu("File");
    private final Label lblFilter = new Label("Filter: ");
    private final TextBox filterBox = new TextBox();
    private final Button btnCreateTricount = new Button("Create a new Tricount",this::createTricount);

        //ROOT PANEL
        private Panel root = Panel.verticalPanel(1);

        //TRICOUNTS GRID
        private Panel tricountsGrid = Panel.gridPanel(3,
                Margin.of(0),Spacing.of(0)).center();

        //Pagination
        private final Button btnPaginationFirst = new Button("First");
        private final Button btnPaginationPrevious = new Button("Previous");
        private final Label lblPagination = new Label("");
        private final Button btnPaginationNext = new Button("Next");
        private final Button btnPaginationLast = new Button("Last");

    //CONSTRUCTORS
    public ListTricountsView(ListTricountsController controller){
        this.controller = controller;

        //Fenêtre principale
        setTitle(getTitleMailAndRole());
        setHints(List.of(Hint.EXPANDED));

        setComponent(root);

            //Menu
            createMenu().addTo(root);

            //Ligne avec filtre
            createSearchLine().addTo(root);

            //Grille de tricounts
            updateList();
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

        MenuItem menuViewProfile = new MenuItem("View Profile", controller::viewProfile);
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
                .setTextChangeListener((txt, byUser) -> updateList());
        return searchLine;
    }
    private Panel createPaginationLine(){
        Panel paginationLine = Panel.horizontalPanel();

        //LEFT PART : CREATE NEW TRICOUT
        Panel paginationLineLeft = new Panel().addTo(paginationLine).sizeTo(50);
        btnCreateTricount.addTo(paginationLineLeft);

        //RIGHT PART : PAGINATION
        Panel paginationLineRight = Panel.horizontalPanel().addTo(paginationLine).sizeTo(100);
        btnPaginationFirst.addTo(paginationLineRight);
        btnPaginationPrevious.addTo(paginationLineRight);
        lblPagination.addTo(paginationLineRight);
        btnPaginationNext.addTo(paginationLineRight);
        btnPaginationLast.addTo(paginationLineRight);

        return paginationLine;
    }
    private String getTitleMailAndRole(){
        return "Tricount (" + getLoggedUser().getMail() + " - " + getLoggedUser().getRole() + ")";
    }
    private void createTricount(){
        Controller.navigateTo(new AddTricountController());
    }
    private void updateList(){
        //RUN QUERY
        controller.getTricountsByPattern(filterBox.getText());
        var tricountList = controller.getTricountsList();

        //MAIN CONTAINER RESET
        tricountsGrid.removeAllComponents();

        //INDIVIDUAL TRICOUNT DISPLAY
        for (int i = 0; i < 12; ++i) {

            //TRICOUNT CONTAINER
            Panel tricount = Panel.verticalPanel().sizeTo(33, 5);
            Border border = tricount.withBorder(Borders.singleLine());

            //For idx inside list
            if (i < tricountList.size()){

                Tricount objTricount = tricountList.get(i);

                //VARS
                String title = tricountList.get(i).getTitle();
                String description = tricountList.get(i).getDescription() == null ?
                        "No description": tricountList.get(i).getDescription();
                String creator = tricountList.get(i).getCreator().getFullName();
                int participants = tricountList.get(i).getParticipants().size();

                //CONTENT
                Label tricountTitle = new Label(title)
                        .center().addTo(tricount);
                Label tricountDescription = new Label(description)
                        .center().addTo(tricount);
                Label tricountCreator = new Label("Created by " + creator)
                        .center().addTo(tricount);
                Label tricountParicipation = new Label("With "
                        + (participants == 0 ? "no":participants) + " friend" + (participants > 1 ? "s":""))
                            .center().addTo(tricount);
                Button open = new Button("Open", () -> {
                    openTricount(objTricount);
                }).center().addTo(tricount);

            } else {

                tricount.setVisible(false);

            }
            border.addTo(tricountsGrid);

        }
    }

    private void openTricount(Tricount tricount) {
        System.out.println(tricount.getTitle());
    }
}