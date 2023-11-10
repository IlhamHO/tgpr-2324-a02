package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Controller;
import tgpr.tricount.model.User;
import tgpr.tricount.view.ListTricountsView;
import tgpr.tricount.view.ProfileView;

public class ProfileController extends Controller {
        private final User user;
        public final ListTricountsView listTricountsView;
        private final ProfileView view ;
        public ProfileController(ListTricountsView listTricountsView){
            var user = new User();
            this.listTricountsView = listTricountsView;
            this.user= user;
            view = new ProfileView(this, user);
        }
    @Override
    public Window getView() {
        return view;
    }

    public void changePassword() {
            Controller.navigateTo(new ChangePasswordController());
    }
//lien vers edit profil
//    public void editProfil() {
//            Controller.navigateTo(new editProfilController());
//    }
}
