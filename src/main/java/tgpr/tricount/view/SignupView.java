package tgpr.tricount.view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.gui2.dialogs.DialogWindow;
import com.googlecode.lanterna.gui2.*;
import tgpr.tricount.controller.SignupController;
import tgpr.tricount.model.Security;

import java.util.List;

public class SignupView extends DialogWindow {

    private final SignupController controller;
    private final Panel root;

    private final Label labelMail;
    private final TextBox txtboxMail;
    private final Label labelErrMail;
    private final Label labelFullName;
    private final TextBox txtboxFullName;
    private final Label labelErrFullName;
    private final Label labelIban;
    private final TextBox txtboxIban;
    private final Label labelErrIban;
    private final Label labelPassword;
    private final TextBox txtboxPassword;
    private final Label labelErrPassword;
    private final Label labelPasswordConfirm;
    private final TextBox txtboxPasswordConfirm;
    private final Label labelErrPasswordConfirm;
    private final Button btnSignupOrSaveProfile;
    private final Button btnClose;

    public SignupView(SignupController controller, Enum type) {
        super(type.equals(SignupController.Enum.SIGNUP)?"Sign Up":"Edit Profile");
        this.controller = controller;
        this.controller.view = this;
        root = new Panel().setLayoutManager(new GridLayout(2).setTopMarginSize(2));
        setComponent(root);

        setHints(List.of(Hint.CENTERED));
        setFixedSize(new TerminalSize(60, controller.type.equals(SignupController.Enum.SIGNUP)?15:10));
        setCloseWindowWithEscape(true);

        //Graphical content
        labelMail = new Label("Mail : ").addTo(root).sizeTo(18);
        txtboxMail = new TextBox(new TerminalSize(30,1)).addTo(root);
        new EmptySpace().addTo(root);
        labelErrMail = new Label("").addTo(root).setForegroundColor(TextColor.ANSI.RED);

        labelFullName = new Label("Full Name : ").addTo(root).sizeTo(18);
        txtboxFullName = new TextBox(new TerminalSize(30,1)).addTo(root);
        new EmptySpace().addTo(root);
        labelErrFullName = new Label("").addTo(root).setForegroundColor(TextColor.ANSI.RED);

        labelIban = new Label("IBAN : ").addTo(root).sizeTo(18);
        txtboxIban = new TextBox(new TerminalSize(30,1)).addTo(root);
        new EmptySpace().addTo(root);
        labelErrIban = new Label("").addTo(root).setForegroundColor(TextColor.ANSI.RED);

        //Preload fields values for the "edit_profile" case
        if (controller.type.equals(SignupController.Enum.EDIT_PROFILE)){
            var user = Security.getLoggedUser();
            txtboxMail.setText(user.getMail());
            txtboxFullName.setText(user.getFullName());
            txtboxIban.setText(user.getIban() == null ? "": user.getIban());
        }

        //Postponing mail/fullname/iban listeners after eventual modification
        txtboxMail.setTextChangeListener((txt, byUser) -> validate());
        txtboxFullName.setTextChangeListener((txt, byUser) -> validate());
        txtboxIban.setTextChangeListener((txt, byUser) -> validate());

        //Following fields only apply to signup scenario (not for edit_profile scenario)
        if (controller.type.equals(SignupController.Enum.SIGNUP)) {

            labelPassword = new Label("Password : ").addTo(root).sizeTo(18);
            txtboxPassword = new TextBox(new TerminalSize(30, 1))
                    .addTo(root).setMask('*').setTextChangeListener((txt, byUser) -> validate());
            new EmptySpace().addTo(root);
            labelErrPassword = new Label("").addTo(root).setForegroundColor(TextColor.ANSI.RED);

            labelPasswordConfirm = new Label("Confirm Password : ").addTo(root).sizeTo(18);
            txtboxPasswordConfirm = new TextBox(new TerminalSize(30, 1))
                    .addTo(root).setMask('*').setTextChangeListener((txt, byUser) -> validate());
            new EmptySpace().addTo(root);
            labelErrPasswordConfirm = new Label("").addTo(root).setForegroundColor(TextColor.ANSI.RED);
        } else {
            labelPassword = null;
            txtboxPassword = null;
            labelErrPassword = null;
            labelPasswordConfirm = null;
            txtboxPasswordConfirm = null;
            labelErrPasswordConfirm = null;
        }

            new EmptySpace().addTo(root);

        Panel btns = Panel.horizontalPanel().setLayoutManager(new GridLayout(2));
        btnSignupOrSaveProfile = new Button(controller.type.equals(SignupController.Enum.SIGNUP) ? "Sign Up":"Save",
                this::signupOrSaveProfile).addTo(btns);
        btnClose = new Button("Close", this::closeSignup).addTo(btns);

        btns.addTo(root);

        //Première validation
        validate();
    }
    private void signupOrSaveProfile(){
            boolean isSignup = controller.type.equals(SignupController.Enum.SIGNUP);
            controller.signup(
                    txtboxMail.getText(),
                    txtboxFullName.getText(),
                    txtboxIban.getText(),
                    isSignup ? txtboxPassword.getText() : null,
                    isSignup ? txtboxPasswordConfirm.getText() : null);
    }
    private void closeSignup(){
        close();
    }
    public void setErrMailLabel(String errTxt){
        labelErrMail.setText(errTxt);
    }
    public void setErrFullName(String errTxt){
        labelErrFullName.setText(errTxt);
    }
    public void setErrIban(String errIban){
        labelErrIban.setText(errIban);
    }
    public void setErrPassword(String errPassword){
        labelErrPassword.setText(errPassword);
    }
    public void setErrPasswordConfirm(String errPasswordConfirm){
        labelErrPasswordConfirm.setText(errPasswordConfirm);
    }
    private void validate(){
        btnSignupOrSaveProfile.setEnabled(controller.validate(txtboxMail.getText(),
                txtboxFullName.getText(),
                txtboxIban.getText(),
                controller.type.equals(SignupController.Enum.SIGNUP) ? txtboxPassword.getText() : null,
                controller.type.equals(SignupController.Enum.SIGNUP) ? txtboxPasswordConfirm.getText() : null));
    }
}