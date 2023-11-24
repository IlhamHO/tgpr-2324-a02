package tgpr.tricount.controller;

import com.googlecode.lanterna.gui2.Window;
import tgpr.framework.Controller;
import tgpr.framework.ErrorList;
import tgpr.framework.Tools;
import tgpr.tricount.model.Security;
import tgpr.tricount.model.User;
import tgpr.tricount.view.ChangePasswordView;

public class ChangePasswordController extends Controller{
    public enum Fields{ OldPassword, Password, PasswordConfirm}
    private final User user = Security.getLoggedUser();
    public User getUser(){ return user; }
    public void save(String hashedPwd){
        User user = this.user;
        user.setHashedPassword(hashedPwd);
        user.save();
    }
    public ErrorList validate(String oldPwd, String newPwd, String confPwd){
        //Vars
        String userPwdHash = user.getHashedPassword();
        String oldPwdHash = Tools.hash(oldPwd);
        String newPwdHash = Tools.hash(newPwd);
        var errors = new ErrorList();

        /* Old password */
        if (oldPwd==null){
            errors.add("password required", Fields.OldPassword);
        } else {

            if (!oldPwdHash.equals(userPwdHash))
                errors.add("incorrect password", Fields.OldPassword);
        }

        /* New password */
        if (newPwd==null){
            errors.add("password required", Fields.Password);
        } else {
            validatePassword(errors,newPwd,Fields.Password);
        }

        /* New password confirmation */
        //New password ok ?
        if (!errors.hasErrors(Fields.Password)){
            if (confPwd==null){
                errors.add("password required", Fields.PasswordConfirm);
            } else {
                validatePassword(errors,confPwd,Fields.PasswordConfirm);
                if (!errors.hasErrors(Fields.PasswordConfirm) && !confPwd.equals(newPwd))
                    errors.add("wrong confirmation",Fields.PasswordConfirm);
            }
        }

        return errors;
    }
    private void validatePassword(ErrorList errors, String pwd, Fields errorField){
        //Vars
        String pwdHash = Tools.hash(pwd);
        String userPwdHash = Security.getLoggedUser().getHashedPassword();

        //If null
        if (pwd==null){
            errors.add("password required", errorField);
            //If not null
        } else {
            //If length more or equal to 8
            if (eightCharMin(pwd)){
                //Contains a digit ?
                if (containsOneDigit(pwd)){
                    //Contais a special character ?
                    if (containsSpecialChar(pwd)){
                        //Contains an upper letter ?
                        if (containsCapitalLetter(pwd)){
                            //Different from actual password ?
                            if (pwdHash.equals(userPwdHash))
                                errors.add("must be different", errorField);
                        } else {
                            errors.add("missing capital letter", errorField);
                        }
                    } else {
                        errors.add("missing a special char", errorField);
                    }
                } else {
                    errors.add("missing a digit", errorField);
                }

            } else {
                errors.add("minimum 8 chars", errorField);
            }
        }
    }
    public Window getView(){
        return new ChangePasswordView(this);
    }
    private boolean containsOneDigit(String txt){
        String digits = "0123456789";
        for (char c : digits.toCharArray()){
            if (txt.indexOf(c) != -1)
                return true;
        }
        return false;
    }
    private boolean eightCharMin(String txt){
        return txt.length()>=8;
    }
    private boolean containsSpecialChar(String txt){
        String special = "&|@\"#'(§!{})°^$*'%µ£=+,;.:/~";
        for (char spe : txt.toCharArray()){
            if (special.indexOf(spe) != -1){
                return true;
            }

        }
        return false;
    }
    private boolean containsCapitalLetter(String txt){
        for (int i = 0 ; i < txt.length() ; ++i){

            int c = txt.charAt(i);
            int A = 'A';
            int Z = 'Z';

            if (c >= A && c <= Z)
                return true;
        }
        return false;
    }
}