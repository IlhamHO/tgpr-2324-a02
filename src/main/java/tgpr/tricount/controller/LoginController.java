package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Error;
import tgpr.framework.Model;
import tgpr.tricount.TricountApp;
import tgpr.tricount.model.Security;
import tgpr.tricount.model.User;
import tgpr.tricount.model.UserValidator;
import tgpr.tricount.view.LoginView;
import tgpr.framework.Controller;
import tgpr.framework.ErrorList;


import java.util.List;

public class LoginController extends Controller{

    private final LoginView view = new LoginView(this);

    @Override
    public Window getView() {
        return new LoginView(this);
    }

    public void seedData(){
        Model.seedData(TricountApp.DATABASE_SCRIPT_FILE);
    }

    public ErrorList login(String mail, String password){
        var errors = new ErrorList();
        errors.add(UserValidator.isValidMail(mail));

        if(errors.isEmpty()) {

            var user = User.getByMail(mail);
            if (user != null) {
                if(User.checkCredentials(mail, password)){
                    Security.login(user);
                    Controller.navigateTo(new ListTricountsController());
                }else{
                    showError(new Error("unknow password"));
                    view.clearTxtPassword();
                }
            } else {
                showError(new Error("unknow mail"));
            }
        }
        else {
            showError(showListError(errors));
        }
        return errors;
    }
    public String showListError(ErrorList errors){
        String errorList = "";
        for(Error error : errors){
            errorList += error.getMessage();
        }
        return errorList;
    }

    public List<User> getUsers() {
        return User.getAll();
    }

    public void exit(){
        System.exit(0);
    }
    public void signup(){
        //System.out.println("Sign up !");
        Controller.navigateTo(new SignupController(SignupController.Enum.SIGNUP));
    }
}
