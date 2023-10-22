package tgpr.tricount.view;
import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.gui2.Panel;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.gui2.dialogs.DialogWindow;
import tgpr.tricount.controller.ViewTricountController;
import tgpr.framework.Layouts;
import tgpr.framework.ViewManager;
import com.googlecode.lanterna.gui2.Label;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.gui2.EmptySpace;
import tgpr.framework.ColumnSpec;
import tgpr.framework.ObjectTable;

import tgpr.tricount.model.Operation;
import tgpr.tricount.model.Tricount;

//import java.util.Comparator;
import java.util.List;


public class ViewTricountView extends DialogWindow {
    private ViewTricountController controller;
    private final Tricount tricount;
    private final Button btnBalance;
    private final Button btnNewExpense;
    private final Button btnEditTricount;
    private final Button btnClose;
    private final Label lblTitle;
    private final Label lblDescription;
    private final Label lblCreatedby;
    private final Label lblDate;
    private final Label lblTotalExpenses;
    private final Label lblMyExpenses;
    private final Label lblMyBalance;
 //   private final TextBox txtTitle;
    private final ObjectTable<Operation> tabOperation;


    public ViewTricountView(ViewTricountController controller, Tricount tricount) {
        super("View Tricount Detail");
        this.controller = controller;
        this.tricount = tricount;
        // this.tricount = tricount;
        tricount = Tricount.getByKey(4);
        setHints(List.of(Hint.CENTERED));
        setCloseWindowWithEscape(true);

        setFixedSize(new TerminalSize(60, 20));

        Panel root = new Panel();
        setComponent(root);
        new EmptySpace().addTo(root);

        Panel fields = new Panel().setLayoutManager(new GridLayout(2).setTopMarginSize(1)).addTo(root);

        fields.addComponent(new Label("Title:"+" "+tricount.getTitle()));
        lblTitle = new Label("").addTo(fields).addStyle(SGR.BOLD);
       // txtTitle = new TextBox().addTo(fields);
//        new Label("Pseudo:").addTo(root);
//        txtPseudo = new TextBox(new TerminalSize(11, 1)).addTo(root)
//                .setValidationPattern(Pattern.compile("[a-z][a-z\\d]{0,7}"))
//                .setTextChangeListener((txt, byUser) -> validate())
//                .setReadOnly(member != null);
//        new EmptySpace().addTo(root);
//        errPseudo = new Label("").addTo(root)
//                .setForegroundColor(TextColor.ANSI.RED);

        fields.addComponent(new Label("Descritpion:"+" "+tricount.getDescription()));
        lblDescription = new Label("").addTo(fields).addStyle(SGR.BOLD);

        fields.addComponent(new Label("Created by:"+" "+ tricount.getCreator()));
        lblCreatedby = new Label("").addTo(fields).addStyle(SGR.BOLD);

        fields.addComponent(new Label("Date:" +" "+tricount.getCreatedAt().asString()));
        lblDate = new Label("").addTo(fields).addStyle(SGR.BOLD);

        fields.addComponent(new Label("Total Expense:"+" "));
        lblTotalExpenses = new Label("").addTo(fields).addStyle(SGR.BOLD);

        fields.addComponent(new Label("My Expenses:"));
        lblMyExpenses = new Label("").addTo(fields).addStyle(SGR.BOLD);

        fields.addComponent(new Label("My Balance:"));
        lblMyBalance = new Label("").addTo(fields).addStyle(SGR.BOLD);

        new EmptySpace().addTo(root);

        tabOperation = new ObjectTable<>(
                new ColumnSpec<>("Operation               ", Operation::getTitle),
                new ColumnSpec<>("Amount ", Operation::getAmount),
                new ColumnSpec<>("Paid by", Operation::getInitiator),
                new ColumnSpec<Operation>("Date", m ->m.getOperationDate().asString())
        );



        root.addComponent(tabOperation);
        tabOperation.setPreferredSize(new TerminalSize(ViewManager.getTerminalColumns(), 20));
        reloadData();

        Panel buttons = new Panel().setLayoutManager(new LinearLayout(Direction.HORIZONTAL)).setLayoutData(Layouts.LINEAR_CENTER).addTo(root);
        btnBalance = new Button("Balance").addTo(buttons);
        btnNewExpense = new Button("New Expense").addTo(buttons);
        btnEditTricount = new Button("Edit Tricount").addTo(buttons);
        btnClose = new Button("Close").addTo(buttons);
        ;
    }


    public void reloadData() {
        tabOperation.clear();
        var operations = controller.getOperation();
        tabOperation.add(operations);
    }
}
