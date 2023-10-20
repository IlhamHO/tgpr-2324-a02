package tgpr.tricount.view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.gui2.dialogs.DialogWindow;
import com.googlecode.lanterna.input.KeyStroke;
import tgpr.framework.Layouts;
import tgpr.framework.Margin;
import tgpr.framework.Spacing;
import tgpr.tricount.controller.AddTricountController;

import java.util.List;

public class AddTricountView extends DialogWindow {
    private final AddTricountController controller;
    private final TextBox txtTitle = new TextBox();
    private final TextBox txtDescription = new TextBox("", TextBox.Style.MULTI_LINE);
    private final Button btnCreate = new Button("Create");
    private final Button btnCancel = new Button("Cancel");
    public AddTricountView(AddTricountController controller) {

        super("Create a new Tricount");

        this.controller = controller;

        setHints(List.of(Hint.CENTERED, Hint.MODAL));
        setCloseWindowWithEscape(true);

        Panel root = Panel.verticalPanel();
        setComponent(root);

        createFieldsPanel().addTo(root);
        createButtonsPanel().addTo(root);

        txtTitle.takeFocus();
    }
    private Panel createFieldsPanel() {
        Panel panel = Panel.gridPanel(2,
                        Margin.of(1),
                        Spacing.of(1))
                .center()
                .setPreferredSize(new TerminalSize(45,8));

        panel.addComponent(new Label("Title:"));
        txtTitle.addTo(panel).setPreferredSize(new TerminalSize(20,1));
        txtTitle.setTextChangeListener((txt, byUser) -> validate());

        panel.addComponent(new Label("Description:"));
        txtDescription.addTo(panel).setPreferredSize(new TerminalSize(30,3));
        txtDescription.setTextChangeListener((txt, byUser) -> validate());

        return panel;
    }
    private Panel createButtonsPanel() {

        Panel panel = Panel.horizontalPanel().end();

        btnCreate.addTo(panel).setEnabled(false).addListener(button -> create());
        btnCancel.addTo(panel).addListener(button -> cancel());

        return panel;

    }
    private void create(){
        controller.createTricount(txtTitle.getText(),txtDescription.getText());
        close();
    }
    private void cancel(){
        close();
    }
    private boolean isFulfilled() {
        return (!txtTitle.getText().isEmpty() && !txtDescription.getText().isEmpty());
    }
    private void validate(){
        btnCreate.setEnabled(isFulfilled());
    }
}
