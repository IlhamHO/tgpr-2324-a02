package tgpr.tricount;

import tgpr.framework.Controller;
import tgpr.framework.Model;
import tgpr.tricount.controller.LoginController;
import tgpr.tricount.controller.ProfileController;
import tgpr.tricount.controller.TestController;
import tgpr.tricount.controller.ViewOperationController;
import tgpr.tricount.model.Operation;
import tgpr.tricount.model.Tricount;
import tgpr.tricount.model.User;


public class TricountApp {
    public final static String DATABASE_SCRIPT_FILE = "/database/tgpr-2324-a02.sql";

    public static void main(String[] args) {

        //TEST
//        Operation operation = Operation.getByKey(2);
//        Tricount tricount = Tricount.getByKey(4);
//        User user = User.getByKey(1);
//        Security.login(user);



        if (!Model.checkDb(DATABASE_SCRIPT_FILE))
            Controller.abort("Database is not available!");
        else {
            //Controller.navigateTo(new LoginController());
            //Security.login(user);

            //Controller.navigateTo(new TestController());
            //User user = User.getByKey(1);
            //Controller.navigateTo(new ProfileController(user));


            //TEST
            //Controller.navigateTo(new ViewBalanceController(tricount));

            //TEST EDITOPERTAION
           //Controller.navigateTo( new EditOperationController(operation, new ViewTricountView(new ViewTricountController(tricount,user),tricount)));

            // TEST VIEW OP
            User user = User.getByKey(1);
            Operation operation  = Operation.getByKey(1);
            Controller.navigateTo(new ViewOperationController(user, operation));

            


        }
    }
}
