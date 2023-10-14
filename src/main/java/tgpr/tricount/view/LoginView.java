package tgpr.tricount.view;

import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.input.KeyStroke;
import tgpr.tricount.controller.LoginController;
import tgpr.framework.Configuration;
import tgpr.framework.Layouts;
import tgpr.framework.ViewManager;
import tgpr.tricount.controller.LoginController;

import java.util.List;
public class LoginView extends BasicWindow {

    private final LoginController controller;
    private final TextBox txtMail;
    private final TextBox txtPassword;
    private final Button btnLogin;
    private final Button btnSignup;

    public LoginView(LoginController controller){

        this.controller = controller;

        setTitle("Login");
        setHints(List.of(Hint.CENTERED));

        Panel root = new Panel();
        setComponent(root);

        Panel panel = new Panel().setLayoutManager(new GridLayout(2).setTopMarginSize(1).setVerticalSpacing(1)).setLayoutData(Layouts.LINEAR_CENTER).addTo(root);
        panel.addComponent(new Label("E_Mail :"));
        txtMail = new TextBox().addTo(panel);
        panel.addComponent(new Label("Password :"));
        txtPassword = new TextBox().setMask('*').addTo(panel);

        new EmptySpace().addTo(root);

        Panel buttons = new Panel().setLayoutManager(new LinearLayout(Direction.HORIZONTAL)).setLayoutData(Layouts.LINEAR_CENTER).addTo(root);
        btnLogin = new Button("Login").addTo(buttons);
        btnSignup = new Button("Sign Up").addTo(buttons);
        Button btnExit = new Button("Exit", this::exit).addTo(buttons);

        new EmptySpace().addTo(root);
    }

    private void exit(){
        controller.exit();
    }

}
