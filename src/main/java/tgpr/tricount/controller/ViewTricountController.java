package tgpr.tricount.controller;
import java.util.Collections;
import java.util.List;
import com.googlecode.lanterna.gui2.Window;
import tgpr.tricount.model.*;
import tgpr.tricount.view.ViewTricountView;
import tgpr.framework.Controller;
import tgpr.tricount.model.Security;
import static tgpr.tricount.model.Security.getLoggedUser;

public class ViewTricountController extends Controller {
    private final Tricount tricount;
    private final User user;
    private final ViewTricountView view ;
    public ViewTricountController(Tricount tricount, User user){
        this.tricount = tricount;
        this.user=getLoggedUser() ;
        view = new ViewTricountView(this, tricount);
    }
    @Override
    public Window getView() {
        return view;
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
            if (operation.getInitiator() != this.user)
                continue;
            myPayment += operation.getAmount() ;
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
        // Tri personnalisé basé sur la dernière colonne (Date)
        Collections.sort(operations, (op1, op2) -> op2.getOperationDate().compareTo(op1.getOperationDate()));
        return operations;
    }
    public void viewOperation(Operation operation) {
        System.out.println("en construction");
    }
    //public void balance() {
    //  Controller.navigateTo(new ViewbalanceController());
    // return controller.getBalance;
    //}
    public void balance() {
        //  Controller.navigateTo(new ViewbalanceController());
        // return controller.getBalance;
        System.out.println("test");
    }
    public void edit(){
         Controller.navigateTo(new EditTricountController(tricount,user));
       // System.out.println("test");
    }
    public void newExpense(){
        navigateTo(new AddOperationController(tricount));
    }
}
