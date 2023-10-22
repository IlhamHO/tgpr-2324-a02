package tgpr.tricount.view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.gui2.BasicWindow;
import com.googlecode.lanterna.gui2.Panel;
import com.googlecode.lanterna.gui2.menu.Menu;
import com.googlecode.lanterna.gui2.menu.MenuBar;
import com.googlecode.lanterna.gui2.menu.MenuItem;
import com.googlecode.lanterna.input.KeyStroke;
import tgpr.framework.Controller;
import tgpr.tricount.controller.ListTricountsController;
import tgpr.tricount.controller.LoginController;
import tgpr.tricount.controller.ProfileController;
import tgpr.tricount.model.Security;

import java.util.List;

import static tgpr.tricount.model.Security.getLoggedUser;

public class ListTricountsView extends BasicWindow {
    //ATTRIBUTES
    private final ListTricountsController controller;
    private final Menu menuFile = new Menu("File");

    //CONSTRUCTORS
    public ListTricountsView(ListTricountsController controller){
        this.controller = controller;

        setTitle(getTitleMailAndRole());
        setHints(List.of(Hint.EXPANDED));

        Panel root = Panel.verticalPanel(1);
        setComponent(root);

        createMenu().addTo(root);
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
    private String getTitleMailAndRole(){
        return "Tricount (" + getLoggedUser().getMail() + " - " + getLoggedUser().getRole() + ")";
    }
}