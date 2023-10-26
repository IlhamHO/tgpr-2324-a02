package tgpr.tricount.view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.gui2.Button;
import com.googlecode.lanterna.gui2.Label;
import com.googlecode.lanterna.gui2.Panel;
import com.googlecode.lanterna.gui2.dialogs.DialogWindow;
import tgpr.framework.ErrorList;
import tgpr.framework.Margin;
import tgpr.framework.Spacing;
import tgpr.tricount.controller.AddOperationController;
import tgpr.tricount.model.Repartition;
import tgpr.tricount.model.Template;
import tgpr.tricount.model.Tricount;
import tgpr.tricount.model.User;

import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Date;
import java.util.List;

import static java.lang.Double.parseDouble;
import static java.lang.Integer.parseInt;

public class AddOperationView extends DialogWindow {
    //ATRIBUTES
    private AddOperationController controller;

    //GRAPHICAL ELEMENTS
        //Main window
        private final Panel root = Panel.verticalPanel(0);

        //Grid panel
        private final Panel grid = Panel.gridPanel(2)
                .sizeTo(60,15);

        //Title
        private final Label title = new Label("Title:");
        private final TextBox txtTitle = new TextBox().sizeTo(30);
        private final Label titleError = new Label("minimum 3 chars").setForegroundColor(TextColor.ANSI.RED);

        //Amount
        private final Label amount = new Label("Amount:");
        private final TextBox txtAmount = new TextBox().sizeTo(9);
        private final Label amountError = new Label("amount must be positive").setForegroundColor(TextColor.ANSI.RED);

        //Date
        private final Label date = new Label("Date:");
        private final TextBox txtDate = new TextBox().sizeTo(11);
        private final Label dateError = new Label("date may not be in the future").setForegroundColor(TextColor.ANSI.RED);
        private LocalDate operationDate = LocalDate.now();

        //Paid by
        private final Label paid = new Label("Paid by:");
        private final ComboBox<User> users = AddOperationController.getAllUsersInPayedByList();

        //Repartition template
        private final Label repartition = new Label("");
        private final Panel subRepartitionPanel = Panel.horizontalPanel();
            //Sub panel repartition
            private final ComboBox<Template> customRepartition = AddOperationController.templatesLoading();
            private final Button apply = new Button("Apply");

        //Weight
        private final Label weight = new Label("");
        private final CheckBoxList<Repartition> repartitionList = new CheckBoxList<Repartition>();
    private final Label weightError = new Label("you must select at least one").setForegroundColor(TextColor.ANSI.RED);

        //Buttons
        private final Panel buttons = Panel.horizontalPanel().end();
            private final Button save = new Button("Save").addTo(buttons);
            private final Button saveRepartition = new Button("Save Repartition as Template").addTo(buttons);
            private final Button cancel = new Button("Cancel").addTo(buttons);
    public AddOperationView(AddOperationController controller) {
        super("Add New Expense");
        this.controller = controller;
        setHints(List.of(Hint.CENTERED, Hint.MODAL));
        setComponent(root);

        root.addEmpty();

        grid.addTo(root);

            title.addTo(grid);
            txtTitle.addTo(grid).setTextChangeListener((a, b) -> validate());

            grid.addEmpty();
            titleError.addTo(grid);

            amount.addTo(grid);
            txtAmount.addTo(grid).setTextChangeListener((a,b) -> validate());

            grid.addEmpty();
            amountError.addTo(grid);

            date.addTo(grid);
            txtDate.addTo(grid).setTextChangeListener((a,b) -> validate());

            grid.addEmpty();
            dateError.addTo(grid);

            //Payed by
            paid.addTo(grid);
            users.addTo(grid);
            grid.addEmpty().addEmpty();

            //Repartition template
            repartition.addTo(grid).setText("Use a repartition\n template (optional):");
            subRepartitionPanel.addTo(grid);
                customRepartition.addTo(subRepartitionPanel);
                apply.addTo(subRepartitionPanel);
            grid.addEmpty().addEmpty();

            //Repartition list
            weight.addTo(grid).setText("For whom:\n(weight: ←/→ or -/+)");
            repartitionList.addTo(grid);

            grid.addEmpty();
            weightError.addTo(grid);

        //Buttons line
        buttons.addTo(root);
            save.addTo(buttons);
            saveRepartition.addTo(buttons);
            cancel.addTo(buttons);

        txtTitle.takeFocus();
    }
    private void validate(){
        var errors = new ErrorList();

        if (!txtTitle.getText().isEmpty()) {
            titleError.setVisible(txtTitle.getText().length() < 3);
            errors.add("wrong title");
        }
        if (!txtAmount.getText().isEmpty() && txtAmount.getText().isValidDouble()) {
            amountError.setVisible(parseDouble(txtAmount.getText()) <= 0);
            errors.add("wrong amount");
        }

        boolean dateErrorBool = false;

        try {
            DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            operationDate = LocalDate.parse(txtDate.getText(),format);
        } catch (DateTimeParseException e) {
            dateErrorBool=true;
        }

        if (!dateErrorBool){
            System.out.println("now : "+LocalDate.now());
            dateError.setVisible(operationDate.isAfter(LocalDate.now()));
            errors.add("wrong date");
        }
    }
}
