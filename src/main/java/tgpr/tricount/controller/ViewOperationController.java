package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Controller;
import tgpr.tricount.model.Operation;
import tgpr.tricount.model.Repartition;
import tgpr.tricount.model.User;
import tgpr.tricount.view.ListTricountsView;
import tgpr.tricount.view.ViewOperationView;
import tgpr.tricount.view.ViewTricountView;

import java.util.List;

public class ViewOperationController extends Controller {
    private final Operation operation;
    private ViewTricountView viewTricountView;
    private final User user;
    private final ViewOperationView view ;
    private final ListTricountsView listTricountsView;

    public ViewOperationController (User user, Operation operation, ListTricountsView listTricountsView, ViewTricountView viewTricountView){
        this.user= user;
        this.operation = operation;
        this.viewTricountView = viewTricountView;
        this.listTricountsView = listTricountsView;

        view = new ViewOperationView(this, user, operation);
    }

    public int nbParticipants(Operation operation){
        List<Repartition> currentRepartitions = operation.getRepartitions();

        int nbParticipants =  0;

        /*for(Operation : operation){
            ++nbParticipants;

        }*/

        return nbParticipants;
    }

    public Double rightAmount(Operation operation){
        double rightAmount= 0.0;
        rightAmount += operation.getAmount()/ 2 ; // 2 est à titre d'exemple, ce sera nbParticipants(operation);
        return rightAmount;
    }

    public List<Repartition> getRepartionx(){
        return  Repartition.getAll();}

    public List<User> getUsers() {
        return User.getAll();
    }

    public void edit() {
        Controller.navigateTo(new EditOperationController(operation, viewTricountView, listTricountsView));
        viewTricountView.reloadData();
    }

    public Window getView() {
        return view;
    }

    //BUTTONS
    public void upButton(){
        //a completer
    }

    public void downButton(){
        //a completer
    }

    public void editOperation(){
        Controller.navigateTo(new EditOperationController(operation, viewTricountView, listTricountsView));
        viewTricountView.reloadData();
    }
}
