package tgpr.tricount.controller;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.gui2.dialogs.DialogWindow;
import tgpr.framework.Controller;
import tgpr.tricount.model.User;
import tgpr.tricount.view.ChangePasswordView;

import java.util.List;
import java.util.regex.Pattern;

public class ChangePasswordController extends Controller{
    private final ChangePasswordView view;
    private User user;
    public ChangePasswordController(User user){
        this.user = user;
        view = new ChangePasswordView(this,user);
    }
    public void savePassword(String pwd){

    }
}