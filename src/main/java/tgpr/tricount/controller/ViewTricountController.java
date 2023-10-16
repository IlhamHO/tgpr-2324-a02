package tgpr.tricount.controller;

import java.util.List;

import com.googlecode.lanterna.gui2.Window;
import tgpr.tricount.model.Operation;
import tgpr.tricount.model.Tricount;
import tgpr.tricount.model.User;
import tgpr.tricount.view.ViewTricountView;
import tgpr.framework.Controller;


public class ViewTricountController extends Controller {
    private final ViewTricountView view = new ViewTricountView(this);

    @Override
    public Window getView() {
        return view;
    }

    public Tricount getTricount(int id ){
       Tricount tricount = getTricount(id);
       return tricount;
    }
    public List<Operation> getOperation() {
        return Operation.getAll();
    }
    public List<User> getUsers() {
        return User.getAll();
    }
    public void exit(){
        System.exit(0);
    }
//    public static Operation findOpertation(int id){
//       Operation operation;
//        operation = Operation.getByKey(id);
//
//        return operation ;
//    }





    //   @Override
//    public Window getView() {
//        return view;
//    }
//    public void exit(){
//        System.exit(0);
//    }

}
