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
    public boolean signup(String mail, String fullName, String iban, String password, String passwordConfirm){
        System.out.println("Verification des erreurs...");

        boolean hasError =  false;

        Error error = UserValidator.isValidMail(mail);
        view.setErrMailLabel(error != Error.NOERROR ? error.getMessage() : "");
        hasError = hasError || error != Error.NOERROR;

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

    public void closeSignup(){
        System.out.println("Je ferme la fenêtre");
    }


}
