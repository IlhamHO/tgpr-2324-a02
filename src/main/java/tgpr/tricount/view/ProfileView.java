package tgpr.tricount.view;

import com.googlecode.lanterna.gui2.BasicWindow;
import tgpr.tricount.controller.ProfileController;

public class ProfileView extends BasicWindow {
    private final ProfileController controller;
    public ProfileView(ProfileController controller){
        this.controller = controller;
    }
}
