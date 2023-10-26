package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Controller;
import tgpr.framework.Model;
import tgpr.tricount.model.Repartition;
import tgpr.tricount.model.Subscription;
import tgpr.tricount.model.Tricount;
import tgpr.tricount.model.User;
import tgpr.tricount.view.EditTricountView;

import java.util.ArrayList;
import java.util.List;

public class EditTricountController extends Controller{

    private final Tricount tricount;
    private Subscription subscription = null;
    private final User user;
    private final List<String> newTricorder;

    public EditTricountController(Tricount tricount, User user) {

        this.tricount = tricount;
        this.subscription = new Subscription();
        this.user = user;
        this.newTricorder = new ArrayList<>();


        EditTricountView view = new EditTricountView(this);

    }
    public void btnAddUserOnTricount(String userAdd){
        if(userAdd.compareTo("-- Select a User --")!=0){
            newTricorder.add(userAdd);
            User user1 = User.getByFullName(userAdd);
            subscription.setTricountId(tricount.getId());
            subscription.setUserId(user1.getId());
            subscription.save();
            subscription.reload();
        }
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
            return "(creator)";
        else
            return " ";
    }
    public String titleTricount(){
        return tricount.getTitle();
    }
    public String descriptionTricount(){
        String description = tricount.getDescription();
        if (description == null)
            return " ";
        else
            return description;
    }
    public String userHasSpent(User user){
        System.out.println("EditTricountController : check userHasSpent");
        int currentTricountId = tricount.getId();
        System.out.println(currentTricountId);
        int currentUserId = user.getId();
        System.out.println(currentUserId);
        if(Repartition.getIfWeight(currentTricountId, currentUserId ))
            return "(*)";
        else
            return " ";
    }
}
