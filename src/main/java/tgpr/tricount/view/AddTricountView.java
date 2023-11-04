package tgpr.tricount.view;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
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
    private final Label txtTitleError = new Label("minimum 3 chars")
            .setForegroundColor(TextColor.ANSI.RED).addStyle(SGR.BOLD)
            .setVisible(false);
    private final TextBox txtDescription = new TextBox("", TextBox.Style.MULTI_LINE);
    private final Label txtDescriptionError = new Label("minimum 3 chars")
            .setForegroundColor(TextColor.ANSI.RED_BRIGHT).addStyle(SGR.BOLD)
            .setVisible(false);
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
                        Spacing.of(0))
                .center()
                .setPreferredSize(new TerminalSize(45,8));
        //TITLE FIELD & ERROR LABEL
        panel.addComponent(new Label("Title:"));
        txtTitle.addTo(panel).setPreferredSize(new TerminalSize(20,1));
        txtTitle.setTextChangeListener((txt, byUser) -> validate());
        panel.addEmpty();
        txtTitleError.addTo(panel);


        //DESCRIPTION FIELD & ERROR LABEL
        panel.addComponent(new Label("Description:"));
        txtDescription.addTo(panel).setPreferredSize(new TerminalSize(30,3));
        txtDescription.setTextChangeListener((txt, byUser) -> validate());
        panel.addEmpty();
        txtDescriptionError.addTo(panel);

        return panel;
    }
    private Panel createButtonsPanel() {

        Panel panel = Panel.horizontalPanel().end();

        btnCreate.addTo(panel).setEnabled(false).addListener(button -> create());
        btnCancel.addTo(panel).addListener(button -> cancel());

        return panel;

    }
    private void create(){
        String title = txtTitle.getText();
        String description = txtDescription.getText().isEmpty() ? null : txtDescription.getText();

        controller.createTricount(controller.sanitizeSql(title),
                (description == null ? null : controller.sanitizeSql(description)));

        close();
        controller.listTricountsView.followsTxtBoxFilter();
    }
    private void cancel(){
        close();
    }
    private boolean isFulfilled() {
        return (!txtTitle.getText().isEmpty()
                    && txtTitle.getText().length() >= 3
                    && (txtDescription.getText().isEmpty() || (txtDescription.getText().length() >= 3)));
    }
    private void validate(){
        btnCreate.setEnabled(isFulfilled());
        txtTitleError.setVisible(txtTitle.getText().length() < 3 &&
                !txtTitle.getText().isEmpty());
        txtDescriptionError.setVisible(txtDescription.getText().length() < 3 &&
                !txtDescription.getText().isEmpty());
    }
}