package tgpr.tricount.view;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.gui2.Button;
import com.googlecode.lanterna.gui2.Label;
import com.googlecode.lanterna.gui2.Panel;
import com.googlecode.lanterna.gui2.dialogs.DialogWindow;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import tgpr.framework.ErrorList;
import tgpr.tricount.controller.AddOperationController;
import tgpr.tricount.model.Repartition;
import tgpr.tricount.model.Template;
import tgpr.tricount.model.TemplateItem;
import tgpr.tricount.model.User;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static java.lang.Double.parseDouble;
import static java.lang.Integer.parseInt;

public class AddOperationView extends DialogWindow {
    //ATRIBUTES
    private AddOperationController controller;
    enum errorsFields{title,amount,date,weight};

    //GRAPHICAL ELEMENTS
        //Main window
        private final Panel root = Panel.verticalPanel(0);

        //Grid panel
        private final Panel grid = Panel.gridPanel(2)
                .sizeTo(70,17);

        //Title
        private final Label title = new Label("Title:");
        private final TextBox txtTitle = new TextBox().sizeTo(30);
        private final Label titleError = new Label("")
                .setForegroundColor(TextColor.ANSI.RED).setVisible(false);

        //Amount
        private final Label amount = new Label("Amount:");
        private final TextBox txtAmount = new TextBox().sizeTo(9);
        private final Label amountError = new Label("")
                .setForegroundColor(TextColor.ANSI.RED).setVisible(false);

        //Date
        private final Label date = new Label("Date:");
        private final TextBox txtDate = new TextBox().sizeTo(11);
        private final Label dateError = new Label("")
                .setForegroundColor(TextColor.ANSI.RED).setVisible(false);
        private final Label invalidDateError = new Label("date may not be in the future")
                .setForegroundColor(TextColor.ANSI.RED).setVisible(false);
        private LocalDate operationDate = LocalDate.now();

        //Paid by
        private final Label paidLabel = new Label("Paid by:");
        private final ComboBox<User> paidByUsers;

        //Repartition template
        private final Label repartitionLabel = new Label("");
        private final Panel subRepartitionPanel = Panel.horizontalPanel();
            private final ComboBox<Template> templatesComboBox;
            private final Button apply = new Button("Apply");

        //Weight
        private final Label weight = new Label("");
        private final Label weightError = new Label("you must select at least one")
                .setForegroundColor(TextColor.ANSI.RED).setVisible(false);
        private CheckBoxList<Repartition> repartitions;

