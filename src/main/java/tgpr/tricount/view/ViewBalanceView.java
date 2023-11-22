package tgpr.tricount.view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.gui2.dialogs.DialogWindow;
import org.apache.commons.lang3.StringUtils;
import tgpr.framework.Layouts;
import tgpr.tricount.controller.ViewBalanceController;
import tgpr.tricount.model.Balance;
import tgpr.tricount.model.User;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.List;
import java.util.Objects;

import static java.time.zone.ZoneRulesProvider.refresh;
import static tgpr.tricount.model.Security.getLoggedUser;

public class ViewBalanceView extends DialogWindow {
    private final ViewBalanceController controller;

    public ViewBalanceView(ViewBalanceController controller) {
        super("Balance");
        this.controller = controller;

        TextColor.ANSI colorParticipantName;
        String participantFullName, balanceText;
        Label leftLabel, rightLabel, paddingLeftLabel, paddingRightLabel, participantLabel, balanceLabel, separatorLabel;
        Double balancePourcentage;
        int maxLength =30;

        User loggedUser = getLoggedUser() ;
        setHints(List.of(Hint.CENTERED,Hint.FIXED_SIZE));
        setCloseWindowWithEscape(true);

        Panel root = new Panel();
        setComponent(root);

        DecimalFormat df = new DecimalFormat("#0.00 €"); // pour ajouter le symbole €
        df.setRoundingMode(RoundingMode.HALF_DOWN); // pour arrondir au plus bas

        // afficher les balances des participants
        List<Balance> balances = this.controller.balances();
        // adapter la hauteur de la dialogbox au nombre des participants
        setFixedSize(new TerminalSize(4+(maxLength*2), 3 + balances.size()));
        double maxBalance = 0.0;
        for(Balance balance : balances){
            if(maxBalance<balance.value()){
                maxBalance=balance.value();
            }
        }
        for (Balance balance : balances) {
            participantFullName = balance.getParticipant().getFullName();
            balancePourcentage = balance.value()/maxBalance;
            balanceText = df.format(balance.value());

            if (Objects.equals(loggedUser.getFullName(), participantFullName)) {
                participantFullName += "(me)";
                colorParticipantName = TextColor.ANSI.BLUE;
            } else {
                colorParticipantName= TextColor.ANSI.BLACK;
            }
            int textLengthBalance = (int) Math.abs(maxLength*balancePourcentage);

            participantLabel = new Label(participantFullName);
            participantLabel.setForegroundColor(colorParticipantName);

            balanceLabel = new Label(balanceText);
            if(balancePourcentage>=0) {
                if (textLengthBalance>0) {
                    balanceLabel.setText(String.format("%-" + textLengthBalance + "s", balanceText));
                }
                balanceLabel.setBackgroundColor(TextColor.ANSI.GREEN_BRIGHT);
                leftLabel = participantLabel;
                rightLabel = balanceLabel;
            } else {
                balanceLabel.setText(String.format("%"+textLengthBalance+"s", balanceText ));
                balanceLabel.setBackgroundColor(TextColor.ANSI.RED_BRIGHT);
                leftLabel = balanceLabel;
                rightLabel= participantLabel;
            }
            paddingLeftLabel = new Label(StringUtils.repeat(" ", maxLength - leftLabel.getText().length()));
            separatorLabel = new Label("|");
            Panel row = new Panel().setLayoutManager(new LinearLayout(Direction.HORIZONTAL));
            root.addComponent(row);
            paddingLeftLabel.addTo(row);
            leftLabel.addTo(row);
            separatorLabel.addTo(row);
            rightLabel.addTo(row);
        }

        new EmptySpace().addTo(root);

        Panel buttons = new Panel().setLayoutManager(new LinearLayout(Direction.HORIZONTAL)).setLayoutData(Layouts.LINEAR_CENTER).addTo(root);
        Button btnClose = new Button("Close", this::close);
        btnClose.addTo(buttons);
        refresh();
        btnClose.takeFocus();
    }

}
