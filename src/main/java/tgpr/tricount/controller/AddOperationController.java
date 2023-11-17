package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.CheckBoxList;
import com.googlecode.lanterna.gui2.ComboBox;
import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Controller;
import tgpr.framework.ErrorList;
import tgpr.tricount.model.*;
import tgpr.tricount.view.AddOperationView;
import tgpr.tricount.view.ViewTricountView;

import java.util.ArrayList;
import java.util.List;

public class AddOperationController extends Controller {
    public final ViewTricountView viewTricountView;
    enum errorsFields{title,amount,date,weight};
    public final Tricount currentTricount;
    public final ComboBox<Template> currentTemplates;
    public final CheckBoxList<Repartition> currentRepartitions;
    public final ComboBox<User> currentUsers;
    public final Operation currentOperation;

    public ComboBox<User> getParticipantsList(){
        var combo = new ComboBox<User>();
        var usersList = currentTricount.getParticipants();
        for (int i = 0 ; i < usersList.size() ; ++i)
            combo.addItem(i,usersList.get(i));
        return combo;
    }

    public ComboBox<Template> getTemplatesList(){
        //Templates loading
        ComboBox<Template> combo = new ComboBox<>();
        var repartitionTemplates = currentTricount.getTemplates();
        combo.addItem(Template.DUMMY);
        for (int i = 0 ; i < repartitionTemplates.size() ; ++i){
            combo.addItem(i+1,repartitionTemplates.get(i));
        }
        return combo;
    }

    public AddOperationController(Tricount tricount, ViewTricountView viewTricountView){
        //Tricount Initialization
        currentTricount = tricount;
        this.viewTricountView = viewTricountView;

        //Operation Initialization based on tricount
        currentOperation = new Operation();
        currentOperation.setId(0);
        currentOperation.setTricountId(currentTricount.getId());

        //Context Variables Initialization
        currentUsers = getParticipantsList();
        currentTemplates = getTemplatesList();
        currentRepartitions = generateRepartitions(Repartition.getTriUserByKey(currentTricount.getId(),Security.getLoggedUserId()));

    }

    public CheckBoxList<Repartition> generateRepartitions(List<Repartition> repartitions){
        CheckBoxList<Repartition> res = new CheckBoxList<>();
        List<User> users = new ArrayList<>();
        List<User> participants = currentTricount.getParticipants();
        for (int i = 0; i < repartitions.size(); ++i) {
            res.addItem(repartitions.get(i), true);
            users.add(repartitions.get(i).getUser());
        }

        int i = res.getItemCount();
        for (User participant : participants) {
            if (!users.contains(participant)) {
                Repartition repartition = new Repartition();
                repartition.setWeight(1);
                repartition.setUserId(participant.getId());
                repartition.setOperationId(currentOperation.getId());
                res.addItem(repartition, true);
                i++;
            }
        }
        return res;
    }
    public Template addTemplate(){
        var controller = new EditTemplateController(currentTricount);
        navigateTo(controller);
        return controller.getTemplate();
    }
    public Template saveRepartitionAsTemplate(List<Repartition>repartitions){
        Template template = addTemplate();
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

    public int whereIsCurrentUserInParticipantsListIdx(ComboBox<User> combo){
        var user = Security.getLoggedUser().getId();

        for (int i = 0 ; i < combo.getItemCount() ; ++i) {
            if (combo.getItem(i).getId() == user){
                return i;
            }
        }
        return 0;
    }
    public CheckBoxList<Repartition> btnApplyRepartition (Template template){
        List<TemplateItem> list = template.getTemplateItems();
        CheckBoxList<Repartition> res = new CheckBoxList<>();
        for(TemplateItem ti : list) {
            Repartition rep = new Repartition();
            for (int i = 0; i < currentUsers.getItemCount(); ++i) {
                rep.setUserId(currentUsers.getItem(i).getId());
                if(ti.getUserId()==currentUsers.getItem(i).getId())
                    rep.setWeight(ti.getWeight());
                res.addItem(rep, true);
            }
        }
        return res;
    }
    @Override
    public Window getView() {
        return new AddOperationView(this);
    }

}