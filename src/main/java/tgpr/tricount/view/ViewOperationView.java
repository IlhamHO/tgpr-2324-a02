package tgpr.tricount.view;
import java.text.DecimalFormat;
import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.gui2.Button;
import com.googlecode.lanterna.gui2.GridLayout;
import com.googlecode.lanterna.gui2.Panel;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.gui2.dialogs.DialogWindow;
import tgpr.tricount.controller.ProfileController;
import tgpr.framework.Layouts;
import tgpr.framework.ViewManager;
import com.googlecode.lanterna.gui2.Label;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.gui2.EmptySpace;
import tgpr.framework.ColumnSpec;
import tgpr.framework.ObjectTable;
import java.util.List;

import tgpr.tricount.controller.ViewOperationController;
import tgpr.tricount.model.Operation;
import tgpr.tricount.model.Repartition;
import tgpr.tricount.model.Tricount;
import tgpr.tricount.model.User;

public class ViewOperationView extends DialogWindow {

    private final ViewOperationController controller;
    private final User user;

    private final Operation operation;

    private final Label labelTitle;
    private final Label labelAmount;
    private final Label labelDate;
    private final Label labelPaidBy;

    private final Label labelForWhom;
    private final Button btnEditOperation;

    private final Button btnUp = new Button("Up");

    private final Button btnDown= new Button("Down");

    private final Button btnClose = new Button("Close");

    private final ObjectTable<Repartition> tabForWhom;

    //private final Button btnEditOperation;

    public ViewOperationView(ViewOperationController controller, User user, Operation operation) {
        super("View Expense Detail");
        this.controller = controller;
        this.user = user;
        this.operation = operation;

        setHints(List.of(Hint.CENTERED, Hint.MODAL));
        setCloseWindowWithEscape(true);


        //PANEL 1
        Panel root = new Panel();
        setComponent(root);

        Panel fields = new Panel().setLayoutManager(new GridLayout(2).setTopMarginSize(1)).addTo(root);

        fields.addComponent(new Label("Title: ").addTo(root));
        labelTitle = new Label("").addTo(fields);

        fields.addComponent(new Label("Amount:").addTo(root));
        labelAmount = new Label("").addTo(fields);

        fields.addComponent(new Label("Date:").addTo(root));
        labelDate = new Label("").addTo(fields);

        fields.addComponent(new Label("Paid by:").addTo(root));
        labelPaidBy = new Label("").addTo(fields);


        new EmptySpace().addTo(root);

        //TABLEAU DE REPARTITION
        fields.addComponent(new Label("For whom:").addTo(root));
        labelForWhom = new Label("").addTo(fields);

        DecimalFormat df = new DecimalFormat("#.00 €");

        tabForWhom = new ObjectTable<>(
                new ColumnSpec<>("Participant", Repartition::getUserId), //à compléter avec methode
                new ColumnSpec<>("Weight", Repartition::getWeight), //à compléter avec methode
                new ColumnSpec<>(String.format("%10s", "Amount"), m -> String.format("%10s", df.format(controller.rightAmount(operation))))
        );

        fields.addComponent(tabForWhom);
        reloadData();

        //BUTTONS

        var buttons = new Panel().setLayoutManager(new LinearLayout(Direction.HORIZONTAL));

        btnUp.addTo(buttons).addListener(button -> upButton());
        btnDown.addTo(buttons).addListener(button -> downButton());
        btnEditOperation = new Button("Edit", this::editOperation).addTo(buttons);
        btnClose.addTo(buttons).addListener(button -> this.close());



        root.addComponent(buttons, LinearLayout.createLayoutData(LinearLayout.Alignment.Center));
        refresh();


        //Panel buttons = new Panel().setLayoutManager(new LinearLayout(Direction.HORIZONTAL)).setLayoutData(Layouts.LINEAR_CENTER).addTo(root);
        //btnEditOperation = new Button("Edit", this::edit).addTo(buttons);
    }

    private void editOperation() {
        controller.editOperation();
        close();
    }

    private void upButton() {
        controller.upButton();
    }

    private void downButton() {
        controller.downButton();
    }


    private void reloadData() {
        tabForWhom.clear();
        var repartions = controller.getRepartionx();
        tabForWhom.add(repartions);
    }

    private void refresh() {
        if (user != null) {

            DecimalFormat df = new DecimalFormat("#.00 €") ;

            labelTitle.setText(operation.getTitle());
            labelTitle.addStyle(SGR.BOLD);

            labelDate.setText(operation.getOperationDate().asString());
            labelDate.addStyle(SGR.BOLD);

            double operationAmount = operation.getAmount();
            labelAmount.setText(df.format(operationAmount));
            labelAmount.addStyle(SGR.BOLD);


            labelPaidBy.setText(user.getFullName());
            labelPaidBy.addStyle(SGR.BOLD);

        }
    }
}
