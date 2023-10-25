package tgpr.tricount.view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.gui2.Button;
import com.googlecode.lanterna.gui2.Label;
import com.googlecode.lanterna.gui2.Panel;
import com.googlecode.lanterna.gui2.dialogs.DialogWindow;
import tgpr.framework.Margin;
import tgpr.framework.Spacing;
import tgpr.tricount.controller.AddOperationController;
import tgpr.tricount.model.Repartition;
import tgpr.tricount.model.Template;
import tgpr.tricount.model.User;

import java.awt.*;
import java.util.List;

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
        private final TextBox txtTitle = new TextBox().sizeTo(45);
        private final Label titleError = new Label("minimum 3 chars").setForegroundColor(TextColor.ANSI.RED);

        //Amount
        private final Label amount = new Label("Amount:");
        private final TextBox txtAmount = new TextBox().sizeTo(9);
        private final Label amountError = new Label("amount must be positive").setForegroundColor(TextColor.ANSI.RED);

        //Date
        private final Label date = new Label("Date:");
        private final TextBox txtDate = new TextBox().sizeTo(10);
        private final Label dateError = new Label("date may not be in the future").setForegroundColor(TextColor.ANSI.RED);

        //Paid by
        private final Label paid = new Label("Paid by:");
        private final ComboBox<User> users = new ComboBox<User>();

        //Repartition template
        private final Label repartition = new Label("Use a repartition template (optional):")
                .sizeTo(20);
        private final Panel subRepartitionPanel = Panel.horizontalPanel();
            //Sub panel repartition
            private final ComboBox<Template> customRepartition = new ComboBox<Template>();
            private final Button apply = new Button("Apply");

        //Weight
        private final Label weight = new Label("For whom:\n(weight: ←/→ or -/+)");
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
            txtTitle.addTo(grid);

            grid.addEmpty();
            titleError.addTo(grid);

            amount.addTo(grid);
            txtAmount.addTo(grid);

            grid.addEmpty();
            amountError.addTo(grid);

            date.addTo(grid);
            txtDate.addTo(grid);

            grid.addEmpty();
            dateError.addTo(grid);

            paid.addTo(grid);
            users.addTo(grid);

            repartition.addTo(grid);
            subRepartitionPanel.addTo(grid);
                customRepartition.addTo(subRepartitionPanel);
                apply.addTo(subRepartitionPanel);

            weight.addTo(grid);
            repartitionList.addTo(grid);

            grid.addEmpty();
            weightError.addTo(grid);

        buttons.addTo(root);
            save.addTo(buttons);
            saveRepartition.addTo(buttons);
            cancel.addTo(buttons);

        txtTitle.takeFocus();
    }
}
