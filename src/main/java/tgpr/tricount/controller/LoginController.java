package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Model;
import tgpr.framework.Tools;
import tgpr.tricount.TricountApp;
import tgpr.tricount.model.Security;
import tgpr.tricount.model.User;
import tgpr.tricount.view.LoginView;
import tgpr.framework.Controller;
import tgpr.framework.ErrorList;
import tgpr.tricount.view.TestView;

import java.util.List;

public class LoginController extends Controller{

    private final LoginView view = new LoginView(this);

    @Override
    public Window getView() {
        return view;
    }

    public void seedData(){
        Model.seedData(TricountApp.DATABASE_SCRIPT_FILE);
    }

    public ErrorList login(String mail, String password){
        var errors = new ErrorList();
        //errors.add(UserValidator.isValidPseudo(pseudo));        A faire après
        //errors.add(UserValidator.isValidPassword(password));    A faire après
        if(errors.isEmpty()){
            var users = User.getByMail(mail);
            if(users == null){
                showError(new tgpr.framework.Error("unknow mail"));
                view.clearTxtMail();
            }else if(!users.getHashedPassword().equals(Tools.hash(password))) {
                showError(new tgpr.framework.Error("invalide password"));
                view.clearTxtPassword();
            }else{
                Security.login(users);
                Controller.navigateTo(new TestController());
            }
        }
        return errors;
    }


    public List<User> getUsers() {
        return User.getAll();
    }

    public void exit(){
        System.exit(0);
    }
}
