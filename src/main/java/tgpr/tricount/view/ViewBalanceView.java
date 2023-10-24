package tgpr.tricount.view;

import com.googlecode.lanterna.gui2.dialogs.DialogWindow;
import tgpr.tricount.controller.ViewBalanceController;

import java.util.HashMap;
import java.util.Map;

public class ViewBalanceView extends DialogWindow {
    private final ViewBalanceController controller;
    public ViewBalanceView(ViewBalanceController controller) {
        super("View Balances");
        this.controller = controller;
        Map<String, Double> tableauAssociatif = this.controller.participantsBalance();

        for (Map.Entry<String, Double> entry : tableauAssociatif.entrySet()) {
            String cle = entry.getKey();
            Double valeur = entry.getValue();
            System.out.println("Clé : " + cle + ", Valeur : " + valeur);
        }


        //setHints(List.of(Hint.CENTERED,Hint.FIXED_SIZE));
        //setCloseWindowWithEscape(true);
    }
}
