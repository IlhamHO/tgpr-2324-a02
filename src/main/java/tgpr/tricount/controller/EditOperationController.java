package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Controller;
import tgpr.tricount.model.*;
import tgpr.tricount.view.EditOperationView;
import tgpr.tricount.view.ListTricountsView;
import tgpr.tricount.view.ViewTricountView;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import static tgpr.tricount.model.Security.getLoggedUser;

public class EditOperationController extends Controller {
    public final ViewTricountView viewTricountView;

    public final Tricount tricount;

    public final Operation operation;

    public final User user;

    public final ListTricountsView listTricountsView;

    public final List<Repartition> repartitions;

    public EditOperationController(Operation operation, ViewTricountView viewTricountView, ListTricountsView listTricountsView){
        this.operation = operation;
        this.tricount = operation.getTricount();
        this.repartitions = operation.getRepartitions();
        this.viewTricountView = viewTricountView;
        this.user = getLoggedUser();
        this.listTricountsView = listTricountsView;
    }
    public List<String> save(Operation operation, List<Repartition>repartitions) {
        List<String> errors = new ArrayList<>();
        try {
            operation.save();
        } catch (Exception exception) {
            errors.add("Can't save 'Operation'");
            return errors;
        }

        List<Repartition> currentRepartitions = operation.getRepartitions();
        // supprimer les repartitions des participants du tricount qui ne participent plus à l'opération
        for (Repartition repartition : currentRepartitions) {
            if (!repartitions.contains(repartition))
                repartition.delete();
        }

        // ajouter ou màj les repartitions des participants à l'opération
        for (Repartition repartition : repartitions) {
            try {
                repartition.save();
            } catch (Exception exception) {
                errors.add("Can't save 'Repartitions'");
                break;
            }

        } return errors;
    }
        //controller.viewTricountView.reloadData();
        //controller.viewTricountView.refresh();
        //close();


    //Methode delete ICI

    public boolean isCreator(int userId) {
        return (userId == this.tricount.getCreatorId());
    }

    public void deleteOperation(){

        if (Security.isLoggedUser(user)) {
            if (Security.isAdmin() || isCreator(user.getId())) {
                if (askConfirmation("You're about to delete this operation. Do you confirm?", "Delete operation")) {
                    operation.delete();
                    Controller.navigateTo(new ViewTricountController(tricount, user, listTricountsView));
                }
            }
         }
    }



    public Template saveRepartitionAsTemplate(List<Repartition>repartitions){
        Template template = new Template();
        int randomNum = ThreadLocalRandom.current().nextInt(10, 90 + 1);
        template.setTitle("test " + randomNum);
        template.setTricountId(tricount.getId());
        template = template.save();
        for(Repartition repartition : repartitions){
            TemplateItem templateItem = new TemplateItem();
            templateItem.setTemplateId(template.getId());
            templateItem.setUserId(repartition.getUserId());
            templateItem.setWeight(repartition.getWeight());
            templateItem.save();
        }
        return template;
    }

    @Override
    public Window getView() {
        return new EditOperationView(this);
    }
}
