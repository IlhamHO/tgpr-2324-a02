package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.Window;
import tgpr.tricount.model.Security;
import tgpr.tricount.model.User;
import tgpr.tricount.view.TestView;
import tgpr.framework.Controller;

import java.util.List;

public class TestController extends Controller {
//    private final TestView view = new TestView(this);

    //HADRI___Menu principal de list_tricount
//    public void viewProfile(){
//        Controller.navigateTo(new ProfileController());
//    }
    public void ViewChangePassword(){
        Controller.navigateTo(new ChangePasswordController());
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
        return new TestView(this);
    }

    public List<User> getUsers() {
        return User.getAll();
    }
}
