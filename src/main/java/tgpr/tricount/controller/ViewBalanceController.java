package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Controller;
import tgpr.tricount.model.*;
import tgpr.tricount.view.ViewBalanceView;
import java.util.*;

public class ViewBalanceController extends Controller {

    private final Tricount tricount;

    private final ViewBalanceView view;

    public ViewBalanceController(Tricount tricount) {
        this.tricount = tricount;
        this.view = new ViewBalanceView(this);
    }

// creation d'une classe view balance sur model

    public List<Balance> balances() {

        Balance balance;
        List<Balance> balances = new ArrayList<>();
        List<User> participants = this.tricount.getParticipants();

        for (User participant : participants) {
            balance = participantBalance(participant);
            balances.add(balance);
        }

        balances.sort(Comparator.comparing(b -> b.getParticipant().getFullName()));

        return balances;
    }


    public Balance participantBalance(User user) {

        double myPayment = 0.0;
        Balance balance = new Balance(user);
        List<Operation> operationList = this.tricount.getOperations();
        String initiator, participan;

        for (Operation operation : operationList) {
            initiator = operation.getInitiator().getFullName();
            participan = user.getFullName();
            if (Objects.equals(initiator, participan)) {
                myPayment += operation.getAmount();
            }
        }

        balance.setExpense(this.participantExpenses(user));
        balance.setPayment(myPayment);

        return balance;
    }

    public Double participantExpenses(User user) {

        Repartition repartition;
        int sumRepatitionWeight;
        double myExpenses = 0.0;
        List<Operation> operationList = this.tricount.getOperations();
        List<User> participants = this.tricount.getParticipants();

        for (Operation operation : operationList) {
            sumRepatitionWeight = 0;
            for (User participant : participants) {
                repartition = Repartition.getByKey(operation.getId(), participant.getId());
                if (repartition == null)
                    continue;
                sumRepatitionWeight += repartition.getWeight();
            }
            repartition = Repartition.getByKey(operation.getId(), user.getId());
            if (repartition == null)
                continue;
            myExpenses += operation.getAmount() * ((double) repartition.getWeight() / sumRepatitionWeight);
        }

        return myExpenses;
    }

    @Override
    public Window getView() {
        return this.view;
    }
}

 