package tgpr.tricount.controller;
import tgpr.tricount.view.ProfileView;
import com.googlecode.lanterna.gui2.Window;
import tgpr.tricount.model.*;

import tgpr.framework.Controller;
public class ProfileController extends Controller {

        private final User user;
        private final ProfileView view ;
        public ProfileController (User user){
            this.user= user;
            view = new ProfileView(this, user);
        }

    @Override
    public Window getView() {
        return view;
    }


}
