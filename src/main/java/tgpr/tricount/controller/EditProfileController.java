package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Controller;
import tgpr.framework.ErrorList;
import tgpr.framework.Model;
import tgpr.framework.Tools;
import tgpr.tricount.TricountApp;
import tgpr.tricount.model.Security;
import tgpr.tricount.model.User;
import tgpr.tricount.model.UserValidator;
import tgpr.tricount.view.EditProfileView;

public class EditProfileController extends Controller {
    private final EditProfileView view;
    public User user;

    public EditProfileController(User user) {
        this.user = user;
        view = new EditProfileView(this,user);
    }
    @Override
    public Window getView() {
        return view;
    }


    public void save(String mail, String password, String fullName, User.Role role, String iban){
        var errors = validate(mail, fullName, iban);

        if (errors.isEmpty()) {
            var hashedPassword = password.isBlank() ? password : Tools.hash(password);
            user = new User(mail,hashedPassword, fullName, role,iban);
            user.save();
            view.close();
        } else
            showErrors(errors);
    }

    public ErrorList validate(String mail, String fullName, String iban) {
        var errors = new ErrorList();
        errors.add(UserValidator.isValidMail(mail));
        errors.add(UserValidator.isValidFullName(fullName));
        errors.add(UserValidator.isValidIban(iban));
        errors.addAll(UserValidator.validate(user));

        return errors;
    }

}
