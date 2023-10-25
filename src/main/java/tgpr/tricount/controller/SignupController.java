package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.*;
import tgpr.framework.Controller;
import tgpr.framework.Error;
import tgpr.framework.Tools;
import tgpr.tricount.model.Security;
import tgpr.tricount.model.User;
import tgpr.tricount.model.User.Role;
import tgpr.tricount.model.UserValidator;
import tgpr.tricount.view.SignupView;

import java.util.List;

public class SignupController extends Controller{

    private SignupView view = new SignupView(this);

    public List<User> getUsers() {
        return User.getAll();
    }

    @Override
    public Window getView() {
        return view;
    }
    public boolean signupCheck(String mail, String fullName, String iban, String password, String passwordConfirm){
        //System.out.println("Verification des erreurs...");

        boolean hasError =  false;

        Error error = UserValidator.isValidMail(mail);
        view.setErrMailLabel(error != Error.NOERROR ? error.getMessage() : "");
        hasError = hasError || error != Error.NOERROR;
        if(!hasError) {
            error = UserValidator.isExistMail(mail);
            view.setErrMailLabel(error != Error.NOERROR ? error.getMessage() : "");
            hasError = hasError || error != Error.NOERROR;
        }

        error = UserValidator.isValidFullName(fullName);
        view.setErrFullName(error != Error.NOERROR ? error.getMessage() : "");
        hasError = hasError || error != Error.NOERROR;

        error = UserValidator.isValidIban(iban);
        view.setErrIban(error != Error.NOERROR ? error.getMessage() : "");
        hasError = hasError || error != Error.NOERROR;

        error = UserValidator.isValidPassword(password);
        view.setErrPassword(error != Error.NOERROR ? error.getMessage() : "");
        hasError = hasError || error != Error.NOERROR;

        error = UserValidator.isValidPasswordConfirm(password, passwordConfirm);
        view.setErrPasswordConfirm(error != Error.NOERROR ? error.getMessage() : "");
        hasError = hasError || error != Error.NOERROR;

        return !hasError;
    }
    public void signup(String mail, String fullName, String iban, String password, String passwordConfirm){
        boolean error = signupCheck(mail,fullName,iban,password,passwordConfirm);
        //System.out.println(error);
        if(error){
            if(askConfirmation("Are you sure you want to create a new user ? Please confirm." , "Sign up")){
                //System.out.println("nouvel utilisateur créé");
                var hashedPassword = Tools.hash(password);
                User newUser = new User(mail.toLowerCase(), hashedPassword, fullName, Role.User, iban);
                newUser.save();
                Security.login(newUser);
                Controller.navigateTo(new ListTricountsController());
                view.close();
            }
        }
    }

    public void closeSignup(){
        //System.out.println("Je ferme la fenêtre");
        view.close();
    }


}
