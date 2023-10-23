package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Controller;
import tgpr.framework.Model;
import tgpr.tricount.model.Security;
import tgpr.tricount.model.Tricount;
import tgpr.tricount.view.ListTricountsView;

import java.util.ArrayList;
import java.util.List;

public class ListTricountsController extends Controller {
    //ATTRIBUTES
    private List<Tricount> tricountsList = new ArrayList<>();

    //GETTERS
    public List<Tricount> getTricountsList() {
        return tricountsList;
    }

    //METHODS
    public void viewProfile(){
        Controller.navigateTo(new ProfileController());
    }
    public void logout(){
        Security.logout();
        Controller.navigateTo(new LoginController());
    }
    public void exit(){
        System.exit(0);
    }
    public void getTricountsByPattern(String pattern) {
        tricountsList = Model.queryList(Tricount.class,
                "SELECT * \n" +
                        "FROM users u\n" +
                        "\tJOIN subscriptions s ON s.user=u.id\n" +
                        "    JOIN tricounts t ON t.id=s.tricount\n" +
                        "    JOIN operations o ON o.initiator=u.id\n" +
                        "WHERE t.title LIKE '%"+pattern+"%'\n" +
                        "\tOR t.description LIKE '%"+pattern+"%'\n" +
                        "\tOR u.full_name LIKE '%"+pattern+"%'\n" +
                        "\tOR o.title LIKE '%"+pattern+"%'" +
                        "GROUP BY t.id;");
    }
    @Override
    public Window getView() {
        return new ListTricountsView(this);
    }

}