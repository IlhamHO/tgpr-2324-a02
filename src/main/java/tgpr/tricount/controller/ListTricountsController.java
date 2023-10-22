package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Controller;
import tgpr.tricount.model.Security;
import tgpr.tricount.view.ListTricountsView;

public class ListTricountsController extends Controller {
    //METHODS
    public void viewProfile(){
        Controller.navigateTo(new ProfileController());
    }
    public void logout(){
        Security.logout();
        Controller.navigateTo(new LoginController());
    }
    public void exit(){
        //Controller.navigateTo(new LoginController());
        System.exit(0);
    }
    @Override
    public Window getView() {
        return new ListTricountsView(this);
    }
}
