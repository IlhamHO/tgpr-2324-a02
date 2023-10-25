package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Controller;
import tgpr.tricount.view.ProfileView;


public class ProfileController extends Controller {
    private final ProfileView view = new ProfileView(this);
    @Override
    public Window getView() {
        return view;
    }
}
