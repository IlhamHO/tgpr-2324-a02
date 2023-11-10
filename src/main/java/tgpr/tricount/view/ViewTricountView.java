package tgpr.tricount.view;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.gui2.dialogs.DialogWindow;

import tgpr.framework.ColumnSpec;
import tgpr.framework.Layouts;
import tgpr.framework.ObjectTable;
import tgpr.framework.ViewManager;
import tgpr.tricount.controller.ViewTricountController;
import tgpr.tricount.model.Operation;
import tgpr.tricount.model.Tricount;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.List;

public class ViewTricountView extends DialogWindow {
    private Panel root;
    private final ViewTricountController controller;
    private  Tricount tricount;
    private Button btnBalance;
    private Button btnNewExpense;
    private Button btnEditTricount;
    private Button btnClose;
    private Label lblTitle;
    private Label lblDescription;
    private Label lblCreatedby;
    private Label lblDate;
    private Label lblTotalExpenses;
    private Label lblMyExpenses;
    private Label lblMyBalance;
    private ObjectTable<Operation> tabOperation;
    private List<Operation> operations;

    private void closeWindow() {
        controller.listTricountsView.followsTxtBoxFilter();
        close();
    }
    public ViewTricountView(ViewTricountController controller, Tricount tricount) {
        super("View Tricount Detail");
        this.controller = controller;
        this.tricount = tricount;
        createView();
    }

    private void editTricount() {
        controller.editTricount();
        fillTricount();
    }

    private void newExpense() {
        controller.newExpense(this);
    }

    private void balance() {
        controller.balance();
    }

    private void createView() {
        setHints(List.of(Hint.CENTERED, Hint.MODAL));
        setCloseWindowWithEscape(true);
        setFixedSize(new TerminalSize(60, 20));

        root = new Panel();
        setComponent(root);

        if (tricount != null) {
            createTricountView();
            new EmptySpace().addTo(root);
            operations = controller.tricountOprations();
            if (operations.size() > 0)
                creatOperationView();
            else {
                Label msg = new Label("No operation yet!").setForegroundColor(TextColor.ANSI.RED);
                msg.addTo(root);
                new EmptySpace().addTo(root);
            }
            createButtonsView();
        }
    }

    private void createTricountView() {

        Panel fields = new Panel().setLayoutManager(new GridLayout(2).setTopMarginSize(1));
        root.addComponent(1, fields);
        fields.addComponent(new Label("Title:").addTo(root));
        lblTitle = new Label("").addTo(fields).addStyle(SGR.BOLD);
        fields.addComponent(new Label("Descritpion:").addTo(root));
        lblDescription = new Label("").addTo(fields).addStyle(SGR.BOLD);
        fields.addComponent(new Label("Created by:").addTo(root));
        lblCreatedby = new Label("").addTo(fields).addStyle(SGR.BOLD);
        fields.addComponent(new Label("Date:").addTo(root));
        lblDate = new Label("").addTo(fields).addStyle(SGR.BOLD);
        fields.addComponent(new Label("Total Expense:").addTo(root));
        lblTotalExpenses = new Label("").addTo(fields).addStyle(SGR.BOLD);
        fields.addComponent(new Label("My Expenses:").addTo(root));
        lblMyExpenses = new Label("").addTo(fields).addStyle(SGR.BOLD);
        fields.addComponent(new Label("My Balance:").addTo(root));
        lblMyBalance = new Label("").addTo(fields).addStyle(SGR.BOLD);

        fillTricount();
    }

    private void fillTricount() {
        DecimalFormat df = new DecimalFormat("#0.00 €");
        df.setRoundingMode(RoundingMode.HALF_DOWN);
        Double d;
        if (tricount != null) {
            lblTitle.setText(tricount.getTitle());
            if (tricount.getDescription() != null && !tricount.getDescription().isEmpty()  ) {
                lblDescription.setText(tricount.getDescription());
            } else {
                lblDescription.setText("No description");
                lblDescription.addStyle(SGR.ITALIC);
            }

            lblCreatedby.setText(tricount.getCreator().toString());
            lblDate.setText(tricount.getCreatedAt().toString());
            d = controller.totalExpenses();
            lblTotalExpenses.setText(df.format(d));
            d = controller.myBalance();
            lblMyBalance.setText(df.format(d));
            d = controller.myExpenses();
            lblMyExpenses.setText(df.format(d));
            d = controller.myBalance();
            String myBalanceText = df.format(d);
            lblMyBalance.setText(myBalanceText);
            if (d < 0) {
                lblMyBalance.setForegroundColor(TextColor.ANSI.RED);
            } else {
                lblMyBalance.setForegroundColor(TextColor.ANSI.BLACK);
            }
            d = controller.myExpenses();
            lblMyExpenses.setText(df.format(d));
        }
    }


    private void creatOperationView() {
        DecimalFormat df = new DecimalFormat("#0.00 €") ;
        df.setRoundingMode(RoundingMode.HALF_DOWN);

        tabOperation = new ObjectTable<>(
                new ColumnSpec<>("Operation               ", Operation::getTitle),
                new ColumnSpec<>(String.format("%10s", "Amount"), m -> String.format("%10s", df.format(m.getAmount()))),
                new ColumnSpec<>("Paid by    ", Operation::getInitiator),
                new ColumnSpec<Operation>("Date", m -> m.getOperationDate().toString())
        );

        tabOperation.setSelectAction(() -> {
            var operation = tabOperation.getSelected();
            controller.viewOperation(operation);
            fillOperationsView();
            tabOperation.setSelected(operation);
        });
        fillOperationsView();
        root.addComponent(2, tabOperation);
        tabOperation.setPreferredSize(new TerminalSize(ViewManager.getTerminalColumns(), 20));
    }





        private void fillOperationsView(){
            tabOperation.clear();
            tabOperation.add(operations);
        }

            private void createButtonsView(){
                Panel buttons = new Panel().setLayoutManager(new LinearLayout(Direction.HORIZONTAL)).setLayoutData(Layouts.LINEAR_CENTER).addTo(root);
                root.addComponent(3, buttons);
                if (tricount != null) {
                    btnBalance = new Button("Balance", this::balance).addTo(buttons);
                    btnNewExpense = new Button("New Expense", this::newExpense).addTo(buttons);
                    btnEditTricount = new Button("Edit Tricount", this::editTricount).addTo(buttons);
                }
                btnClose = new Button("Close", this::closeWindow).addTo(buttons);
            }


            public void refresh() {
                tricount = controller.tricountReload();
                if (tricount == null) {
                    root.removeAllComponents();
                    createView();
                } else {
                    fillTricount();
                    reloadData();
                }
            }


            public void reloadData () {
                operations = controller.tricountOprations();
                if (!operations.isEmpty()) {
                    fillOperationsView();
                } else {
                    root.removeComponent(tabOperation);
                    Label lp = new Label("No operation yet!").setForegroundColor(TextColor.ANSI.RED);
                    root.addComponent(2, lp);
                    root.addComponent(3, new EmptySpace());
                }
            }
        }




