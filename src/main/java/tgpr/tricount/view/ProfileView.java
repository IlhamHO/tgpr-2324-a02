package tgpr.tricount.view;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.gui2.dialogs.DialogWindow;
import tgpr.framework.Controller;
import tgpr.tricount.controller.ProfileController;
import tgpr.tricount.controller.SignupController;
import tgpr.tricount.model.Security;
import tgpr.tricount.model.User;

import java.util.List;

public class ProfileView extends DialogWindow {
    private final ProfileController controller;
    private final User user;
    private final Label labelFullName;
    private final Label labelEmail;

    public ProfileView(ProfileController controller, User user) {
        super("View Profile");
        this.controller = controller;
        this.user = Security.getLoggedUser();

        setFixedSize(new TerminalSize(60, 15));


        setHints(List.of(Hint.CENTERED));
        setCloseWindowWithEscape(true);

        //PANEL 1
        Panel root = new Panel();
        setComponent(root);
        Panel fields = new Panel().setLayoutManager(new GridLayout(2).setTopMarginSize(1)).addTo(root);


        fields.addComponent(new Label("Hey ").addTo(root));
        labelFullName = new Label("").addTo(fields);


        new EmptySpace().addTo(root);

        fields.addComponent(new Label("I know your email adress is  ").addTo(root));
        labelEmail= new Label("").addTo(fields);


        new EmptySpace().addTo(root);

        fields.addComponent(new Label("What can I do for you ?").addTo(root));

        //BUTTONS

        var buttons = new Panel().setLayoutManager(new LinearLayout(Direction.HORIZONTAL));
        //bouton pour editer le profil, attente du merge de editProfil
        new Button("Edit profile", this::editProfile).addTo(buttons);

        //bouton pour changer le mdp à compléter
        new Button("Change password", this::changePassword).addTo(buttons);

        //bouton close (fonctionne)
        new Button("Close", this::closeWindow).addTo(buttons);

        root.addComponent(buttons, LinearLayout.createLayoutData(LinearLayout.Alignment.Center));

        refresh();
    }
    private void closeWindow(){
        controller.listTricountsView.followsTxtBoxFilter();
        controller.listTricountsView.setTitle(controller.listTricountsView.getTitleMailAndRole());
        close();
    }
    private void editProfile(){
        Controller.navigateTo(new SignupController(SignupController.Enum.EDIT_PROFILE,this));
    }
    private void changePassword() {
        controller.changePassword();
    }
    public void refresh() {
        if (user != null) {
            labelFullName.setText(user.getFullName());
            labelFullName.setForegroundColor(TextColor.ANSI.BLUE).addStyle(SGR.BOLD);

            labelEmail.setText(user.getMail());
            labelEmail.setForegroundColor(TextColor.ANSI.BLUE).addStyle(SGR.BOLD);

        }
    }
}