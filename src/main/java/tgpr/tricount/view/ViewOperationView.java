package tgpr.tricount.view;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.gui2.dialogs.DialogWindow;
import tgpr.framework.ColumnSpec;
import tgpr.framework.ObjectTable;
import tgpr.tricount.controller.ViewOperationController;
import tgpr.tricount.model.Operation;
import tgpr.tricount.model.Repartition;
import tgpr.tricount.model.User;

import java.text.DecimalFormat;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ViewOperationView extends DialogWindow {

    private final ViewOperationController controller;
    private final User user;

    private final Operation operation;

    public final Label labelTitle;
    public final Label labelAmount;
    public final Label labelDate;
    public final Label labelPaidBy;
    private final Button btnEditOperation;

    public Button btnUp = new Button("Up");

    public Button btnDown= new Button("Down");

    private final Button btnClose = new Button("Close");

    private final ObjectTable<Repartition> tabForWhom;


    public ViewOperationView(ViewOperationController controller, User user, Operation operation) {
        super("View Expense Detail");
        this.controller = controller;
        this.user = user;
        this.operation = operation;

        setHints(List.of(Hint.CENTERED, Hint.MODAL));
        setCloseWindowWithEscape(true);

        DecimalFormat df = new DecimalFormat("#0.00 €") ;

        //PANEL 1
        Panel root = new Panel();
        setComponent(root);

        Panel fields = new Panel().setLayoutManager(new GridLayout(2).setTopMarginSize(1)).addTo(root);

        fields.addComponent(new Label("Title: ").addTo(root));
        labelTitle = new Label("").addTo(fields);

        fields.addComponent(new Label("Amount:").addTo(root));
        labelAmount = new Label("").addTo(fields);

        fields.addComponent(new Label("Date:").addTo(root));
        //labelDate = new Label("").addTo(fields);

        fields.addComponent(new Label("Paid by:").addTo(root));
        labelPaidBy = new Label("").addTo(fields);


        new EmptySpace().addTo(root);

        //TABLEAU DE REPARTITION
        fields.addComponent(new Label("For whom:").addTo(root));


        tabForWhom = new ObjectTable<>(
                new ColumnSpec<>("Participant", Repartition::getUser),
                new ColumnSpec<>("Weight", Repartition::getWeight),
                new ColumnSpec<>(String.format("%10s", "Amount"), m -> String.format("%10s", df.format(controller.rightAmount(m.getOperation(),m.getUser()))))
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
        refresh();
        //close();
    }

    private void upButton() {
        controller.upButton();
    }

    private void downButton() {
        controller.downButton();
    }


    private void reloadData() {
        tabForWhom.clear();
        var repartitions = controller.getRepartitionx();
        tabForWhom.add(repartitions);
        //System.out.println("Je mets à jour.");
    }

    private void refresh() {
        if (user != null) {

            DecimalFormat df = new DecimalFormat("#0.00 €") ;

            labelTitle.setText(operation.getTitle());
            labelTitle.addStyle(SGR.BOLD);

            labelDate.setText(operation.getOperationDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")).toString());;
            labelDate.addStyle(SGR.BOLD);

            double operationAmount = operation.getAmount();
            labelAmount.setText(df.format(operationAmount));
            labelAmount.addStyle(SGR.BOLD);


            labelPaidBy.setText(operation.getInitiator().toString());
            labelPaidBy.addStyle(SGR.BOLD);

            reloadData();

        }
    }

    public ObjectTable<Repartition>getTabForWhom(){
        return tabForWhom;
    }

}
