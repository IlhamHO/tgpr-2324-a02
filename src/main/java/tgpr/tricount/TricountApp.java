package tgpr.tricount;

import tgpr.framework.Controller;
import tgpr.framework.Model;
import tgpr.tricount.controller.AddTricountController;
import tgpr.tricount.controller.LoginController;
import tgpr.tricount.controller.TestController;
import tgpr.tricount.controller.ViewTricountController;

import tgpr.tricount.controller.*;

import tgpr.tricount.model.Tricount;
import tgpr.tricount.controller.ProfileController;
import tgpr.tricount.controller.TestController;
import tgpr.tricount.model.User;
import tgpr.tricount.controller.ViewBalanceController;
import tgpr.tricount.model.Security;
import tgpr.tricount.model.Tricount;
import tgpr.tricount.model.User;

import static tgpr.tricount.model.Security.login;

public class TricountApp {
    public final static String DATABASE_SCRIPT_FILE = "/database/tgpr-2324-a02.sql";

    public static void main(String[] args) {

        //TEST
        Tricount tricount = Tricount.getByKey(4);
        User user = User.getByKey(1);

        if (!Model.checkDb(DATABASE_SCRIPT_FILE))
            Controller.abort("Database is not available!");
        else {
            Controller.navigateTo(new LoginController());
<<<<<<< HEAD
            Security.login(user);
            Controller.navigateTo(new ViewBalanceController(tricount,user));
=======

            //Controller.navigateTo(new TestController());
            //User user = User.getByKey(1);
            //Controller.navigateTo(new ProfileController(user));

>>>>>>> 3e9d58f92c284d6ffd63703b3d1cf34c11c933c4
        }
    }
}
