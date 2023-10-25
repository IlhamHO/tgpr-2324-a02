package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Controller;
import tgpr.tricount.model.Tricount;
import tgpr.tricount.view.AddOperationView;

public class AddOperationController extends Controller {
    private Tricount tricount;
    public AddOperationController(Tricount tricount){
        this.tricount = tricount;
    }
    @Override
    public Window getView() {
        return new AddOperationView(this);
    }
}
