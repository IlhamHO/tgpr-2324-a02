package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.ComboBox;
import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Controller;
import tgpr.tricount.model.Template;
import tgpr.tricount.model.Tricount;
import tgpr.tricount.model.User;
import tgpr.tricount.view.AddOperationView;

public class AddOperationController extends Controller {
    private final Tricount tricount;
    public static ComboBox<User> getAllUsersInPayedByList(){
        var combo = new ComboBox<User>();
        var usersList = User.getAll();
        for (int i = 0 ; i < usersList.size() ; ++i)
            combo.addItem(i,usersList.get(i));
        return combo;
    }
    public static ComboBox<Template> templatesLoading(){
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
        this.tricount = tricount;
    }
    @Override
    public Window getView() {
        return new AddOperationView(this);
    }
}