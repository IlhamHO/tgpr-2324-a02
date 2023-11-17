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

        //PANEL
        Panel root = new Panel();
        setComponent(root);

        new EmptySpace().addTo(root);


        Panel p2 = new Panel().setLayoutManager(new LinearLayout(Direction.HORIZONTAL)).addTo(root);

        p2.addComponent(new Label("Hey ").setLayoutData(LinearLayout.createLayoutData(LinearLayout.Alignment.Fill)).addTo(p2));
        labelFullName = new Label("").addTo(p2);
        p2.addComponent(new Label("!").addTo(p2));


        new EmptySpace().addTo(root);

        Panel p3 = new Panel().setLayoutManager(new LinearLayout(Direction.HORIZONTAL)).addTo(root);

        p3.addComponent(new Label("I know your email adress is  ").addTo(p3));
        labelEmail= new Label("").addTo(p3);
        p3.addComponent(new Label(".").addTo(p3));


        new EmptySpace().addTo(root);

        Panel p4 = new Panel().setLayoutManager(new LinearLayout(Direction.HORIZONTAL)).addTo(root);

        p4.addComponent(new Label("What can I do for you ?").addTo(p4));

        new EmptySpace().addTo(root);



        //BUTTONS

        var buttons = new Panel().setLayoutManager(new LinearLayout(Direction.HORIZONTAL));

        //bouton pour editer le profil
        new Button("Edit profile", this::editProfile).addTo(buttons);

        //bouton pour changer le mdp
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