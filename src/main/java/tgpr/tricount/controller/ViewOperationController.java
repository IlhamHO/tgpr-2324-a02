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
import java.util.ArrayList;

public class ViewOperationController extends Controller {
    private final Operation operation;
    private ViewTricountView viewTricountView;
    private final User user;
    private final ViewOperationView view ;
    private final ListTricountsView listTricountsView;

<<<<<<< HEAD
    public ViewOperationController (User user, Operation operation, ListTricountsView listTricountsView, ViewTricountView viewTricountView){
=======
    public ViewOperationController (User user, Operation operation, ListTricountsView listTricountsView){

>>>>>>> 0feb1fe6222b946f07f22f512abbee255dbfc933
        this.user= user;
        this.operation = operation;
        this.viewTricountView = viewTricountView;
        this.listTricountsView = listTricountsView;

        view = new ViewOperationView(this, user, operation);
    }
<<<<<<< HEAD

=======
    
>>>>>>> 0feb1fe6222b946f07f22f512abbee255dbfc933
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

<<<<<<< HEAD
    public List<Repartition> getRepartionx(){
        return  Repartition.getAll();}
=======


    public List<Repartition> getRepartitionx() {

        List<Repartition> allRepartitions = Repartition.getAll();
        List<Repartition> filteredRepartitions = new ArrayList<>();

        for (Repartition repartition : allRepartitions) {
            if (repartition.getOperationId() == operation.getId()) {
                filteredRepartitions.add(repartition);
            }
        }

        return filteredRepartitions;

    }

>>>>>>> 0feb1fe6222b946f07f22f512abbee255dbfc933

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
        /*if (currentOperationIndex > 0) {
            currentOperationIndex--;
            displayCurrentOperationDetails();
        }
        //a completer

         */
    }

    public void editOperation(){
        Controller.navigateTo(new EditOperationController(operation, viewTricountView, listTricountsView));
        viewTricountView.reloadData();
    }


    /*

    public void updateButtonsVisibility() {
        // Masquer le bouton "Up" si on est à la première dépense
        // Masquer le bouton "Down" si on est à la dernière dépense

        if (currentOperationIndex == 0) {
            btnUp.setEnabled(false);
        } else {
            btnUp.setEnabled(true);
        }

        if (currentOperationIndex == operations.size() - 1) {
            btnDown.setEnabled(false);
        } else {
            btnDown.setEnabled(true);
        }
    }

     */
}
