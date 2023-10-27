
package tgpr.tricount.controller;
import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Controller;
import tgpr.tricount.model.Operation;
import tgpr.tricount.model.Repartition;
import tgpr.tricount.model.Tricount;
import tgpr.tricount.model.User;
import tgpr.tricount.view.ViewBalanceView;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;



public class ViewBalanceController extends Controller {

    private final Tricount tricount;

    private final User user;

    private final ViewBalanceView view ;

    public ViewBalanceController(Tricount tricount, User user) {
        this.tricount = tricount;
        this.user = user;
        this.view = new ViewBalanceView(this);
    }




    public Map<String, Double> participantsBalance(){
        double balance;
        Map<String, Double> tableauAssociatif = new HashMap<>();
        List<User> participants = this.tricount.getParticipants();
        for (User participant : participants) {
            balance = participantBalance(participant);
            tableauAssociatif.put(participant.getFullName(), balance);
        }
        return tableauAssociatif;
    }

    public Double participantBalance(User user){
        double myPayment = 0.0;
        // System.out.println("------- participantBalance -----------");
        List<Operation> operationList = this.tricount.getOperations();
        String initiator, participan;
        for (Operation operation : operationList) {
            System.out.println("User : " + user.getFullName() + ", Initiator : " + operation.getInitiator().getFullName());
            initiator= operation.getInitiator().getFullName();
            participan = user.getFullName();
            if (Objects.equals(initiator, participan)) {
                myPayment += operation.getAmount() ;
            }
            System.out.println("User : " + user.getFullName() + ", Valeur : " + myPayment);
        }
        return this.participantExpenses(user)-myPayment;
    }

    public Double participantExpenses(User user){
        Repartition repartition;
        int sumRepatitionWeight;
        double myExpenses = 0.0;
        //System.out.println("------- participantExpenses -----------");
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
            if (repartition == null)
                continue;
            myExpenses += operation.getAmount() * ((double) repartition.getWeight() / sumRepatitionWeight);
            /*
            System.out.println(
                    "operation : " + operation.getTitle() +
                    ", User : " + user.getFullName() +
                    ", Initi : " + operation.getInitiator().getFullName() +
                    ", operation : " + operation.getAmount() +
                    ", getWeight : " + repartition.getWeight() +
                    ", sumRepatitionWeight : " + sumRepatitionWeight +
                    ", myExpenses : " + myExpenses
            );*/
        }
        System.out.println("User : " + user.getFullName() + ", myExpenses : " + myExpenses);
        return myExpenses;
    }

    @Override
    public Window getView() {
        return this.view;
    }

}


