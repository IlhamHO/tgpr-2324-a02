package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.CheckBoxList;
import com.googlecode.lanterna.gui2.ComboBox;
import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Controller;
import tgpr.tricount.model.*;
import tgpr.tricount.view.AddOperationView;

public class AddOperationController extends Controller {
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
        var repartitionTemplates = Template.getAll();
        combo.addItem(Template.DUMMY);
        for (int i = 0 ; i < repartitionTemplates.size() ; ++i){
            combo.addItem(i+1,repartitionTemplates.get(i));
        }
        return combo;
    }
    public AddOperationController(Tricount tricount){
        currentTricount = tricount;

        currentOperation = new Operation();
        currentUsers = getParticipantsList();
        currentTemplates = getTemplatesList();
        currentRepartitions = generateRepartitions();
    }
    public CheckBoxList<Repartition> generateRepartitions(){
        CheckBoxList<Repartition> res = new CheckBoxList<>();
        for (int i = 0 ; i < currentUsers.getItemCount() ; ++i){
            Repartition rep = new Repartition();
            rep.setUserId(currentUsers.getItem(i).getId());
            rep.setWeight(0);
            res.addItem(rep);
        }
        return res;
    }
    @Override
    public Window getView() {
        return new AddOperationView(this);
    }
}