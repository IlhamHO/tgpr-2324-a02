package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Controller;
import tgpr.tricount.model.Tricount;
import tgpr.tricount.model.User;
import tgpr.tricount.view.EditTricountView;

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

    public String testCreatorTricount(int userId, int tricountCreatorId){
        if(userId == tricountCreatorId)
            return "(*)";
        else
            return "";
    }

}
