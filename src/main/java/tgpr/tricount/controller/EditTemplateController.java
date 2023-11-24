package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Controller;
import tgpr.framework.Error;
import tgpr.tricount.model.*;
import tgpr.tricount.view.EditTemplateView;

import java.util.List;
import java.util.regex.Pattern;
public class EditTemplateController extends Controller {
    private EditTemplateView view;
    private Template template;
    private Tricount tricount;
    private boolean isNew;

    public EditTemplateController(Template template, Tricount tricount){
        this.template = template;
        this.tricount = tricount;
        isNew = template == null;
        view = new EditTemplateView(this,template,tricount );
    }
    public EditTemplateController(Tricount tricount){
        this(null, tricount);
    }



    @Override
    public Window getView() {
        return view;
    }

    public Template getTemplate(){
        return template;
    }

    public void save(String title){
        var error = isValidateTitle(title);
        if(error == Error.NOERROR){
            template.setTitle(title);
            this.template.save();
            template.reload();
        }else{
            showError(error);
        }
        view.close();
    }

    public void save(String title, int tricountId) {
        var error = isValidateTitle(title);
        if (error == Error.NOERROR) {
            tricountId = tricount.getId();
            template = new Template(title, tricountId);
            template.save();
        } else {
            showError(error);
        }
        view.close();
    }
    public Error validate(String title){
        return  isValidateTitle(title);
    }
    public Error isValidateTitle(String title){
        if(title == null || title.isBlank())
            return new Error("title required", Template.Fields.Title);
        if(!Pattern.matches("[a-zA-Z0-9 !@#$%^&*)(\\s]{3,}",title))
            return new Error("minimum 3 chars",Template.Fields.Title);
        if(templateAlreadyExists(title))
            return new Error("this title already exists", Template.Fields.Title);
        if(templateEndsWithSpace(title))
            return new Error("Title cant end with space", Template.Fields.Title);
        if(templateStartsWithSpace(title))
            return new Error("title cant start with space", Template.Fields.Title);


        return Error.NOERROR;
    }
    public boolean templateAlreadyExists(String templateName){
        var listOfAllTemplates = tricount.getTemplates();
        for(int i = 0; i < listOfAllTemplates.size(); ++i){
            var existingTemp = listOfAllTemplates.get(i).getTitle();
            if(templateName.equalsIgnoreCase(existingTemp) && isNew)
                return true;
        }
        return false;
    }
    public static boolean templateEndsWithSpace(String title){
        return title.endsWith(" ");
    }
    public static boolean templateStartsWithSpace(String title){
        return title.startsWith(" ");
    }
}
