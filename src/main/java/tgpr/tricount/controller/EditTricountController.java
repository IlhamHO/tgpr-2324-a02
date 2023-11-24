package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Controller;
import tgpr.tricount.model.*;
import tgpr.tricount.view.EditTricountView;

import java.util.List;

public class EditTricountController extends Controller {
    private final Tricount tricount;
    private Subscription subscription = null;
    private final User user;

    public EditTricountController(Tricount tricount, User user) {
        this.tricount = tricount;
        this.subscription = new Subscription();
        this.user = user;
    }

    public void btnAddUserOnTricount(String userAdd) {
        if (userAdd.compareTo("-- Select a User --") != 0) {
            User user1 = User.getByFullName(userAdd);
            subscription.setTricountId(tricount.getId());
            subscription.setUserId(user1.getId());
            subscription.save();
            subscription.reload();
        }
    }
    public void btnsaveTricount(String titre, String description){

        tricount.setTitle(titre);
        tricount.setDescription(description);
        tricount.save();
    }

    @Override
    public Window getView() {
        return new EditTricountView(this);
    }

    public List<User> getUsers() {
        return User.getAll();
    }

    public List<User> participants() {
        return this.tricount.getParticipants();
    }

    public Tricount getTricount() {
        return tricount;
    }

    public String titleTricount() {
        return tricount.getTitle();
    }

    public String descriptionTricount() {
        String description = tricount.getDescription();
        if (description == null)
            return "";
        else
            return description;
    }

    public boolean userHasSpent(User user) {
        return Repartition.getIfWeight(tricount.getId(), user.getId());
    }

    public boolean isCreator(int userId) {
        return (userId == this.tricount.getCreatorId());
    }

    public void deleteTricount() {

        if (Security.isLoggedUser(user)) {
            if (Security.isAdmin() || isCreator(user.getId())) {
                if (askConfirmation("You're about to delete this tricount. Do you confirm?", "Delete Tricount")) {
                    tricount.delete();
                    Controller.navigateTo(new ListTricountsController());
                }
            }
        }
    }

    public void getTemplates(Tricount tricount){
        var controller = new TemplatesController(tricount);
        navigateTo(controller);
    }

    public boolean tricountExists(String title){
        var listOfAllTricounts = Tricount.getAll();
        for (int i = 0 ; i < listOfAllTricounts.size() ; ++i){
            if (listOfAllTricounts.get(i).getTitle().equalsIgnoreCase(title))
                return true;
        }
        return false;
    }
}
