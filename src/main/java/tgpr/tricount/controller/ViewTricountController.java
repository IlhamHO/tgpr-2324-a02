package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.Panel;
import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Controller;
import tgpr.tricount.model.Operation;
import tgpr.tricount.model.Repartition;
import tgpr.tricount.model.Tricount;
import tgpr.tricount.model.User;
import tgpr.tricount.view.ListTricountsView;
import tgpr.tricount.view.ViewTricountView;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

import static tgpr.tricount.model.Security.getLoggedUser;

public class ViewTricountController extends Controller {
    private final Tricount tricount;
    public final ListTricountsView listTricountsView;
    public final Panel tricountPanel;
    private final User user;

    public ViewTricountController(Tricount tricount, User user,
                                  ListTricountsView listTricountsView, Panel tricountPanel){
        this.tricount = tricount;
        this.tricountPanel = tricountPanel;
        this.user=getLoggedUser();
        this.listTricountsView = listTricountsView;
    }

    @Override
    public Window getView() {
        return new ViewTricountView(this, tricount);
    }
    public Double totalExpenses(){
        List<Operation> operationList=this.tricount.getOperations();
        double totalExpense= 0.0;
        for(Operation operation : operationList ){
            totalExpense +=operation.getAmount();
        }
        return totalExpense;
    }

    public Double myBalance(){
        double myPayment = 0.0;
        List<Operation> operationList = this.tricount.getOperations();
        for (Operation operation : operationList) {
            if(Objects.equals(operation.getInitiator(), this.user)){
                myPayment+=operation.getAmount();
            }
        }
        return myPayment-this.myExpenses();
    }

    public Double myExpenses(){
        Repartition repartition;
        int sumRepatitionWeight;
        double myExpenses = 0.0;
        List<Operation> operationList = this.tricount.getOperations();
        List<User> participants = this.tricount.getParticipants();
        for (Operation operation : operationList) {
            sumRepatitionWeight = 0;
            for (User participant : participants) {
                repartition = Repartition.getByKey(operation.getId(),participant.getId());
                if (repartition == null)
                    continue;
                sumRepatitionWeight += repartition.getWeight();
            }
            repartition = Repartition.getByKey(operation.getId(),user.getId());
            if (repartition != null) {
                myExpenses += operation.getAmount() * ((double) repartition.getWeight() / sumRepatitionWeight);
            }
        }
        return myExpenses;
    }

    public List<Operation> tricountOprations(){
        List<Operation> operations = this.tricount.getOperations();
        // Tri personnalisé basé sur la dernière colonne (Date avec l'heure)
        Collections.sort(operations, (op1, op2) -> op2.getCreatedAt().compareTo(op1.getCreatedAt()));
        return operations;
    }

    public void viewOperation(Operation operation, ViewTricountView viewTricountView) {
        Controller.navigateTo(new ViewOperationController(user, operation, listTricountsView, viewTricountView, tricount));
        viewTricountView.reloadData();
    }

    public void balance() {
         Controller.navigateTo(new ViewBalanceController(tricount));
    }

    public void editTricount(){
         Controller.navigateTo(new EditTricountController(tricount,user));
       // System.out.println("test");
    }

    public void newExpense(ViewTricountView viewTricountView){
        navigateTo(new AddOperationController(tricount, viewTricountView));
    }

    public Tricount tricountReload(){
        tricount.reload();
        return tricount;
    }
}