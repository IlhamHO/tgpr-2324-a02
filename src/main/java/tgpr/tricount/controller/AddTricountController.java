package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Controller;
import tgpr.tricount.model.Security;
import tgpr.tricount.model.Tricount;
import tgpr.tricount.model.Subscription;
import tgpr.tricount.view.AddTricountView;

public class AddTricountController extends Controller {
    private final AddTricountView view;
    public AddTricountController(){
        view = new AddTricountView(this);
    }
    public void createTricount(String title, String description){
        Tricount tricount = new Tricount(title,description, Security.getLoggedUserId());
        tricount.save();
        Subscription subscription = new Subscription(tricount.getId(),Security.getLoggedUserId());
        subscription.save();
    }
    public String sanitizeSql(String sql){
        return sql.replaceAll("'","\'");
    }
    @Override
    public Window getView() {
        return view;
    }
}
