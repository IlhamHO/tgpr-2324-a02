package tgpr.tricount.view;

import com.googlecode.lanterna.gui2.dialogs.DialogWindow;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.TerminalSize;
import tgpr.tricount.controller.ChangePasswordController;
import tgpr.framework.Tools;

import java.util.List;

public class ChangePasswordView extends DialogWindow {
    //Properties
    private final ChangePasswordController controller;
    private final TextBox txtOldPassword = new TextBox(new TerminalSize(20, 1))
            .setMask('*')
            .setTextChangeListener((txt, byUser)-> validate());
    private final TextBox txtPassword = new TextBox(new TerminalSize(20, 1))
            .setMask('*')
            .setTextChangeListener((txt, byUser)-> validate());
    private final TextBox txtConfPassword = new TextBox(new TerminalSize(20, 1))
            .setMask('*')
            .setTextChangeListener((txt, byUser)-> validate());
    private final Button btnSave = new Button("Save", this::save).setEnabled(false);
    private final Button btnCancel = new Button("Cancel", this::close);
    private final Label errPassword  = new Label("").setForegroundColor(TextColor.ANSI.RED);
    private final Label errOldPassword = new Label("").setForegroundColor(TextColor.ANSI.RED);
    private final Label errPasswordConfirm = new Label("").setForegroundColor(TextColor.ANSI.RED);

    public ChangePasswordView(ChangePasswordController controller) {
        //Main panel
        super("Change Password");
        this.controller = controller;

        setHints(List.of(Hint.CENTERED));
        setCloseWindowWithEscape(true);

        Panel root = new Panel().asVerticalPanel();
        setComponent(root);

        //Fields part
        root.addEmpty();
        makeWindowFields().addTo(root);

        //Buttons part
        root.addEmpty();
        makeWindowButtons().addTo(root);
    }
    private void save(){
        controller.save(Tools.hash(txtPassword.getText()));
        close();
    }
    private void validate(){
        //Vars
        String oldPwd = txtOldPassword.getText().isBlank()
                ||txtOldPassword.getText().isEmpty() ? null : txtOldPassword.getText();
        String pwd = txtPassword.getText().isBlank()
                ||txtPassword.getText().isEmpty() ? null : txtPassword.getText();
        String pwdConfirm = txtConfPassword.getText().isBlank()
                ||txtConfPassword.getText().isEmpty() ? null : txtConfPassword.getText();

        //Get errors array
        var errors = controller.validate(oldPwd,pwd,pwdConfirm);

        //Old password error label
        errOldPassword.setText(errors.hasErrors(ChangePasswordController.Fields.OldPassword)?
                errors.getFirstErrorMessage(ChangePasswordController.Fields.OldPassword):"");

        //New password error label
        errPassword.setText(errors.hasErrors(ChangePasswordController.Fields.Password)?
                errors.getFirstErrorMessage(ChangePasswordController.Fields.Password):"");

        //Confirm password error label
        errPasswordConfirm.setText(errors.hasErrors(ChangePasswordController.Fields.PasswordConfirm)?
                errors.getFirstErrorMessage(ChangePasswordController.Fields.PasswordConfirm):"");

        //Save button activation
        btnSave.setEnabled(!errors.hasErrors());
    }
    private Panel makeWindowFields(){
        Panel fieldsPanel = new Panel().asGridPanel(2);

        //Old password
        new Label("Old Password:").addTo(fieldsPanel);
        txtOldPassword.addTo(fieldsPanel);
        fieldsPanel.addEmpty();
        errOldPassword.addTo(fieldsPanel);

        //Password
        new Label("Password:").addTo(fieldsPanel);
        txtPassword.addTo(fieldsPanel);
        fieldsPanel.addEmpty();
        errPassword.addTo(fieldsPanel);

        //Confirm password
        new Label("Confirm Password:").addTo(fieldsPanel);
        txtConfPassword.addTo(fieldsPanel);
        fieldsPanel.addEmpty();
        errPasswordConfirm.addTo(fieldsPanel);

        return fieldsPanel;
    }
    private Panel makeWindowButtons(){
        Panel buttonsPanel = new Panel().asHorizontalPanel().center();

        btnSave.addTo(buttonsPanel);
        btnCancel.addTo(buttonsPanel);

        return buttonsPanel;
    }
}