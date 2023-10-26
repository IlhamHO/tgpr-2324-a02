package tgpr.tricount.view;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.gui2.dialogs.DialogWindow;
import tgpr.framework.Layouts;
import tgpr.tricount.controller.ViewBalanceController;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static java.time.zone.ZoneRulesProvider.refresh;

public class ViewBalanceView extends DialogWindow {
    private final Button btnClose;
    private final ViewBalanceController controller;
    public ViewBalanceView(ViewBalanceController controller) {
        super(" Balance");
        this.controller = controller;

        setFixedSize(new TerminalSize(60, 10));
        setHints(List.of(Hint.CENTERED,Hint.FIXED_SIZE));
        setCloseWindowWithEscape(true);

//        Map<String, Double> tableauAssociatif = this.controller.participantsBalance();
//
//        for (Map.Entry<String, Double> entry : tableauAssociatif.entrySet()) {
//            String cle = entry.getKey();
//            Double valeur = entry.getValue();
//            System.out.println("Clé : " + cle + ", Valeur : " + valeur);
//        }
//        Panel root = new Panel();
//        new EmptySpace().addTo(root);
//        Map<String, Double> tableauAssociatif = this.controller.participantsBalance();
//        for (Map.Entry<String, Double> entry : tableauAssociatif.entrySet()) {
//            String cle = entry.getKey();
//            Double valeur = entry.getValue();
//            Label label = new Label("Clé : " + cle + ", Valeur : " + valeur);
//            label.addTo(root);
//        }

        new EmptySpace().addTo(root);

        Panel buttons = new Panel().setLayoutManager(new LinearLayout(Direction.HORIZONTAL)).addTo(root);
        btnClose = new Button("Close", this::close).addTo(buttons);
        root.addComponent(buttons, LinearLayout.createLayoutData(LinearLayout.Alignment.Center));

    }
}
