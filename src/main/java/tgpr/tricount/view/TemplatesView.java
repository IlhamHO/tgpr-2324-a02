package tgpr.tricount.view;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.gui2.Button;
import com.googlecode.lanterna.gui2.GridLayout;
import com.googlecode.lanterna.gui2.Label;
import com.googlecode.lanterna.gui2.Panel;
import com.googlecode.lanterna.gui2.dialogs.DialogWindow;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import tgpr.framework.ColumnSpec;
import tgpr.framework.Layouts;
import tgpr.framework.ObjectTable;
import tgpr.framework.ViewManager;
import tgpr.tricount.controller.TemplatesController;
import tgpr.tricount.model.Template;
import tgpr.tricount.model.TemplateItem;
import tgpr.tricount.model.Tricount;
import tgpr.tricount.model.User;

import java.util.*;

public class TemplatesView extends DialogWindow {
    private final Tricount tricount;
    private final TemplatesController controller;
    private final Panel root;
    private Label lblNoTemplates;
    private Label lblNoTemplatesMessage;
    private final Panel panelTemplates;
    private final Panel panelButtons;
    private ObjectTable<Template> templatesTable;
    private Label lblRepartition;
    private CheckBoxList<TemplateItem> lstRepartitions;
    private final Button btnAddTemplate;
    private final Button btnEditTitle;
    private final Button btnDelete;
    private final Button btnSave;
    private final Button btnClose;
    private boolean isModified = false;

    public TemplatesView(TemplatesController controller, Tricount tricount) {
        super("Tricount Repartition Templates");
        this.controller = controller;
        this.tricount = tricount;

        setHints(List.of(Hint.CENTERED, Hint.FIXED_SIZE));
        setCloseWindowWithEscape(true);

        TerminalSize size = new TerminalSize(55, 12);
        setFixedSize(size);

        // MAIN PANEL
        root = Panel.verticalPanel();
        setComponent(root);

        // SECONDARY PANEL
        panelTemplates = new Panel().setLayoutManager(new GridLayout(2).setTopMarginSize(1)).addTo(root);
        panelTemplates.setSize(new TerminalSize(55, 15));

        // TEMPLATES TABLE
        List<Template> templates = controller.templatesListByTricount();

        if (templates.isEmpty()) {
            size = new TerminalSize(55,10);
            setFixedSize(size);
            lblNoTemplates = new Label("Templates                                 ").addStyle(SGR.BOLD).addStyle(SGR.UNDERLINE).setForegroundColor(TextColor.ANSI.BLACK_BRIGHT).addTo(panelTemplates);
            new EmptySpace().addTo(panelTemplates);
            lblNoTemplatesMessage = new Label("No Templates yet!").setLayoutData(LinearLayout.createLayoutData(LinearLayout.Alignment.Fill)).addStyle(SGR.BOLD).setForegroundColor(new TextColor.RGB(210,4,45)).addTo(panelTemplates);
            reloadData();

        } else {
            templatesTable = new ObjectTable<>(new ColumnSpec<>("Templates", Template::getTitle).setWidth(40)).addTo(panelTemplates);

            templatesTable.setPreferredSize(new TerminalSize(ViewManager.getTerminalColumns(), 8)).addTo(panelTemplates);
            templatesTable.takeFocus();

            templatesTable.addSelectionChangeListener((oldRow, newRow, byUser) -> {
                var selectedTemplate = templatesTable.getSelected();
                drawArrow(selectedTemplate);
                displayRepartition(selectedTemplate);
                templatesTable.refresh();
            });
            



            // LABEL REPARTITION
            lblRepartition = new Label("Repartition:").addStyle(SGR.UNDERLINE);
            lblRepartition.setForegroundColor(TextColor.ANSI.BLACK_BRIGHT);
            root.addComponent(lblRepartition);
        }

        // REPARTITION CHECKBOX
        lstRepartitions = new CheckBoxList<>();
        lstRepartitions.setPreferredSize(new TerminalSize(ViewManager.getTerminalColumns(), 3)).addTo(panelTemplates);


        addKeyboardListener(lstRepartitions, this::handleWeightKeyStroke);

        root.addComponent(lstRepartitions);

        new EmptySpace().addTo(root);

        // BUTTONS PANEL
        panelButtons = new Panel().setLayoutManager(new LinearLayout(Direction.HORIZONTAL)).setLayoutData(Layouts.LINEAR_CENTER).addTo(root);

        btnAddTemplate = new Button("New", ()->{
            controller.addTemplate(tricount);
            reloadData();

        }).addTo(panelButtons);

        btnEditTitle = new Button("Edit Title", () -> {
            if (!templates.isEmpty() && templatesTable.getSelected() != null)  {
                Template template = templatesTable.getSelected();
                controller.editTemplate(template);
                reloadData();
                templatesTable.setSelected(template);
            }
        }).addTo(panelButtons);

        btnDelete = new Button("Delete",this::delete).addTo(panelButtons);

        btnSave = new Button("Save", () -> {
            if(!templates.isEmpty() && templatesTable.getSelected() != null) {
                int selectedTemplateRow = templatesTable.getSelectedRow();
                controller.updateTemplateItems(controller.templatesListByTricount(),templatesTable.getSelected());
                lblRepartition.setText("Repartition");
                lblRepartition.addTo(root);
                templatesTable.setSelectedRow(selectedTemplateRow);
            }
        }).setEnabled(false).addTo(panelButtons);

        btnClose = new Button("Close", this::close).addTo(panelButtons);


        // LOAD INITIAL DATA
        reloadData();

    }

