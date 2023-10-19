package tgpr.tricount.view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.gui2.dialogs.DialogWindow;
import com.googlecode.lanterna.gui2.*;
import tgpr.tricount.controller.SignupController;
import tgpr.tricount.controller.TestController;
import tgpr.tricount.model.User;

import java.util.List;

public class SignupView extends DialogWindow {

    private final SignupController controller;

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
    private final Button btnSignup;
    private final Button btnClose;


    public SignupView(SignupController controller ) {
        super("Sign Up");
        this.controller = controller;

        setHints(List.of(Hint.CENTERED));
        setFixedSize(new TerminalSize(60, 15));
        setCloseWindowWithEscape(true);

        Panel ver = Panel.verticalPanel();
        Panel root = new Panel();
        root.setLayoutManager(new GridLayout(2).setTopMarginSize(2));

        labelMail = new Label("Mail : ").addTo(root).sizeTo(15);
        txtboxMail = new TextBox(new TerminalSize(30,1)).addTo(root);
        new EmptySpace().addTo(root);
        labelErrMail = new Label("").addTo(root).setForegroundColor(TextColor.ANSI.RED);

        labelFullName = new Label("Full Name : ").addTo(root).sizeTo(15);
        txtboxFullName = new TextBox(new TerminalSize(30,1)).addTo(root);
        new EmptySpace().addTo(root);
        labelErrFullName = new Label("").addTo(root).setForegroundColor(TextColor.ANSI.RED);

        labelIban = new Label("IBAN : ").addTo(root).sizeTo(15);
        txtboxIban = new TextBox(new TerminalSize(30,1)).addTo(root);
        new EmptySpace().addTo(root);
        labelErrIban = new Label("").addTo(root).setForegroundColor(TextColor.ANSI.RED);

        labelPassword = new Label("Password : ").addTo(root).sizeTo(15);
        txtboxPassword = new TextBox(new TerminalSize(30,1)).addTo(root).setMask('*');
        new EmptySpace().addTo(root);
        labelErrPassword = new Label("").addTo(root).setForegroundColor(TextColor.ANSI.RED);

        labelPasswordConfirm = new Label("Confirm Password : ").addTo(root).sizeTo(15);
        txtboxPasswordConfirm = new TextBox(new TerminalSize(30,1)).addTo(root).setMask('*');
        new EmptySpace().addTo(root);
        labelErrPasswordConfirm = new Label("").addTo(root).setForegroundColor(TextColor.ANSI.RED);

        new EmptySpace().addTo(root);

        root.addTo(ver);
        Panel btns = Panel.horizontalPanel().addTo(ver);
        btnSignup = new Button("Sign Up").addTo(ver);
        btnClose = new Button("Close").addTo(ver);


        setComponent(ver);                 //sans ça, rien ne s'affiche
    }
}
