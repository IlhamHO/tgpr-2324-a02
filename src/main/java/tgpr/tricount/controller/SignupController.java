package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.*;
import tgpr.framework.Controller;
import tgpr.framework.Error;
import tgpr.framework.ErrorList;
import tgpr.framework.Tools;
import tgpr.tricount.model.Security;
import tgpr.tricount.model.User;
import tgpr.tricount.model.User.Role;
import tgpr.tricount.model.UserValidator;
import tgpr.tricount.view.ProfileView;
import tgpr.tricount.view.SignupView;

import java.util.List;

public class SignupController extends Controller{

    public List<User> getUsers() {
        return User.getAll();
    }
    public SignupView view;
    public Enum type;
    private ProfileView profileView;
    public enum Enum {SIGNUP, EDIT_PROFILE}
    public SignupController(Enum type, ProfileView ... profileView){
        this.type = type;
        if (!profileView.isEmpty()) this.profileView = profileView.first();
    }
    @Override
    public Window getView() {
        return new SignupView(this,this.type);
    }
    public boolean validate(String mail, String fullName, String iban, String password, String passwordConfirm){
        //System.out.println("Verification des erreurs...");

        var list = new ErrorList();
 b
        User user = null;
        if (type.equals(Enum.EDIT_PROFILE)){
            user = Security.getLoggedUser();

        }

        //Mail
            //Basic valid mail test
            list.add(UserValidator.isValidMail(mail));
            view.setErrMailLabel(list.hasErrors(User.Fields.Mail) ?
                    list.getFirstErrorMessage(User.Fields.Mail) : "");

            //If mail is valid & different of recorded mail (edit_profile scenario), then check if it already exists
            if (!list.hasErrors(User.Fields.Mail)){
                if (type.equals(Enum.SIGNUP) || !mail.equals(user.getMail())){
                    list.add(UserValidator.emailAlreadyExist(mail));
                    view.setErrMailLabel(list.hasErrors(User.Fields.Mail) ?
                            list.getFirstErrorMessage(User.Fields.Mail) : "");
                }
            }

        //Full Name Validation
        list.add(UserValidator.isValidFullName(fullName));
        view.setErrFullName(list.hasErrors(User.Fields.FullName) ?
                list.getFirstErrorMessage(User.Fields.FullName) : "");

            if (!list.hasErrors(User.Fields.FullName)){
                if (type.equals(Enum.SIGNUP) || !fullName.equals(user.getFullName())){
                    list.add(UserValidator.fullNameAlreadyExist(fullName));
                    view.setErrFullName(list.hasErrors(User.Fields.FullName) ?
                            list.getFirstErrorMessage(User.Fields.FullName) : "");
                }
            }

        //Iban Validation
        list.add(UserValidator.isValidIban(iban));
        view.setErrIban(list.hasErrors(User.Fields.Iban) ?
                list.getFirstErrorMessage(User.Fields.Iban) : "");

        //FOR SIGNUP ONLY
        if (type.equals(Enum.SIGNUP)) {
            list.add(UserValidator.isValidPassword(password));
            view.setErrPassword(list.hasErrors(User.Fields.Password) ?
                    list.getFirstErrorMessage(User.Fields.Password) : "");

            list.add(UserValidator.isValidPasswordConfirm(password, passwordConfirm));
            view.setErrPasswordConfirm(list.hasErrors(User.Fields.ConfirmPassword) ?
                    list.getFirstErrorMessage(User.Fields.ConfirmPassword) : "");
        }

        return !list.hasErrors();
    }
    public void signup(String mail, String fullName, String iban, String password, String passwordConfirm){
        boolean noError = validate(mail,fullName,iban,password,passwordConfirm);
        //System.out.println(error);
        if(noError){
            if (type.equals(Enum.SIGNUP)){
                if(askConfirmation("Are you sure you want to create a new user ? Please confirm."
                        , "Sign up")){
                    //System.out.println("nouvel utilisateur créé");
                    var hashedPassword = Tools.hash(password);
                    User newUser = new User(mail.toLowerCase(), hashedPassword, fullName, Role.User, iban);
                    newUser.save();
                    Security.login(newUser);
                    Controller.navigateTo(new ListTricountsController());
                    view.close();
                }
            } else if (type.equals(Enum.EDIT_PROFILE)){
                var user = Security.getLoggedUser();
                user.setFullName(fullName);
                user.setMail(mail);
                user.setIban(iban);
                user.save();
                view.close();
                profileView.refresh();
            }
        }
    }
}