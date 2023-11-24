package tgpr.tricount.view;


import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.gui2.dialogs.DialogWindow;
import tgpr.framework.Layouts;
import tgpr.tricount.controller.TemplateItemsController;
import tgpr.tricount.model.Template;

import java.util.List;

public class TemplateItemsView extends DialogWindow {
    private final TemplateItemsController controller;
    private final Template template;
    private final Button btnOk;
    private final Label lblConfirmation;

    public TemplateItemsView(TemplateItemsController controller,Template template){
        super("Confirmation");
        this.template = template;
        this.controller = controller;

        setHints(List.of(Hint.CENTERED,Hint.FIXED_SIZE));
        setCloseWindowWithEscape(true);
        setFixedSize(new TerminalSize(45,3));
        Panel root = new Panel().setLayoutManager(new LinearLayout(Direction.VERTICAL));
        setComponent(root);

        lblConfirmation = new Label("The template repartition has been updated!").addTo(root);

        new EmptySpace().addTo(root);

        btnOk = new Button("Ok", this::save).setLayoutData(Layouts.LINEAR_END).addTo(root);
    }

    public void save(){
        controller.getTemplateItemList(template);
        close();
    }
}

