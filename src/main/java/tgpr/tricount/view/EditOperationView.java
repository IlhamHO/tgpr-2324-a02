package tgpr.tricount.view;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.gui2.dialogs.DialogWindow;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import tgpr.framework.ErrorList;
import tgpr.framework.Layouts;
import tgpr.tricount.controller.EditOperationController;
import tgpr.tricount.model.*;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static java.lang.Double.parseDouble;

public class EditOperationView extends DialogWindow {

    private EditOperationController controller;
    enum errorsFields{title,amount,date,weight};

    private final Panel root = Panel.verticalPanel(0);

    private final Panel grid = Panel.gridPanel(2)
            .sizeTo(70,17);

    private final Label title = new Label("Title:");
    private final TextBox txtTitle = new TextBox().sizeTo(30);
    private final Label titleError = new Label("minimum 3 chars")
            .setForegroundColor(TextColor.ANSI.RED).setVisible(false);

    private final Label amount = new Label("Amount:");
    private final TextBox txtAmount = new TextBox().sizeTo(9);
    private final Label amountError = new Label("amount must be number and positive")
            .setForegroundColor(TextColor.ANSI.RED).setVisible(false);

    private final Label date = new Label("Date:");
    private final TextBox txtDate = new TextBox().sizeTo(11);
    private final Label dateError = new Label("")
            .setForegroundColor(TextColor.ANSI.RED).setVisible(false);
    private final Label invalidDateError = new Label("date may not be in the future")
            .setForegroundColor(TextColor.ANSI.RED).setVisible(false);
    private LocalDate operationDate = LocalDate.now();

    private final Label paidLabel = new Label("Paid by:");

    public ComboBox<Template> templatesComboBox;

    public CheckBoxList<Repartition> repartitionsCheckBoxList;

    public ComboBox<User> paricipantsComboBox;

    private final Label repartitionLabel = new Label("");

    private final Panel subRepartitionPanel = Panel.horizontalPanel();

    //Sub panel repartition
    private final Button apply = new Button("Apply",this::apllayTemplate);

    //Weight
    private final Label weight = new Label("");

    private final Label weightError = new Label("you must select at least one")
            .setForegroundColor(TextColor.ANSI.RED).setVisible(false);

    //Buttons
    private final Panel buttons = Panel.horizontalPanel().end();

    private final Button delete = new Button("Delete",this::delete).addTo(buttons);

    private final Button save = new Button("Save",this::save).addTo(buttons);



    private final Button saveRepartition = new Button("Save Repartition as Template",
            this::saveRepartitionAsTemplate).addTo(buttons);

    private final Button cancel = new Button("Cancel",() -> {this.close();}).addTo(buttons);
    private final Label msg1AfterSave =  new Label("An error has occurred while saving.");
    private final Label msg2AfterSave =  new Label("please check the context of the 'Expense'");
    public EditOperationView(EditOperationController controller) {
        //Basic Window Properties
        super("Edit Expense");
        this.controller = controller;
        createForm();
    }

    public void fillParicipantsComboBox(){
        paricipantsComboBox = new ComboBox<User>();
        List<User> usersList = controller.tricount.getParticipants();
        for (int i = 0 ; i < usersList.size() ; ++i) {
            paricipantsComboBox.addItem(i, usersList.get(i));
            if (Objects.equals(controller.operation.getInitiator(), usersList.get(i)))
                paricipantsComboBox.setSelectedIndex(i);
        }
    }

    public void fillTemplatesComboBox(Template template ){
        //Templates loading
        templatesComboBox = new ComboBox<>();
        List<Template> repartitionTemplates = Template.getAll();
        templatesComboBox.addItem(Template.DUMMY);
        for (int i = 0 ; i < repartitionTemplates.size() ; ++i){
            templatesComboBox.addItem(i+1,repartitionTemplates.get(i));
            if (template != null && repartitionTemplates.get(i) == template) {
                templatesComboBox.setSelectedIndex(i);
            }
        }
    }

