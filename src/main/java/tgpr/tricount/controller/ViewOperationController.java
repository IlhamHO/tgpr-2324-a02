package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Controller;
import tgpr.tricount.model.Operation;
import tgpr.tricount.model.Repartition;
import tgpr.tricount.model.Tricount;
import tgpr.tricount.model.User;
import tgpr.tricount.view.ListTricountsView;
import tgpr.tricount.view.ViewOperationView;
import tgpr.tricount.view.ViewTricountView;


import java.text.DecimalFormat;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

import static tgpr.tricount.model.Operation.getOperationsForTricount;

public class ViewOperationController extends Controller {
    private Operation operation;
    private Repartition repartition;
    private ViewTricountView viewTricountView;
    private final User user;
    private final Tricount tricount;
    private final ViewOperationView view ;
    private final ListTricountsView listTricountsView;


    public ViewOperationController (User user, Operation operation, ListTricountsView listTricountsView, ViewTricountView viewTricountView, Tricount tricount){
    //public ViewOperationController (User user, Operation operation, ListTricountsView listTricountsView){

        this.user= user;
        this.operation = operation;
        this.viewTricountView = viewTricountView;
        this.listTricountsView = listTricountsView;
        this.tricount = tricount;
        view = new ViewOperationView(this, user, operation);
    }


    public Double rightAmount(Operation operation, User user){//
        Repartition repartition;
        int sumRepatitionWeight;
        List<User> participants = operation.getTricount().getParticipants();
        double myExpenses = 0.0;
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

        return myExpenses;
    }

    public List<Repartition> getRepartionx(){
        return  Repartition.getAll();}


    public List<Repartition> getRepartitionx() {

        List<Repartition> allRepartitions = Repartition.getAll();
        List<Repartition> filteredRepartitions = new ArrayList<>();

        for (Repartition repartition : allRepartitions) {
            if (repartition.getOperationId() == operation.getId()) {
                filteredRepartitions.add(repartition);
            }
        }

        //Tri par ordre alphabétique
        Collections.sort(filteredRepartitions, Comparator.comparing(r -> r.getUser().toString()));

        return filteredRepartitions;

    }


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
        List<Operation> operations = getOperationsForTricount(tricount.getId());

        int currentIndex = operations.indexOf(operation);
        updateButtonVisibility(currentIndex, operations);

        if (currentIndex > 0) {
            Operation previousOperation = operations.get(currentIndex - 1);
            operation = previousOperation;
            refreshData();
        }
    }

    public void downButton(){
        List<Operation> operations = getOperationsForTricount(tricount.getId());

        int currentIndex = operations.indexOf(operation);
        updateButtonVisibility(currentIndex, operations);

        if (currentIndex < operations.size()-1) {
            Operation nextOperation = operations.get(currentIndex + 1);
            operation = nextOperation;

            refreshData();
        }

    }

    private void updateButtonVisibility(int currentIndex, List<Operation> operations) {

        //up
        if (isFirstOperation(currentIndex, operations)) {
            // Si on est sur la première dépense, cacher le bouton "Up"
            view.btnUp.setEnabled(false);
        } else {
            // Sinon, afficher le bouton "Up"
            view.btnUp.setEnabled(true);
        }

        //down
        if (isLastOperation(currentIndex, operations)) {
            // Si on est sur la dernière dépense, cacher le bouton "Down"
            view.btnDown.setEnabled(false);
        } else {
            // Sinon, afficher le bouton "Down"
            view.btnDown.setEnabled(true);
        }

    }

    private boolean isFirstOperation(int index, List<Operation> operations) {
        // Comparer la date de l'opération actuelle avec la date de la première opération dans la liste
        return operations.get(index).getCreatedAt().equals(operations.get(0).getCreatedAt());
    }

    private boolean isLastOperation(int index, List<Operation> operations) {
        // Comparer la date de l'opération actuelle avec la date de la dernière opération dans la liste
        return operations.get(index).getCreatedAt().equals(operations.get(operations.size() - 1).getCreatedAt());
    }


    public void refreshData(){

        DecimalFormat df = new DecimalFormat("#0.00 €") ;
        view.labelTitle.setText(operation.getTitle());
        view.labelAmount.setText(df.format(operation.getAmount()));



        view.labelDate.setText(operation.getOperationDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")).toString());
        view.labelPaidBy.setText(operation.getInitiator().getFullName());

        List<Repartition> repartitions = getRepartitionx();
        var tabForWhom = view.getTabForWhom();
        tabForWhom.clear();
        tabForWhom.add(repartitions);

    }

    public void editOperation(){
        Controller.navigateTo(new EditOperationController(operation, viewTricountView, listTricountsView));
        viewTricountView.reloadData();
    }

}
