package tgpr.tricount.view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.gui2.dialogs.DialogWindow;
import tgpr.framework.Controller;
import tgpr.framework.Error;
import tgpr.framework.Margin;
import tgpr.framework.Spacing;
import tgpr.tricount.controller.EditTricountController;
import tgpr.tricount.controller.ListTricountsController;
import tgpr.tricount.model.Security;
import tgpr.tricount.model.Subscription;
import tgpr.tricount.model.Tricount;
import tgpr.tricount.model.User;

import java.util.List;

public class EditTricountView extends DialogWindow {
    private final EditTricountController controller;
    private final TextBox txtTitle = new TextBox();
    private final Label lblTitleError = new Label("");
    private final TextBox txtDescription = new TextBox("", TextBox.Style.MULTI_LINE);
    private final Label lblDescriptionError = new Label("");
    private final ActionListBox lstUserInTricount = new ActionListBox();
    private final ComboBox<String> comboBox = new ComboBox<>();
    private final Button btnAdd = new Button("Add");
    private final Button btnTemplate = new Button("Template");
    private final Button btnCancel = new Button("Cancel");
    private final Button btnSave = new Button("Save");
    private final Button btnDelete = new Button("Delete");
    public EditTricountView(EditTricountController controller){
        super("Edit Tricount");
        this.controller = controller;

        setHints(List.of(Hint.CENTERED, Hint.MODAL));
        setCloseWindowWithEscape(true);

        Panel root = Panel.verticalPanel();
        setComponent(root);

        createFieldsPanel().addTo(root);
        createComboBoxPanel().addTo(root);
        createButtonsPanel().addTo(root);

        txtTitle.takeFocus();
    }
    private Panel createFieldsPanel() {
        Panel panel = Panel.gridPanel(2, Margin.of(0), Spacing.of(0)).center();

        panel.addComponent(new Label("Title:"));
        txtTitle.addTo(panel).setPreferredSize(new TerminalSize(20, 1));
        panel.addComponent(new EmptySpace());
        lblTitleError.addTo(panel).setForegroundColor(TextColor.ANSI.RED);
        txtTitle.setText(controller.titleTricount());
        txtTitle.setTextChangeListener((txt, byUser) -> validate());

        panel.addComponent(new Label("Description:"));
        txtDescription.addTo(panel).setPreferredSize(new TerminalSize(30, 3));
        panel.addComponent(new EmptySpace());
        lblDescriptionError.addTo(panel).setForegroundColor(TextColor.ANSI.RED);
        txtDescription.setText(controller.descriptionTricount());
        txtDescription.setTextChangeListener((txt, byUser) -> validate());

        panel.addComponent(new Label("Subscribers:"));
        lstUserInTricount.addTo(panel);
        reloadSubscribers();

        return panel;
    }
    private Panel createComboBoxPanel(){
        Panel panel = Panel.horizontalPanel().end();

        comboBox.addTo(panel).sizeTo(25);
        comboBox.addItem("-- Select a User --");

        for(var user: controller.getTricount().getNotParticipants()) {
            comboBox.addItem(user.toString());
        }
        btnAdd.addTo(panel).sizeTo(6,2).addListener(button -> addBtnAction(comboBox.getSelectedItem()));

        return panel;
    }
    private void refreshComboBox(){
        comboBox.clearItems();

        comboBox.addItem("-- Select a User --");
        for(var user: controller.getTricount().getNotParticipants()) {
            comboBox.addItem(user.toString());
        }
    }
    private Panel createButtonsPanel() {

        Panel panel = Panel.horizontalPanel().end();

        btnDelete.addTo(panel).addListener(button -> delete());
        btnSave.addTo(panel).addListener(button -> save());
        btnTemplate.addTo(panel).addListener(button -> template());
        btnCancel.addTo(panel).addListener(button -> cancel());

        return panel;
    }
    private void template(){
        controller.getTemplates(Tricount.getByTitleAndUser(controller.titleTricount(), Security.getLoggedUser()));
    }
    private void cancel(){
        close();
    }
    private boolean isFulfilled() {
        return true;
    }
    private void validate(){
        String title = controller.titleTricount();
        String description = txtDescription.getText().trim();
        boolean checkTitle = true;
        boolean checkDescrip = true;

        if(txtTitle.getText().compareTo("") == 0) {
            lblTitleError.setText("Not empty");
            checkTitle = false;
            btnSave.setEnabled(false);
        }
        else if (controller.tricountExists(txtTitle.getText()) && title.compareTo(txtTitle.getText())!=0){
            lblTitleError.setText("Already Exist");
            checkTitle = false;
            btnSave.setEnabled(false);
        }
        if (txtDescription.getText().compareTo("")!=0 && description.length()<3) {
            lblDescriptionError.setText("3 caracters min");
            checkDescrip = false;
            btnSave.setEnabled(false);
        }
        else if (description.length()>1024){
            lblDescriptionError.setText("Description too long");
            checkDescrip = false;
            btnSave.setEnabled(false);
        }
        if(checkTitle)
            lblTitleError.setText("");
        if(checkDescrip){
            lblDescriptionError.setText("");
        if(checkDescrip && checkTitle)
            btnSave.setEnabled(true);
        }
    }
    private void delete(){
        controller.deleteTricount();
    }
    private void save(){

        controller.btnsaveTricount(txtTitle.getText(), txtDescription.getText());
        close();

    }

    private void reloadSubscribers() {
        //Remove ActionList Items
        lstUserInTricount.clearItems();
        //Add new items in ActionList
        var list = controller.participants();
        for (User user : controller.participants()) {
            lstUserInTricount.addItem(user.getFullName()
                            + ((controller.userHasSpent(user)
                                || controller.isCreator(user.getId())) ? " (*)" : ""),
                    () -> removeUserFromTricount(user.getId(), lstUserInTricount.getSelectedIndex()));
        }
    }
    private void removeUserFromTricount(int userId, int selectedIdx){
        var subscription = Subscription.getByKey(controller.getTricount().getId(),userId);
        var user = User.getByKey(userId);

        if (!controller.isCreator(userId)
            && !controller.userHasSpent(user)){
            subscription.delete();
            subscription.reload();
            reloadSubscribers();
            refreshComboBox();
        } else {
            Controller.showError(new Error("You may not remove this participant" +
                    " because\n he is the creator or he is implied in one or\n more expenses!"));
        }
    }
    private void addBtnAction(String userName){
        controller.btnAddUserOnTricount(userName);
        reloadSubscribers();
        refreshComboBox();
    }

}