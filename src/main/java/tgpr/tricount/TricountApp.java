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

public class TricountApp {
    public final static String DATABASE_SCRIPT_FILE = "/database/tgpr-2324-a02.sql";

    public static void main(String[] args) {
        if (!Model.checkDb(DATABASE_SCRIPT_FILE))
            Controller.abort("Database is not available!");
        else {
            Controller.navigateTo(new LoginController());

            //Controller.navigateTo(new TestController());
            //User user = User.getByKey(1);
            //Controller.navigateTo(new ProfileController(user));

        }
    }
}
