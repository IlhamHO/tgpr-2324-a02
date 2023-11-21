package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Controller;
import tgpr.framework.ErrorList;
import tgpr.tricount.model.Security;
import tgpr.tricount.model.Tricount;
import tgpr.tricount.model.Subscription;
import tgpr.tricount.view.AddTricountView;
import tgpr.tricount.view.ListTricountsView;

public class AddTricountController extends Controller {
    public enum Errors {TITLE, DESCRIPTION}
    public ListTricountsView listTricountsView;
    public AddTricountController(ListTricountsView listTricountsView){
        this.listTricountsView = listTricountsView;
    }
    public void createTricount(String title, String description){
        Tricount tricount = new Tricount(title,description, Security.getLoggedUserId());
        tricount.save();
        Subscription subscription = new Subscription(tricount.getId(),Security.getLoggedUserId());
        subscription.save();
    }
    public String sanitizeSql(String sql){
        return sql.replaceAll("'","\'");
    }

    public static boolean tricountsEndsWithSpace(String title){
        return title.endsWith(" ");
    }
    public static boolean tricountStartsWithSpace(String title){
        return title.startsWith(" ");
    }
    public static boolean tricountExistsWithSameCreator(String title){
        var listOfAllTricounts = Tricount.getAll();
        for (int i = 0 ; i < listOfAllTricounts.size() ; ++i){

            var existingTricount = listOfAllTricounts.get(i);
            var existingTricountTitle = existingTricount.getTitle().trim();
            var existingTricountCreator = existingTricount.getCreator();
            var currentUser = Security.getLoggedUser();

            if (existingTricountTitle.equalsIgnoreCase(title) && existingTricountCreator.equals(currentUser) )
                return true;
        }
        return false;
    }
    public void titleValidation(String title, ErrorList errorList){
        //Is title defined ?
        if (title == null)
            errorList.add("You must define a title",AddTricountController.Errors.TITLE);
        //If yes, does it start with space?
        else if (tricountStartsWithSpace(title))
            errorList.add("title cant start with space", AddTricountController.Errors.TITLE);
        //If not, is title long enough ?
        else if (title.length() < 3)
            errorList.add("minimum 3 chars", AddTricountController.Errors.TITLE);
        //If yes, is title unique ?
        else if (tricountExistsWithSameCreator(title))
            errorList.add("this title is already taken", AddTricountController.Errors.TITLE);
        //If yes, does it end with space?
        else if (tricountsEndsWithSpace(title))
            errorList.add("title can't end with space", AddTricountController.Errors.TITLE);
    }
    public void descriptionValidation(String description, ErrorList errorList){
        //Is description long enough ?
        if (description != null && description.length() < 3)
            errorList.add("optional but minimum 3 chars",AddTricountController.Errors.DESCRIPTION);
        //Is description too long?
        if(description != null && description.length() > 1023)
            errorList.add("this description is too long, please reduce it", Errors.DESCRIPTION);
    }
    @Override
    public Window getView() {
        return new AddTricountView(this);
    }
}
