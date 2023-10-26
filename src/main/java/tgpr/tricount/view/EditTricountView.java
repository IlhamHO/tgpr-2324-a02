package tgpr.tricount.view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.gui2.dialogs.DialogWindow;
import tgpr.framework.Margin;
import tgpr.framework.Spacing;
import tgpr.tricount.controller.EditTricountController;
import tgpr.tricount.model.User;

import java.util.List;

public class EditTricountView extends DialogWindow {
    private final EditTricountController controller;
    private final TextBox txtTitle = new TextBox();
    private final TextBox txtDescription = new TextBox("", TextBox.Style.MULTI_LINE);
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

    }
    private Panel createFieldsPanel() {
        Panel panel = Panel.gridPanel(2,Margin.of(1),Spacing.of(1)).center();

        panel.addComponent(new Label("Title:"));
        txtTitle.addTo(panel).setPreferredSize(new TerminalSize(20,1));
        txtTitle.setText(controller.titleTricount());
        txtTitle.setTextChangeListener((txt, byUser) -> validate());

        panel.addComponent(new Label("Description:"));
        txtDescription.addTo(panel).setPreferredSize(new TerminalSize(30,3));
        txtDescription.setText(controller.descriptionTricount());
        txtDescription.setTextChangeListener((txt, byUser) -> validate());

        panel.addComponent(new Label("Subscribers:"));
        lstUserInTricount.addTo(panel);
        List<User> userInTricount = controller.participants();
        for(var user : userInTricount){
            lstUserInTricount.addItem(user.getFullName() + controller.CreatorTricount(user.getId() , controller.getTricount().getCreatorId()  )  + controller.userHasSpent(user), () -> supprimUserFromTricount());
        }
        return panel;
    }
    private Panel createComboBoxPanel(){
        Panel panel = Panel.horizontalPanel().end();

        comboBox.addTo(panel).sizeTo(25);
        comboBox.addItem("-- Select a User --");

        for(var user: controller.getTricount().getNotParticipants()) {
            comboBox.addItem(user.toString());
        }
        btnAdd.addTo(panel).sizeTo(6,2).addListener(button -> add());

        return panel;
    }
    private Panel createButtonsPanel() {

        Panel panel = Panel.horizontalPanel().end();

        btnDelete.addTo(panel).addListener(button -> delete());
        btnSave.addTo(panel).addListener(button -> save());
        btnTemplate.addTo(panel).addListener(button -> template());
        btnCancel.addTo(panel).addListener(button -> cancel());

        return panel;
    }
    private void add(){
        controller.btnAddUserOnTricount(comboBox.getText());
        while (lstUserInTricount.getItemCount() > 0) {
            lstUserInTricount.removeItem(0);
        }
        List<User> userInTricount = controller.participants();
        for(var user : userInTricount){
            lstUserInTricount.addItem(user.getFullName()
                    + controller.CreatorTricount(user.getId(), controller.getTricount().getCreatorId() )
                    + controller.userHasSpent(user), () -> supprimUserFromTricount());
        };
    }
    private void template(){

    }
    private void cancel(){
        close();
    }
    private boolean isFulfilled() {
        return true;
    }
    private void validate(){
        btnSave.setEnabled(isFulfilled());
    }
    private void delete(){

    }
    private void save(){

    }
    private void supprimUserFromTricount(){

    }
}
