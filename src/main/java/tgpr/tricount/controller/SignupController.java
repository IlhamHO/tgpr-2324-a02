package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.*;
import tgpr.framework.Controller;
import tgpr.framework.Error;
import tgpr.tricount.model.UserValidator;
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
    public void signup(String mail, String fullName, String iban, String password, String passwordConfirm){
        System.out.println("Envoi à la DB");

        Error error = UserValidator.isValidMail(mail);
        view.setErrMailLabel(error != Error.NOERROR ? error.getMessage() : "");

        error = UserValidator.isValidFullName(fullName);
        view.setErrFullName(error != Error.NOERROR ? error.getMessage() : "");

        error = UserValidator.isValidIban(iban);
        view.setErrIban(error != Error.NOERROR ? error.getMessage() : "");

        error = UserValidator.isValidPassword(password);
        view.setErrPassword(error != Error.NOERROR ? error.getMessage() : "");

        error = UserValidator.isValidPasswordConfirm(password, passwordConfirm);
        view.setErrPasswordConfirm(error != Error.NOERROR ? error.getMessage() : "");
    }

    public void closeSignup(){
        System.out.println("Je ferme la fenêtre");
    }


}
