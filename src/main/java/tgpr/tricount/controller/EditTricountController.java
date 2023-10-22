package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Controller;
import tgpr.tricount.model.User;
import tgpr.tricount.view.EditTricountView;

import java.util.List;

public class EditTricountController extends Controller{

    private EditTricountView view = new EditTricountView(this);

    @Override
    public Window getView(){
        return new EditTricountView(this);
    }
    public List<User> getUsers(){
        return User.getAll();
    }
}
