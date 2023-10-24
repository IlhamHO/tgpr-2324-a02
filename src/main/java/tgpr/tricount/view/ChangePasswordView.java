package tgpr.tricount.view;

import com.googlecode.lanterna.gui2.dialogs.DialogWindow;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.input.KeyStroke;
import org.w3c.dom.Text;
import tgpr.tricount.controller.ChangePasswordController;
import tgpr.tricount.model.User;
import tgpr.framework.ViewManager;
import tgpr.framework.Tools;

import java.util.List;
import java.util.regex.Pattern;
public class ChangePasswordView extends DialogWindow {
    private final ChangePasswordController controller;
    private final TextBox txtOldPassword;
    private final TextBox txtPassword;
    private final TextBox txtConfPassword;
    private final Label errPassword;
    private final Label errOldPassword;
    private final Label errPasswordConfirm;
    private final User user;

    public ChangePasswordView(ChangePasswordController controller, User user) {
        super("Change Password");
        this.user = user;
        this.controller = controller;

        setHints(List.of(Hint.CENTERED, Hint.FIXED_SIZE));
        setCloseWindowWithEscape(true);
        setFixedSize(new TerminalSize(55, 15));

        Panel root = new Panel();
        root.setLayoutManager(new GridLayout(2).setTopMarginSize(1));

        new Label("Old Password:").addTo(root);
        txtOldPassword = new TextBox(new TerminalSize(20, 1)).addTo(root)
                .setValidationPattern(Pattern.compile("^(?=.*[A-Z])(?=.*[a-z])(?=.*[^a-zA-Z0-9])(?=.*\\d).{8,}$"))
                .setMask('*')
                .setTextChangeListener((txt, byUser)-> validate());;
        new EmptySpace().addTo(root);
        errOldPassword = new Label("").addTo(root)
                .setForegroundColor(TextColor.ANSI.RED);

        new Label("Password:").addTo(root);
        txtPassword = new TextBox(new TerminalSize(20, 1)).addTo(root)
                .setValidationPattern(Pattern.compile("^(?=.*[A-Z])(?=.*[a-z])(?=.*[^a-zA-Z0-9])(?=.*\\d).{8,}$"))
                .setMask('*')
                .setTextChangeListener((txt, byUser)-> validate());
        new EmptySpace().addTo(root);
        errPassword = new Label("").addTo(root)
                .setForegroundColor(TextColor.ANSI.RED);

        new Label("Confirm Password:").addTo(root);
        txtConfPassword = new TextBox(new TerminalSize(20, 1)).addTo(root)
                .setValidationPattern(Pattern.compile("^(?=.*[A-Z])(?=.*[a-z])(?=.*[^a-zA-Z0-9])(?=.*\\d).{8,}$"))
                .setMask('*')
                .setTextChangeListener((txt, byUser)-> validate());;
        new EmptySpace().addTo(root);
        errPasswordConfirm = new Label("").addTo(root)
                .setForegroundColor(TextColor.ANSI.RED);

        new EmptySpace().addTo(root);
        new EmptySpace().addTo(root);

        var buttons = new Panel().addTo(root).
                setLayoutManager(new LinearLayout(Direction.HORIZONTAL));
        new Button("Save", this::add).addTo(buttons).setEnabled(false);
        new Button("Cancel", this::close).addTo(buttons);
    }
    private void add(){
        controller.save(Tools.hash(txtPassword.getText()));
    }
    private void validate(){
        var errors = controller.validate(
                txtOldPassword.getText(),
                txtPassword.getText(),
                txtConfPassword.getText()
        );
    }
}