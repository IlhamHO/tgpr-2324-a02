package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.Panel;
import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Controller;
import tgpr.framework.Model;
import tgpr.tricount.model.Security;
import tgpr.tricount.model.Tricount;
import tgpr.tricount.model.User;
import tgpr.tricount.view.ListTricountsView;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ListTricountsController extends Controller {
    //ATTRIBUTES
    private List<Tricount> tricountsList = new ArrayList<>();

    //GETTERS
    public List<Tricount> getTricountsList() {
        return tricountsList;
    }

    //METHODS
    public void viewProfile(ListTricountsView listTricountsView){
        Controller.navigateTo(new ProfileController(listTricountsView));
    }
    public void logout(){
        Security.logout();
        Controller.navigateTo(new LoginController());
    }
    public void exit(){
        System.exit(0);
    }
    public void getTricountsByPattern(String pattern, User user) {
        tricountsList = Model.queryList(Tricount.class,
                "SELECT * \n" +
                        "FROM tricounts t\n" +
                        "\tLEFT JOIN subscriptions s ON t.id = s.tricount\n" +
                        "    LEFT JOIN users u ON u.id = s.user\n" +
                        "    LEFT JOIN operations o ON o.tricount = t.id\n" +
                        "    LEFT JOIN repartitions r ON r.operation = o.id\n" +
                        "WHERE (t.title LIKE '%"+pattern+"%'\n" +
                        "\tOR t.description LIKE '%"+pattern+"%'\n" +
                        "    OR u.full_name LIKE '%"+pattern+"%'\n" +
                        "    OR o.title LIKE '%"+pattern+"%')\n" +
                        "AND (t.creator = "+user.getId()+"\n"+
                        "\tOR s.user = "+user.getId()+")\n"+
                        "GROUP BY t.id;");
        tricountsList.sort(new Comparator<Tricount>() {
            @Override
            public int compare(Tricount o1, Tricount o2) {
                return o2.getCreatedAt().compareTo(o1.getCreatedAt());
            }
        });
    }

    public void getTricountsByPatternForAdmin(String pattern) {
        tricountsList = Model.queryList(Tricount.class,
                "SELECT * \n" +
                        "FROM tricounts t\n" +
                        "\tLEFT JOIN subscriptions s ON t.id = s.tricount\n" +
                        "    LEFT JOIN users u ON u.id = s.user\n" +
                        "    LEFT JOIN operations o ON o.tricount = t.id\n" +
                        "    LEFT JOIN repartitions r ON r.operation = o.id\n" +
                        "WHERE (t.title LIKE '%"+pattern+"%'\n" +
                        "\tOR t.description LIKE '%"+pattern+"%'\n" +
                        "    OR u.full_name LIKE '%"+pattern+"%'\n" +
                        "    OR o.title LIKE '%"+pattern+"%')\n" +
                        "GROUP BY t.id;");
        tricountsList.sort(new Comparator<Tricount>() {
            @Override
            public int compare(Tricount o1, Tricount o2) {
                return o2.getCreatedAt().compareTo(o1.getCreatedAt());
            }
        });
    }
    public void openTricount(Tricount tricount, User user,
                             ListTricountsView listTricountsView, Panel tricountPanel) {
        Controller.navigateTo(new ViewTricountController(tricount,user,listTricountsView, tricountPanel));
    }
    @Override
    public Window getView() {
        return new ListTricountsView(this);
    }
}