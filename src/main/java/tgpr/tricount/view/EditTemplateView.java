package tgpr.tricount.view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.gui2.dialogs.DialogWindow;
import tgpr.framework.Error;
import tgpr.framework.Layouts;
import tgpr.tricount.controller.EditTemplateController;
import tgpr.tricount.model.Security;
import tgpr.tricount.model.Template;
import tgpr.tricount.model.Tricount;
import java.util.List;
public class EditTemplateView extends DialogWindow {
    private final EditTemplateController controller;
    private final Template template;
    private final Tricount tricount;
    private final Label lblTitle;
    private final TextBox txtTitle;
    private final Label errText;
    private final Button btnCreate;
    private final Button btnCancel;
    public EditTemplateView(EditTemplateController controller,Template template, Tricount tricount){
        super(template == null ? "Create a new Template" : "Change template title");
        this.template = template;
        this.controller = controller;
        this.tricount = tricount;

        setHints(List.of(Hint.CENTERED,Hint.FIXED_SIZE));
        setCloseWindowWithEscape(true);
        setFixedSize(new TerminalSize(40,6));

        Panel root = new Panel();
        setComponent(root);

        Panel panel = new Panel().setLayoutManager(new GridLayout(2).setTopMarginSize(1)).addTo(root);
        lblTitle = new Label("Title").addTo(panel);


        txtTitle = new TextBox(new TerminalSize(30, 1)).addTo(panel)
                .setTextChangeListener((txt, byUser) -> validate());


        new EmptySpace().addTo(panel);

        errText = new Label("").addTo(panel)
                .setForegroundColor(TextColor.ANSI.RED);

        new EmptySpace().addTo(root);

        Panel buttons = new Panel().setLayoutManager(new LinearLayout(Direction.HORIZONTAL)).setLayoutData(Layouts.LINEAR_CENTER).addTo(root);
        btnCreate = new Button("Create",this::add).addTo(buttons);
        btnCreate.setEnabled(false);
        btnCancel = new Button("Cancel",this::close).addTo(buttons);

        refresh();
    }

    public void refresh(){
        if(template != null) {
            String title = template.getTitle().substring(2);
            txtTitle.setText(title);
        }
    }

    private void add(){
        if(template == null)
            controller.save(txtTitle.getText(),tricount.getId());
        else
            controller.save(txtTitle.getText());
        refresh();
    }
    private void validate(){
        var error = controller.validate(txtTitle.getText());
        errText.setText(error.getMessage());
        btnCreate.setEnabled(error == Error.NOERROR);
    }
}
