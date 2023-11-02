package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.Window;
import tgpr.tricount.model.Operation;
import tgpr.tricount.model.Repartition;
import tgpr.tricount.model.Tricount;
import tgpr.tricount.model.User;
import tgpr.tricount.view.ViewOperationView;
import tgpr.framework.Controller;
import java.util.List;

public class ViewOperationController extends Controller {

    private final User user;
    private final ViewOperationView view ;

    public ViewOperationController (User user, Operation operation){
        this.user= user;
        view = new ViewOperationView(this, user, operation);
    }


    public Window getView() {
        return view;
    }
}
