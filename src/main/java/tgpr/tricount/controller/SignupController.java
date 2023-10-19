package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.input.KeyStroke;
import tgpr.framework.Controller;
import tgpr.framework.Tools;
import tgpr.framework.ViewManager;
import tgpr.tricount.model.User;
import tgpr.tricount.view.SignupView;

public class SignupController extends Controller{

    private SignupView view = new SignupView(this);

    public SignupController(){
        view = new SignupView(this);
    }
    @Override
    public Window getView() {
        return view;
    }

}
