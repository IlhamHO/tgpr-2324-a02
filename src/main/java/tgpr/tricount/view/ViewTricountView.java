package tgpr.tricount.view;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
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
    private final ObjectTable<Operation> tabOperation;
    public ViewTricountView(ViewTricountController controller, Tricount tricount) {
        super("View Tricount Detail");
        this.controller = controller;
        this.tricount = tricount;
        setHints(List.of(Hint.CENTERED,Hint.FIXED_SIZE));
        setCloseWindowWithEscape(true);
        setFixedSize(new TerminalSize(60, 20));
        root = new Panel();
        setComponent(root);
        Panel fields = new Panel().setLayoutManager(new GridLayout(2).setTopMarginSize(1)).addTo(root);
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
        new EmptySpace().addTo(root);
        DecimalFormat df = new DecimalFormat("#.00 €");
        df.setRoundingMode(RoundingMode.HALF_DOWN);
        tabOperation = new ObjectTable<>(
                new ColumnSpec<>("Operation               ", Operation::getTitle),
                new ColumnSpec<>(String.format("%10s","Amount"), m -> String.format("%10s", df.format(m.getAmount()))),
                new ColumnSpec<>("Paid by    ", Operation::getInitiator),
                new ColumnSpec<Operation>("Date", m ->m.getOperationDate().asString())
        );
        // Partie du code apres creation de view operation
//        tabOperation.setSelectAction(() -> {
//        var member = tabOperation.getSelected();
//        controller.viewOperation(operation);
//        reloadData();
//        tabOperation.setSelected(member);
//        });
        tabOperation.setSelectAction(() -> {
            var operation = tabOperation.getSelected();
            controller.viewOperation(operation);
            reloadData();
            tabOperation.setSelected(operation);
        });
        root.addComponent(tabOperation);
        tabOperation.setPreferredSize(new TerminalSize(ViewManager.getTerminalColumns(), 20));
        reloadData();
        Panel buttons = new Panel().setLayoutManager(new LinearLayout(Direction.HORIZONTAL)).setLayoutData(Layouts.LINEAR_CENTER).addTo(root);

        btnBalance = new Button("Balance",this::balance).addTo(buttons);
        btnNewExpense = new Button("New Expense",this::newExpense).addTo(buttons);
        btnEditTricount = new Button("Edit Tricount", this::editTricount).addTo(buttons);
        btnClose = new Button("Close", this::closeWindow).addTo(buttons);
        btnClose.addListener(new Button.Listener() {
            @Override
            public void onTriggered(Button button) {
                controller.listTricountsView.followsTxtBoxFilter();
            }
        });
        refresh();
    }
    private void editTricount() {controller.edit();
    }
    private void newExpense() {
        controller.newExpense(this);
    }
    private void balance() {
        controller.balance();
    }
    public void refresh(){
        DecimalFormat df = new DecimalFormat("#.00 €") ;
        df.setRoundingMode(RoundingMode.HALF_DOWN);
        Double d;
        if(tricount != null){
            lblTitle.setText(tricount.getTitle());
            if (tricount.getDescription() != null) {
                lblDescription.setText(tricount.getDescription());
            }

            if (tricount.getDescription() == null) lblDescription.setText("");
            else lblDescription.setText(tricount.getDescription());
            

            lblCreatedby.setText(tricount.getCreator().toString());
            lblDate.setText(tricount.getCreatedAt().asString());
            d =controller.totalExpenses();
            lblTotalExpenses.setText(df.format(d));
            d =controller.myBalance();
            lblMyBalance.setText(df.format(d));
            d =controller.myExpenses();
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
    public void reloadData() {
        tabOperation.clear();
        var operations = controller.tricountOprations();
        tabOperation.add(operations);
    }
    private void closeWindow() {

        //Refresh fenêtre parente
        var activeWindow = getTextGUI().getActiveWindow();
        System.out.println("Active window = "+activeWindow);

        System.out.println("Refresh de ListTricountsView");
        controller.listTricountsView.followsTxtBoxFilter(); //Commande de refresh

        activeWindow = getTextGUI().getActiveWindow();
        System.out.println("Active window = "+activeWindow);
        System.out.println("This = "+this);

        //Fermeture
        System.out.println("Tentative de fermeture de la fenêtre active...");
        System.out.println("Position : "+activeWindow.getPosition());

        close(); //commande de fermeture
    }
}