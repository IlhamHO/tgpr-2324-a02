package tgpr.tricount.view;
import static tgpr.tricount.model.Security.getLoggedUser;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.gui2.Button;
import com.googlecode.lanterna.gui2.GridLayout;
import com.googlecode.lanterna.gui2.Label;
import com.googlecode.lanterna.gui2.Panel;
import com.googlecode.lanterna.gui2.dialogs.DialogWindow;
import org.w3c.dom.Text;
import tgpr.framework.Layouts;
import tgpr.tricount.controller.ViewBalanceController;
import tgpr.tricount.model.User;

import java.awt.*;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static java.time.zone.ZoneRulesProvider.refresh;

public class ViewBalanceView extends DialogWindow {
    private final Button btnClose;
    private final ViewBalanceController controller;
    public ViewBalanceView(ViewBalanceController controller) {
        super("Balance");
        this.controller = controller;
        User loggedUser = getLoggedUser() ;
        setHints(List.of(Hint.CENTERED,Hint.FIXED_SIZE));
        setCloseWindowWithEscape(true);
        setFixedSize(new TerminalSize(60, 8));
        Panel root = new Panel();
        setComponent(root);
        Panel fields = new Panel().setLayoutManager(new GridLayout(2).setTopMarginSize(1)).addTo(root);

        DecimalFormat df = new DecimalFormat("#.00 €");
        df.setRoundingMode(RoundingMode.HALF_DOWN);

        Map<String, Double> tableauAssociatif = this.controller.participantsBalance();
        for (Map.Entry<String, Double> entry : tableauAssociatif.entrySet()) {
            String fullName = entry.getKey();
            if (Objects.equals(loggedUser.getFullName(), fullName))
                fullName += " (me)";
            Double valeur = entry.getValue();
            Label label = new Label("Clé : " + fullName + ", Valeur : " + df.format(valeur));
            label.addTo(root);
        }

        new EmptySpace().addTo(root);

        Panel buttons = new Panel().setLayoutManager(new LinearLayout(Direction.HORIZONTAL)).setLayoutData(Layouts.LINEAR_CENTER).addTo(root);
        btnClose = new Button("Close", this::close).addTo(buttons);
        refresh();
    }
}

