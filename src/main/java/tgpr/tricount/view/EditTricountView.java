package tgpr.tricount.view;

import com.googlecode.lanterna.gui2.dialogs.DialogWindow;
import tgpr.tricount.controller.EditTricountController;

public class EditTricountView extends DialogWindow {

    private final EditTricountController controller;

    public EditTricountView(EditTricountController controller){
        super("Edit Tricount");
        this.controller = controller;
    }
}
