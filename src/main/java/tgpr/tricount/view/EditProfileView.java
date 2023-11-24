package tgpr.tricount.view;


import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.gui2.dialogs.DialogWindow;
import tgpr.framework.Layouts;
import tgpr.framework.Tools;
import tgpr.tricount.controller.EditProfileController;
import tgpr.tricount.model.Security;
import tgpr.tricount.model.User;


import java.util.List;


public class EditProfileView extends DialogWindow {

    private final EditProfileController controller;
    private final TextBox txtMail;
    private final TextBox txtFullName;
    private final TextBox txtIban;
    private final Label errMail;
    private final Label errFullName;
    private final Label errIban;
    private final Button btnSave;
    private final Button btnCancel;

    private final User user;

    public EditProfileView(EditProfileController controller, User user) {
        super("Edit Profile");
        this.user = user;
        this.controller = controller;

        setHints(List.of(Hint.CENTERED, Hint.FIXED_SIZE));
        setCloseWindowWithEscape(true);
        setFixedSize(new TerminalSize(50, 10));

        Panel root = new Panel();
        setComponent(root);

        Panel panel = new Panel().setLayoutManager(new GridLayout(2).setTopMarginSize(1)).addTo(root);

        new Label("Mail:").addTo(panel);
        txtMail = new TextBox(user.getMail()).sizeTo(20, 1).addTo(panel)
                .setTextChangeListener((txt, byUser) -> {
                    validate();
                });
        new EmptySpace().addTo(panel);
        errMail = new Label("").addTo(panel).setForegroundColor(TextColor.ANSI.RED);

        new Label("Full Name:").addTo(panel).sizeTo(15);
        txtFullName = new TextBox(user.getFullName()).sizeTo(30, 1).addTo(panel)
                .setTextChangeListener((txt, byUser) -> {
                    validate();
                });
        new EmptySpace().addTo(panel);
        errFullName = new Label("").addTo(panel).setForegroundColor(TextColor.ANSI.RED);

        new Label("IBAN:").addTo(panel).sizeTo(15);
        txtIban = new TextBox(Tools.ifNullOrBlank(user.getIban(), "")).sizeTo(20, 1).addTo(panel)
                .setTextChangeListener((txt, byUser) -> {
                    validate();
                });
        new EmptySpace().addTo(panel);
        errIban = new Label("").addTo(panel).setForegroundColor(TextColor.ANSI.RED);

        new EmptySpace().addTo(root);

        Panel buttons = new Panel().setLayoutManager(new LinearLayout(Direction.HORIZONTAL)).setLayoutData(Layouts.LINEAR_CENTER).addTo(root);
        btnSave = new Button("Save", this::save);
        btnSave.addTo(buttons);
        btnSave.setEnabled(false);
        btnCancel = new Button("cancel", this::close).addTo(buttons);

        refresh();
    }

    private void refresh() {
        txtMail.setText(user.getMail());
        txtFullName.setText(user.getFullName());
        txtIban.setText(user.getIban());
    }

    private void save() {
        controller.save(
                txtMail.getText(),
                Security.getLoggedUser().getHashedPassword(),
                txtFullName.getText(),
                Security.getLoggedUser().getRole(),
                txtIban.getText());
        refresh();
    }

    private void validate() {
        var errors = controller.validate(
                txtMail.getText(),
                txtFullName.getText(),
                txtIban.getText());
        errMail.setText(errors.getFirstErrorMessage(User.Fields.Mail));
        errFullName.setText(errors.getFirstErrorMessage(User.Fields.FullName));
        errIban.setText(errors.getFirstErrorMessage(User.Fields.Iban));

        btnSave.setEnabled(errors.isEmpty());
    }
}
