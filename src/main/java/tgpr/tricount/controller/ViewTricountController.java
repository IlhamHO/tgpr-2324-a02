package tgpr.tricount.controller;

import java.util.List;

import com.googlecode.lanterna.gui2.Window;
import tgpr.tricount.model.Operation;
import tgpr.tricount.model.Repartition;
import tgpr.tricount.model.Tricount;
import tgpr.tricount.model.User;
import tgpr.tricount.view.ViewTricountView;
import tgpr.framework.Controller;


public class ViewTricountController extends Controller {
    private Tricount tricount;
    private User user;

    private final ViewTricountView view ;
    public ViewTricountController(Tricount tricount, User user){
        this.tricount = tricount;
        this.user= user;

        view = new ViewTricountView(this, tricount);

    }


    @Override
    public Window getView() {
        return view;
    }

//    public Tricount getTricount(int id) {
//        Tricount tricount = getTricount(id);
//        return t

    public Double totalExpenses(){
        List<Operation> operationList=this.tricount.getOperations();
        double totalExpense= 0.0;
        for(Operation operation : operationList ){
            totalExpense +=operation.getAmount();
        }
        return totalExpense;
    }

    public Double myBalance(){
        return 19.0;
    }

    public Double myExpenses(){
        Repartition repartition;
        List<Operation> operationList = this.tricount.getOperations();
        double myExpenses = 0.0;
        for (Operation operation : operationList) {
            repartition = Repartition.getByKey(operation.getId(),user.getId());
            myExpenses += operation.getAmount() * ((double) repartition.getWeight() /3);
        }
        return myExpenses;
    }

    public List<Operation> getOperations() {
        return tricount.getOperations();
    }
    public List<Tricount> getTricount(){return  Tricount.getAll();}


    public void exit() {
        System.exit(0);
    }
}


