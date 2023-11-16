package tgpr.tricount.view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.terminal.Terminal;
import tgpr.tricount.controller.LoginController;
import tgpr.framework.Configuration;
import tgpr.framework.Layouts;


import java.util.List;
public class LoginView extends BasicWindow {

    private final LoginController controller;
    private final TextBox txtMail;
    private final TextBox txtPassword;
    private final Button btnLogin;
    private final Button btnSignup;
    private final Button btnExit;

    public LoginView(LoginController controller){

        this.controller = controller;

        setTitle("Login");
        setHints(List.of(Hint.CENTERED));

        Panel root = new Panel();
        setComponent(root);

        Panel panel = new Panel().setLayoutManager(new GridLayout(2).setTopMarginSize(1).setVerticalSpacing(1)).setLayoutData(Layouts.LINEAR_CENTER).addTo(root);
        panel.addComponent(new Label("E_Mail :"));
        txtMail = new TextBox(new TerminalSize(20,1)).addTo(panel);
        panel.addComponent(new Label("Password :"));
        txtPassword = new TextBox(new TerminalSize(20,1)).setMask('*').addTo(panel);

        new EmptySpace().addTo(root);

        Panel buttons = new Panel().setLayoutManager(new LinearLayout(Direction.HORIZONTAL)).setLayoutData(Layouts.LINEAR_CENTER).addTo(root);
        btnLogin = new Button("Login", this::logAsUser).addTo(buttons);
        addShortcut(btnLogin, KeyStroke.fromString("<A-l>"));
        btnSignup = new Button("Sign Up",this::signup ).addTo(buttons);
        addShortcut(btnSignup, KeyStroke.fromString("<A-s>"));
        btnExit = new Button("Exit", this::exit).addTo(buttons);
        addShortcut(btnExit, KeyStroke.fromString("<A-e>"));


        new EmptySpace().addTo(root);

        Button logAdminDefault = new Button("Login as default admin", this::logAsDefaultAdmin);
        Button logMemberBoris = new Button("Login as boverheagen@epfc.eu", this::logAsBoris);
        Button logMemberBenoit = new Button("Login as bepenelle@epfc.eu", this::logAsBenoit);
        Button btnSeedData = new Button("Reset Database", this::seedDate);
        addShortcut(btnSeedData, KeyStroke.fromString("<A-r>"));

        Panel debug = Panel.verticalPanel(LinearLayout.Alignment.Center, logAdminDefault, logMemberBoris, logMemberBenoit, btnSeedData);
        debug.withBorder(Borders.singleLine(" For debug purpose ")).addTo(root);

        txtMail.takeFocus();
    }

    private void seedDate(){
        controller.seedData();
        btnLogin.takeFocus();
    }
    private void exit(){
        controller.exit();
    }
    private void login() {
         var errors = controller.login(txtMail.getText(), txtPassword.getText());
        if (!errors.isEmpty()) {
            txtMail.takeFocus();
        }
    }
    private void signup(){
        controller.signup();
    }
    private void logAsUser(){
        controller.login(txtMail.getText(), txtPassword.getText());
    }
    private void logAsDefaultAdmin() {
        controller.login(Configuration.get("default.admin.mail"), Configuration.get("default.admin.password"));
    }

    private void logAsBenoit() {
        controller.login(Configuration.get("default.userBenoit.mail"), Configuration.get("default.userBenoit.password"));
    }
    private void logAsBoris(){
        controller.login(Configuration.get("default.userBoris.mail"), Configuration.get("default.userBoris.password"));
    }
    public void clearTxtMail(){
        txtMail.setText("");
        txtMail.takeFocus();
    }
    public void clearTxtPassword(){
        txtPassword.setText("");
        txtPassword.takeFocus();
    }

}
