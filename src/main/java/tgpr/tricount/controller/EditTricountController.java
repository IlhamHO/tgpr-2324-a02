package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Controller;
import tgpr.framework.Model;
import tgpr.tricount.model.Subscription;
import tgpr.tricount.model.Tricount;
import tgpr.tricount.model.User;
import tgpr.tricount.view.EditTricountView;

import java.util.ArrayList;
import java.util.List;

public class EditTricountController extends Controller{

    private final Tricount tricount;
    private final User user;


    public EditTricountController(Tricount tricount, User user) {

        this.tricount = tricount;
        this.user = user;

        EditTricountView view = new EditTricountView(this);
    }

    @Override
    public Window getView(){
        return new EditTricountView(this);
    }
    public List<User> getUsers(){
        return User.getAll();
    }
    public List<User> participants(){
        return this.tricount.getParticipants();
    }
    public Tricount getTricount(){
        return tricount;
    }

    public String CreatorTricount(int userId, int tricountCreatorId){
        if(userId == tricountCreatorId)
            return "(*)";
        else
            return "";
    }
    public String titleTricount(){
        return tricount.getTitle();
    }
    public String descriptionTricount(){
        return tricount.getDescription();
    }
    public boolean userHasSpent(){
        if(Subscription.getByKey(tricount.getId(), user.getId())!=null)
            return true;
        else
            return false;
    }
}
