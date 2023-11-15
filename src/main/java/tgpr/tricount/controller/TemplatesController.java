package tgpr.tricount.controller;


import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Controller;
import tgpr.tricount.model.*;
import tgpr.tricount.view.TemplatesView;

import java.util.List;

public class TemplatesController extends Controller {
    private final TemplatesView view;
    private final Tricount tricount;

    public TemplatesController(Tricount tricount){
        this.tricount = tricount;
        view = new TemplatesView(this,tricount);
    }
    public List<Template> templatesListByTricount(){
        return tricount.getTemplates();
    }

    public List<TemplateItem> templateItemsListByTemplate(Template template){
        return template.getTemplateItems();
    }

    public List<User> getParticipants(Tricount tricount){
        return tricount.getParticipants();
    }

    public void editTemplate(Template template){
        navigateTo(new EditTemplateController(template,tricount));
    }
    public Template addTemplate(Tricount tricount) {
        //EN CONSTRUCTION
       return null;
    }
    public void updateTemplateItems(List<Template> templateList, Template template){
        for(var t: templateList){
            for(var i: t.getTemplateItems()){
                i.save();
            }
        }
        var controller = new TemplateItemsController(template);
        navigateTo(controller);
        view.reloadData();
    }
    public void deleteTemplate(Template template){
        if(askConfirmation("You are about to delete this template. Please confirm.","Delete Template")) {
            template.delete();
            view.close();
        }
        view.reloadData();
    }

    @Override
    public Window getView() {
        return view;
    }
}