        //Buttons
        private final Panel buttons = Panel.horizontalPanel().end();
            private final Button save = new Button("Save",this::save).addTo(buttons);
            private final Button saveRepartition = new Button("Save Repartition as Template",
                    this::saveRepartitionAsTemplate).addTo(buttons);
            private final Button cancel = new Button("Cancel",() -> {this.close();}).addTo(buttons);
    public AddOperationView(AddOperationController controller) {
        //Basic Window Properties
        super("Add New Expense");
        this.controller = controller;
        setHints(List.of(Hint.CENTERED, Hint.MODAL));
        setCloseWindowWithEscape(true);
        setComponent(root);

        //Context attributes & initialization
            //Participants
            paidByUsers = this.controller.currentUsers;
            //Templates
            templatesComboBox = this.controller.getTemplatesList();
            repartitions = controller.currentRepartitions;

        //Put all elements inside root
        makeMainWindow();
    }
    private void makeMainWindow(){
        root.addEmpty();

        grid.addTo(root);

        //Title
        title.addTo(grid);
        txtTitle.addTo(grid).setTextChangeListener((a, b) -> validate());

        grid.addEmpty();
        titleError.addTo(grid);

        //Amount
        amount.addTo(grid);
        txtAmount.addTo(grid).setTextChangeListener((a,b) -> validate());

        grid.addEmpty();
        amountError.addTo(grid);

        //Date
        date.addTo(grid);
        txtDate.addTo(grid);
        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        txtDate.setText(today);
        txtDate.setTextChangeListener((a,b) -> validate());

        grid.addEmpty();
        dateError.addTo(grid);

        //Payed by
        paidLabel.addTo(grid);
        paidByUsers.addTo(grid);
        paidByUsers.setSelectedIndex(controller.whereIsCurrentUserInParticipantsListIdx(paidByUsers));
        //paidByUsers.setSelectedItem(controller.whereIsCurrentUserInParticipantsList(paidByUsers));
        grid.addEmpty().addEmpty();

        //Repartition template
        repartitionLabel.addTo(grid).setText("Use a repartition\n template (optional):");
        subRepartitionPanel.addTo(grid);
        templatesComboBox.addTo(subRepartitionPanel);

        apply.addTo(subRepartitionPanel).addListener(button -> applyBtnAction());
        grid.addEmpty().addEmpty();

        //Repartition list
        weight.addTo(grid).setText("For whom:\n(weight: ←/→ or -/+)");
        repartitions.addTo(grid);

        //Keyboard listener for arrows
        addKeyboardListener(repartitions,this::weightAjustByKeystroke);

        grid.addEmpty();
        weightError.addTo(grid);

        //Buttons line
        buttons.addTo(root);
        save.addTo(buttons).setEnabled(false);
        saveRepartition.addTo(buttons);
        cancel.addTo(buttons);

        //Focus on title field
        txtTitle.takeFocus();
    }
    private void validate(){

        var errors = new ErrorList();

        //Title
        if (txtTitle.getText().isEmpty() || txtTitle.getText().isBlank()){
            errors.add("you must define a title", errorsFields.title);
            titleError.setVisible(true).setText(errors.getFirstErrorMessage(errorsFields.title));
        } else {
            if (txtTitle.getText().length() < 3) {
                errors.add("minimum 3 chars",errorsFields.title);
                titleError.setVisible(true).setText(errors.getFirstErrorMessage(errorsFields.title));
            } else {
                titleError.setVisible(false);
                errors.clear(errorsFields.title);
            }
        }

        //Amount
        if (txtAmount.getText().isEmpty()){
            errors.add("you must define an amount",errorsFields.amount);
            amountError.setVisible(true).setText(errors.getFirstErrorMessage(errorsFields.amount));
        } else {
            try {
                // Utilisez la virgule en tant que séparateur décimal
                double amount = Double.parseDouble(txtAmount.getText().replace(',', '.'));

                if (amount <= 0) {
                    errors.add("amount must be positive", errorsFields.amount);
                    amountError.setVisible(true).setText(errors.getFirstErrorMessage(errorsFields.amount));
                } else {
                    amountError.setVisible(false);
                    errors.clear(errorsFields.amount);
                }
            } catch (NumberFormatException e) {
                errors.add("amount must be a valid number", errorsFields.amount);
                amountError.setVisible(true).setText(errors.getFirstErrorMessage(errorsFields.amount));
            }
        }

        //Date
        boolean dateErrorBool = false;

        try {
            DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            operationDate = LocalDate.parse(txtDate.getText(),format);
        } catch (DateTimeParseException e) {
            dateErrorBool=true;
            dateError.setText("invalid date");
            dateError.setVisible(true);
            errors.add("invalid date",errorsFields.date);
        }

        if (!dateErrorBool){
            if (operationDate.isAfter(LocalDate.now())){
                dateError.setText("date may not be in the future");
                dateError.setVisible(true);
                errors.add("date in future",errorsFields.date);
            } else {
                dateError.setVisible(false);
                errors.clear(errorsFields.date);
            }
        }

        //Weight
        if (repartitions.getCheckedItems().isEmpty()){
            weightError.setVisible(true);
            errors.add("no repartition selected",errorsFields.weight);
        } else {
            weightError.setVisible(false);
        }

        //Save button
        save.setEnabled(errors.isEmpty());

        //Save template button
        saveRepartition.setEnabled(!errors.hasErrors(errorsFields.weight));
    }
    private Boolean weightAjustByKeystroke(KeyStroke keyStroke) {
        Character key = keyStroke.getCharacter();
        KeyType type = keyStroke.getKeyType();

       // if (key == null){
            var selected = controller.currentRepartitions.getSelectedItem();
            var idxSelected = repartitions.getSelectedIndex();

            if ((type == KeyType.ArrowLeft || key == Character.valueOf('-')) && selected.getWeight() > 0){
                selected.setWeight(selected.getWeight()-1);
                if (selected.getWeight()==0)
                    repartitions.setChecked(selected,false);
            } else if (type == KeyType.ArrowRight || key == Character.valueOf('+')) {
                if (selected.getWeight()==0)
                    repartitions.setChecked(selected, true);
                selected.setWeight(selected.getWeight()+1);
            }
       // }

        validate();
        return true;
    }
    private void save(){
        //Operation saving
        var curOp = controller.currentOperation;

            //Add user data to operation
            curOp.setTitle(txtTitle.getText());
            double amount = Double.parseDouble(txtAmount.getText().replace(',', '.'));
            curOp.setAmount(amount);
            curOp.setOperationDate((LocalDate.parse(txtDate.getText(),DateTimeFormatter.ofPattern("dd-MM-yyyy"))));
            curOp.setCreatedAt(LocalDateTime.now());
            curOp.setInitiatorId(paidByUsers.getSelectedItem().getId());

            //Save & get index automatically !
            curOp = curOp.save();

        //Repartition saving
        var curRep = repartitions;
        for (int i = 0 ; i < curRep.getItemCount() ; ++i){
            Repartition rep = curRep.getItemAt(i);
            rep.setOperationId(curOp.getId());
            rep.save();
        }

        controller.viewTricountView.reloadData();
        controller.viewTricountView.refresh();

        close();
    }
    private void saveRepartitionAsTemplate(){
        //Faire redirection
        Template template;
        List<Repartition> repartitionsList;
        repartitions.takeFocus();
        addKeyboardListener(repartitions, this::weightAjustByKeystroke);
        repartitionsList = repartitions.getItems();
        template = controller.saveRepartitionAsTemplate(repartitionsList);
        if(template != null) {
            templatesComboBox.addItem(template);
            templatesComboBox.setSelectedIndex(templatesComboBox.getItemCount() - 1);
        }

    }
    public void fillRepartitionsCheckBoxList(List<Repartition> repartitionss){
        repartitions = new CheckBoxList<>();
        List<User> users = new ArrayList<>();
        List<User> participants = controller.currentTricount.getParticipants();
        //System.out.println(repartitionss);
        for (int i = 0; i < repartitionss.size() ; ++i){
            repartitions.addItem(repartitionss.get(i), true);
            users.add(repartitionss.get(i).getUser());
        }

        int i = repartitions.getItemCount();
        for (User participant : participants){
            if (!users.contains(participant)){
                Repartition repartition = new Repartition();
                repartition.setWeight(0);
                repartition.setUserId(participant.getId());
                repartition.setOperationId(controller.currentOperation.getId());
                repartitions.addItem(repartition, false);
                i++;
            }
        }
    }
    private void applyBtnAction(){
        Repartition repartition;
        Template template = templatesComboBox.getSelectedItem();
        List<TemplateItem> templateItems = template.getTemplateItems();
        List<Repartition> repartitionss = new ArrayList<>();
        for ( TemplateItem templateItem : templateItems){
            repartition = new Repartition();
            repartition.setOperationId(controller.currentOperation.getId());
            repartition.setWeight(templateItem.getWeight());
            repartition.setUserId(templateItem.getUserId());
            repartitionss.add(repartition);
        }
        //System.out.println(repartitions.getPosition() + " - " + repartitions.getGlobalPosition() + " - " + repartitions.getSize());

        TerminalPosition terminalPosition = repartitions.getPosition();
        TerminalSize size = repartitions.getSize();
        grid.removeComponent(repartitions);
        fillRepartitionsCheckBoxList(repartitionss);
        addKeyboardListener(repartitions,this::weightAjustByKeystroke);
        repartitions.setPosition(terminalPosition);
        repartitions.setSize(size);
        repartitions.addTo(grid);
        //System.out.println(repartitions.getPosition() + " - " + repartitions.getGlobalPosition() + " - " + repartitions.getSize());
    }
}