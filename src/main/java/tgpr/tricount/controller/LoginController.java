package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.Window;
import tgpr.tricount.model.User;
import tgpr.tricount.view.LoginView;
import tgpr.framework.Controller;

import java.util.List;

public class LoginController extends Controller{

    private final LoginView view = new LoginView(this);

    @Override
    public Window getView() {
        return view;
    }

    public List<User> getUsers() {
        return User.getAll();
    }
    public void exit(){
        System.exit(0);
    }
}
