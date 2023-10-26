package tgpr.tricount.controller;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.gui2.dialogs.DialogWindow;
import tgpr.framework.Controller;
import tgpr.framework.Tools;
import tgpr.tricount.model.User;
import tgpr.tricount.view.ChangePasswordView;
import tgpr.framework.ErrorList;

import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

public class ChangePasswordController extends Controller{
    public enum Fields{
        OldPassword, Password, PasswordConfirm
    }
    private final ChangePasswordView view = new ChangePasswordView(this);
    private User user;
    public Window getView(){
        return view;
    }
    public User getUser(){ return user; }
    public void save(String hashedPwd){
        User user = this.user;
        user.setHashedPassword(hashedPwd);
    }
    public ErrorList validate(String OldPwd, String Pwd, String NewPwd){
        var errors = new ErrorList();
        if (!Objects.equals(Tools.hash(OldPwd), user.getHashedPassword()))
            errors.add("Incorrect old password", Fields.OldPassword);
        if(!Objects.equals(Pwd,NewPwd))
            errors.add("New passwords must be the same", Fields.PasswordConfirm);
        return errors;
    }
}