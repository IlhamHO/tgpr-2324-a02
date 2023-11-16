package tgpr.tricount.controller;


import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Controller;
import tgpr.tricount.model.Security;
import tgpr.tricount.model.Template;
import tgpr.tricount.model.TemplateItem;
import tgpr.tricount.model.User;
import tgpr.tricount.view.TemplateItemsView;

import java.util.List;

public class TemplateItemsController extends Controller {
    private TemplateItemsView view;
    private Template template;

    public TemplateItemsController(Template template){
        this.template = template;

    }

    public List<TemplateItem> getTemplateItemList(Template template){
        for(var t : template.getTemplateItems()){
            t.save();
        }
        return template.getTemplateItems();
    }

    @Override
    public Window getView() {
        return new TemplateItemsView(this,template);
    }
}