    public void add(Tricount tricount) {
        controller.addTemplate(tricount);
        reloadData();
        templatesTable.invalidate();
        lstRepartitions.invalidate();
    }

    public void delete(){
        var templates = controller.templatesListByTricount();
        if( !templates.isEmpty()){
            controller.deleteTemplate(templatesTable.getSelected());
            reloadData();
            templatesTable.invalidate();
            lstRepartitions.invalidate();
        }
    }

    public void displayRepartition(Template template) {
        if(template != null) {
            List<TemplateItem> items = controller.templateItemsListByTemplate(template);
            List<User> participants = controller.getParticipants(tricount);
            int count = 0;
            //Make sure the "items" list is the same size as the "participants" list
            while (items.size() < participants.size()) {
                items.add(null);
                ++count;
            }
            if (count == participants.size()) {
                for (int i = 0; i < participants.size(); i++) {
                    User participant = participants.get(i);
                    items.set(i, new TemplateItem(participant.getId(), template.getId(), 1));
                    items.get(i).save();

                }
            }

            lstRepartitions.clearItems();

            for (var s : items) {
                if (s != null) {
                    lstRepartitions.setChecked(s, true);
                    lstRepartitions.addItem(s, s.getWeight() > 0);
                }
            }
        }
    }

    private void drawArrow(Template selectedTemplate) {
        clearArrow();

        Template currentSelectedTemplate = templatesTable.getSelected();
        if (currentSelectedTemplate != null) {
            templatesTable.getSelected().setTitle("> " + selectedTemplate.getTitle());
            templatesTable.refresh();

        }
    }

    private void clearArrow() {
        for (int i = 0; i < templatesTable.getTableModel().getRowCount(); i++) {
            Template template = templatesTable.getItem(i);
            String title = template.getTitle();
            if (title.startsWith("> ")) {
                //REMOVE THE ARROW IN FRONT OF THE PREVIOUS SELECTED ITEM
                title = title.substring(2);
            }
            template.setTitle(title);
        }
        templatesTable.invalidate();
    }

    private Boolean handleWeightKeyStroke(KeyStroke keyStroke) {
        KeyType type = keyStroke.getKeyType();
        TemplateItem selectedTemplateItem = lstRepartitions.getSelectedItem();
        int weight = selectedTemplateItem.getWeight();

        Template selectedTemplate = templatesTable.getSelected();

        for (int i = 0; i < selectedTemplate.getTemplateItems().size(); ++i) {
            if(selectedTemplateItem.equals(selectedTemplate.getTemplateItems().get(i)))
                weight = selectedTemplate.getTemplateItems().get(i).getWeight();
        }

        if (type == KeyType.ArrowRight) {
            int pos = selectedTemplate.getTemplateItems().indexOf(selectedTemplateItem);
            int x = selectedTemplateItem.incrementWeight();
            selectedTemplate.getTemplateItems().get(pos).setWeight(x);

            if (weight == 0){
                lstRepartitions.setChecked(selectedTemplateItem, true);
                isModified = true;
            }

            //VERIFY IF THE WEIGHT IS MODIFIED
            if (weight != selectedTemplateItem.getWeight()) {
                isModified = true;
            }
        } else if (type == KeyType.ArrowLeft) {
            if (weight > 0) {
                int pos = selectedTemplate.getTemplateItems().indexOf(selectedTemplateItem);
                int x = selectedTemplateItem.decrementWeight();
                selectedTemplate.getTemplateItems().get(pos).setWeight(x);

                if (selectedTemplateItem.getWeight() == 0){
                    lstRepartitions.setChecked(selectedTemplateItem, false);
                    isModified = true;
                }

                //CHECK IF THE WEIGHT HAS BEEN CHANGED
                if (selectedTemplateItem.getWeight() != weight) {
                    isModified = true;
                }
            }
        }

        //UPDATE THE LABEL
        if (isModified) {
            btnSave.setEnabled(true);
            lblRepartition.setText("Repartition(modified):");
        }else{
            btnSave.setEnabled(false);
            lblRepartition.setText("Repartition:");
        }

        //INVALIDATE THE LIST
        lstRepartitions.invalidate();

        return true;
    }
    public void reloadData() {
        // CLEAR TABLE
        var templates = tricount.getTemplates();
        if(templatesTable != null) {
            templatesTable.clear();
            lstRepartitions.clearItems();
            // LOAD TABLE;
            for (Template template : templates) {
                templatesTable.add(template);
            }
            //ADD ARROW FOR THE FIRST ELEMENT IN THE TABLE AS DEFAULT SELECTED ITEM
            if (!templates.isEmpty()) {
                var selectedTemplate = templatesTable.getSelected();
                drawArrow(selectedTemplate);
                displayRepartition(selectedTemplate);
            }
        }else{
            root.addComponent(lblNoTemplates);
            root.addComponent(lblNoTemplatesMessage);
        }
    }

}

