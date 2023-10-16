package tgpr.tricount.view;
import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.gui2.dialogs.DialogWindow;
import com.googlecode.lanterna.input.KeyStroke;
import tgpr.tricount.controller.TestController;
import tgpr.tricount.controller.ViewTricountController;
import tgpr.framework.Configuration;
import tgpr.framework.Layouts;
import tgpr.framework.ViewManager;
import tgpr.tricount.controller.ViewTricountController;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.gui2.ComboBox;
import com.googlecode.lanterna.gui2.Label;
import tgpr.framework.Tools;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.gui2.BasicWindow;
import com.googlecode.lanterna.gui2.EmptySpace;
import com.googlecode.lanterna.gui2.Panel;
import com.googlecode.lanterna.gui2.table.Table;
import tgpr.framework.ColumnSpec;
import tgpr.framework.ObjectTable;
import tgpr.framework.Tools;
import tgpr.framework.ViewManager;

import tgpr.framework.Margin;
import tgpr.framework.Spacing;
import tgpr.tricount.model.Operation;
import tgpr.tricount.model.Tricount;
import tgpr.tricount.model.User;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.gui2.BasicWindow;
import com.googlecode.lanterna.gui2.EmptySpace;
import com.googlecode.lanterna.gui2.Panel;
import com.googlecode.lanterna.gui2.table.Table;
import tgpr.framework.ColumnSpec;
import tgpr.framework.ObjectTable;
import tgpr.framework.Tools;
import tgpr.framework.ViewManager;


import java.util.List;


public class ViewTricountView extends DialogWindow{
    private ViewTricountController controller;
   // private final Tricount tricount;
    private final Button btnBalance;
    private final Button btnNewExpense;
    private final Button btnEditTricount;
    private final Button btnClose;
    //private final ObjectTable<Tricount> tabTricount;
    private final Label lblTitle;
    private final Label lblDescription;
    private final Label lblCreatedby;
    private final Label lblDate;
    private final Label lblTotalExpenses;
    private final Label lblMyExpenses;
    private final Label lblMyBalance;
    private final ObjectTable<Operation> tabOpertaion;

    public ViewTricountView(ViewTricountController controller) {
        super("View tricount");
        this.controller = controller;
       // this.tricount = tricount;

        setHints(List.of(Hint.CENTERED));
        setCloseWindowWithEscape(true);

        Panel root = new Panel();
        setComponent(root);
        new EmptySpace().addTo(root);

        Panel fields = new Panel().setLayoutManager(new GridLayout(2).setTopMarginSize(1)).addTo(root);

        fields.addComponent(new Label("Title:"));
        lblTitle = new Label("").addTo(fields).addStyle(SGR.BOLD);

        fields.addComponent(new Label("Descritpion:"));
        lblDescription = new Label("").addTo(fields).addStyle(SGR.BOLD);

        fields.addComponent(new Label("Created by:"));
        lblCreatedby = new Label("").addTo(fields).addStyle(SGR.BOLD);

        fields.addComponent(new Label("Date:"));
        lblDate = new Label("").addTo(fields).addStyle(SGR.BOLD);

        fields.addComponent(new Label("Total Expense:"));
        lblTotalExpenses = new Label("").addTo(fields).addStyle(SGR.BOLD);

        fields.addComponent(new Label("My Expenses:"));
        lblMyExpenses = new Label("").addTo(fields).addStyle(SGR.BOLD);

        fields.addComponent(new Label("My Balance:"));
        lblMyBalance = new Label("").addTo(fields).addStyle(SGR.BOLD);

        new EmptySpace().addTo(root);
    
    tabOpertaion = new ObjectTable<>(
            new ColumnSpec<>("Operation               ", Operation::getTitle),
            new ColumnSpec<>("Amount", Operation::getAmount),
            new ColumnSpec<>("Paid by",Operation::getTricountId),
            new ColumnSpec<>("Date",m -> m.getOperationDate().asString())
    );

     root.addComponent(tabOpertaion);
     tabOpertaion.setPreferredSize(new TerminalSize(ViewManager.getTerminalColumns(), 15));
  reloadData();

    Panel buttons = new Panel().setLayoutManager(new LinearLayout(Direction.HORIZONTAL)).setLayoutData(Layouts.LINEAR_CENTER).addTo(root);
    btnBalance = new Button("Balance").addTo(buttons);
    btnNewExpense = new Button("New Expense").addTo(buttons);
    btnEditTricount = new Button("Edit Tricount").addTo(buttons);
    btnClose = new Button("Close").addTo(buttons);
    }

    public void reloadData() {
        tabOpertaion.clear();
        var operations = controller.getOperation();
    tabOpertaion.add(operations);
    }
//    int id = Tricount.getByKey(id);
//
//        var tricount = controller.getTricount(id);
//
//        tabTricount.add(tricount);

}

//    public static void test(){
//        controller.test();
//    }
//
//  private final ObjectTable<Operation> table;
//
//    private final Button title.Operation() {
//        return title.Operation();
//    }
//    public ViewTricountView(ViewTricountController controller){
//        this.controller = controller;
//
//
//        setTitle("View Tricount Detail");
//        setHints(List.of(Hint.EXPANDED));
//
//        Panel root = new Panel();
//        setComponent(root);
//
//        new EmptySpace().addTo(root);
//
//        Panel panel = new Panel().setLayoutManager(new GridLayout(2).setTopMarginSize(1).setVerticalSpacing(1)).setLayoutData(Layouts.LINEAR_CENTER).addTo(root);
//    }