    public void fillRepartitionsCheckBoxList(List<Repartition> repartitions){
        repartitionsCheckBoxList = new CheckBoxList<>();
        List<User> users = new ArrayList<>();
        List<User> participants = controller.tricount.getParticipants();
        //System.out.println(repartitions);
        for (int i = 0; i < repartitions.size() ; ++i){
            repartitionsCheckBoxList.addItem(repartitions.get(i), true);
            users.add(repartitions.get(i).getUser());
        }

        int i = repartitionsCheckBoxList.getItemCount();
        for (User participant : participants){
            if (!users.contains(participant)){
                Repartition repartition = new Repartition();
                repartition.setWeight(0);
                repartition.setUserId(participant.getId());
                repartition.setOperationId(controller.operation.getId());
                repartitionsCheckBoxList.addItem(repartition, false);
                i++;
            }
        }
    }

    private Boolean weightAjustByKeystroke(KeyStroke keyStroke) {
        Character key = keyStroke.getCharacter();
        KeyType type = keyStroke.getKeyType();


    if (key == null) {
            var selected = repartitionsCheckBoxList.getSelectedItem();

            if (type == KeyType.ArrowLeft && selected.getWeight() > 0) {
                selected.setWeight(selected.getWeight() - 1);
                if (selected.getWeight() == 0)
                    repartitionsCheckBoxList.setChecked(selected, false);
            } else if (type == KeyType.ArrowRight) {
                if (selected.getWeight() == 0)
                    repartitionsCheckBoxList.setChecked(selected, true);
                selected.setWeight(selected.getWeight() + 1);
            }
        } else if (key == '+' || key == '-') {
            var selected = repartitionsCheckBoxList.getSelectedItem();
            int currentWeight = selected.getWeight();
            int newWeight = (key == '+') ? currentWeight + 1 : Math.max(0, currentWeight - 1);
            selected.setWeight(newWeight);

            if (newWeight == 0) {
                repartitionsCheckBoxList.setChecked(selected, false);
            } else {
                repartitionsCheckBoxList.setChecked(selected, true);
            }
        }

        validateForm();
        return true;
    }


