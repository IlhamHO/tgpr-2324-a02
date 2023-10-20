package tgpr.tricount;

import tgpr.framework.Controller;
import tgpr.framework.Model;
import tgpr.tricount.controller.AddTricountController;
import tgpr.tricount.controller.LoginController;

public class TricountApp {
    public final static String DATABASE_SCRIPT_FILE = "/database/tgpr-2324-a02.sql";

    public static void main(String[] args) {
        if (!Model.checkDb(DATABASE_SCRIPT_FILE))
            Controller.abort("Database is not available!");
        else {
            //Controller.navigateTo(new TestController());
            //Controller.navigateTo(new AddTricountController());
            Controller.navigateTo(new LoginController());
        }
    }
}