    //construction de l'interface d'affichage du formulaire
    private void createForm(){
        setHints(List.of(Hint.CENTERED, Hint.MODAL));
        setCloseWindowWithEscape(true);
        setComponent(root);

        root.addEmpty();

        grid.addTo(root);

        //Title
        title.addTo(grid);
        txtTitle.setText(controller.operation.getTitle());
        txtTitle.addTo(grid).setTextChangeListener((a, b) -> validateForm());

        grid.addEmpty();
        titleError.addTo(grid);

        //Amount
        DecimalFormat df = new DecimalFormat("#0.00"); // pour ajouter le symbole €
        df.setRoundingMode(RoundingMode.HALF_DOWN);
        amount.addTo(grid);
        txtAmount.setText(controller.operation.getAmount()+"");
        txtAmount.addTo(grid).setTextChangeListener((a,b) -> validateForm());

        grid.addEmpty();
        amountError.addTo(grid);

        //Date
        date.addTo(grid);
        txtDate.addTo(grid);
        txtDate.setText(controller.operation.getOperationDate().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
        txtDate.setTextChangeListener((a,b) -> validateForm());

        grid.addEmpty();
        dateError.addTo(grid);

        //Payed by
        paidLabel.addTo(grid);
        fillParicipantsComboBox();
        paricipantsComboBox.addTo(grid);
        grid.addEmpty().addEmpty();

        //Repartition template
        repartitionLabel.addTo(grid).setText("Use a repartition\n template (optional):");
        subRepartitionPanel.addTo(grid);
        fillTemplatesComboBox(null);
        templatesComboBox.addTo(subRepartitionPanel);

        apply.addTo(subRepartitionPanel);
        grid.addEmpty().addEmpty();

        //Repartition list
        weight.addTo(grid).setText("For whom:\n(weight: ←/→ or -/+)");
        fillRepartitionsCheckBoxList(controller.operation.getRepartitions());
        repartitionsCheckBoxList.addTo(grid);

        //Keyboard listener for arrows
        addKeyboardListener(repartitionsCheckBoxList,this::weightAjustByKeystroke);

        grid.addEmpty();
        weightError.addTo(grid);

        //Buttons line
        buttons.addTo(root);
        delete.addTo(buttons);
        save.addTo(buttons);
        saveRepartition.addTo(buttons);
        cancel.addTo(buttons);

        Panel msgPanel = new Panel().setLayoutManager(new LinearLayout(Direction.HORIZONTAL)).setLayoutData(Layouts.LINEAR_CENTER);
        root.addComponent(msgPanel);
        msgPanel.setLayoutManager(new GridLayout(1));
        msg1AfterSave.setLayoutData(GridLayout.createLayoutData(
                GridLayout.Alignment.CENTER,
                GridLayout.Alignment.CENTER,
                true, true));

        msg1AfterSave.setVisible(false).setBackgroundColor(TextColor.ANSI.RED).setForegroundColor(TextColor.ANSI.WHITE);
        msg1AfterSave.addTo(msgPanel);

        msg2AfterSave.setLayoutData(GridLayout.createLayoutData(
                GridLayout.Alignment.CENTER, // Alignement horizontal
                GridLayout.Alignment.CENTER,
                true, true));

        msg2AfterSave.setVisible(false).setBackgroundColor(TextColor.ANSI.RED).setForegroundColor(TextColor.ANSI.WHITE);
        msg2AfterSave.addTo(msgPanel);

        //Focus on title field
        txtTitle.takeFocus();
    }

    private void validateForm() {

        var errors = new ErrorList();

        //Title
        if (txtTitle.getText().isEmpty() || txtTitle.getText().length() < 3|| txtTitle.getText().isBlank()) {
            titleError.setVisible(true);
            errors.add("wrong title", errorsFields.title);
        } else {
            titleError.setVisible(false);
            errors.clear(errorsFields.title);
        }

        //Amount
        try {
            //Tentative de conversion de la chaine en double.
            double value = Double.parseDouble(txtAmount.getText());

            if (value > 0) {
                amountError.setVisible(false);
                errors.clear(errorsFields.amount);
            } else {
                amountError.setVisible(true);
                errors.add("wrong amount", errorsFields.amount);
            }
        }catch (NumberFormatException ex){
            amountError.setVisible(true);
            errors.add("wrong amount", errorsFields.amount);
            }

        //Date
        boolean dateErrorBool = false;

        try {
            DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            operationDate = LocalDate.parse(txtDate.getText(), format);
        } catch (DateTimeParseException e) {
            dateErrorBool = true;
            dateError.setText("invalid date");
            dateError.setVisible(true);
            errors.add("invalid date", errorsFields.date);
        }

        if (!dateErrorBool) {
            if (operationDate.isAfter(LocalDate.now())) {
                dateError.setText("date may not be in the future");
                dateError.setVisible(true);
                errors.add("date in future", errorsFields.date);
            } else {
                dateError.setVisible(false);
                errors.clear(errorsFields.date);
            }
        }

        //Weight
        if (repartitionsCheckBoxList.getCheckedItems().isEmpty()) {
            weightError.setVisible(true);
            errors.add("no repartition selected", errorsFields.weight);
        } else {
            weightError.setVisible(false);
        }
        // Permets de savoir si une des valeurs du formulaire a changer
        Boolean changed = false;
        boolean repartitionChanged = false;
        if(!errors.hasErrors()){
            if (!Objects.equals(txtTitle.getText(), controller.operation.getTitle()) ||
                    !Objects.equals(parseDouble(txtAmount.getText()), controller.operation.getAmount()) ||
                    !Objects.equals(LocalDate.parse(txtDate.getText(), DateTimeFormatter.ofPattern("dd-MM-yyyy")), controller.operation.getOperationDate()) ||
                    !Objects.equals(paricipantsComboBox.getItem(paricipantsComboBox.getSelectedIndex()).getId(), controller.operation.getInitiatorId())
            ) {
                changed = true;
            } else {
                List<Repartition> repartitions = controller.operation.getRepartitions();
                if (repartitions.size() != repartitionsCheckBoxList.getCheckedItems().size()) {
                    changed = true;
                } else {
                    for (Repartition repartition : repartitionsCheckBoxList.getCheckedItems()) {
                        if (!repartitions.contains(repartition)) {
                            changed = true;
                            repartitionChanged = true;
                            break;
                        }
                    }
                }
            }
        }

        //Save button
        save.setEnabled(!errors.hasErrors() && changed);
        saveRepartition.setEnabled(!errors.hasErrors(errorsFields.weight));
    }

    private void save(){
        ErrorList errors = new ErrorList();
        List<Repartition> repartitions;
        Operation operation = controller.operation;
        operation.setTitle(txtTitle.getText());
        operation.setAmount(parseDouble(txtAmount.getText()));
        operation.setOperationDate((LocalDate.parse(txtDate.getText(), DateTimeFormatter.ofPattern("dd-MM-yyyy"))));
        operation.setInitiatorId(paricipantsComboBox.getItem(paricipantsComboBox.getSelectedIndex()).getId());
        //operation.setCreatedAt(LocalDateTime.now());
        repartitions = repartitionsCheckBoxList.getCheckedItems();
        errors = controller.save(operation, repartitions);
        Label msg = new Label("");
        if (errors.hasErrors()) {
            msg1AfterSave.setVisible(true);
            msg2AfterSave.setVisible(true);
        } else
            close();
        }


    private void delete(){
        controller.deleteOperation();
        close();
        // il faut ajouter le message soit d'erreur soit de succès
    }
    private void saveRepartitionAsTemplate(){
        Template template;
        List<Repartition> repartitions;
        repartitions = repartitionsCheckBoxList.getCheckedItems();
        template = controller.saveRepartitionAsTemplate(repartitions);
        templatesComboBox.addItem(template) ;
        templatesComboBox.setSelectedIndex(templatesComboBox.getItemCount()-1);
        // il faut ajouter le message soit d'erreur soit de succès
    }

    public void apllayTemplate(){
        Repartition repartition;
        Template template = templatesComboBox.getSelectedItem();
        List<TemplateItem> templateItems = template.getTemplateItems();
        List<Repartition> repartitions = new ArrayList<>();
        for ( TemplateItem templateItem : templateItems){
            repartition = new Repartition();
            repartition.setOperationId(controller.operation.getId());
            repartition.setWeight(templateItem.getWeight());
            repartition.setUserId(templateItem.getUserId());
            repartitions.add(repartition);
        }
        //System.out.println(repartitionsCheckBoxList.getPosition() + " - " + repartitionsCheckBoxList.getGlobalPosition() + " - " + repartitionsCheckBoxList.getSize());

        TerminalPosition terminalPosition = repartitionsCheckBoxList.getPosition();
        TerminalSize size = repartitionsCheckBoxList.getSize();
        grid.removeComponent(repartitionsCheckBoxList);
        fillRepartitionsCheckBoxList(repartitions);
        addKeyboardListener(repartitionsCheckBoxList,this::weightAjustByKeystroke);
        repartitionsCheckBoxList.setPosition(terminalPosition);
        repartitionsCheckBoxList.setSize(size);
        repartitionsCheckBoxList.addTo(grid);
        //System.out.println(repartitionsCheckBoxList.getPosition() + " - " + repartitionsCheckBoxList.getGlobalPosition() + " - " + repartitionsCheckBoxList.getSize());
    }

}