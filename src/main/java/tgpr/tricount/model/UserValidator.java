package tgpr.tricount.model;

import tgpr.framework.Error;
import tgpr.framework.Tools;

import java.util.regex.Pattern;

public abstract class UserValidator{

    public static Error isValidMail(String mail){
        if (mail == null || mail.isBlank())
            return new Error("email required", User.Fields.Mail);
        if (!Pattern.matches("^[A-Za-z0-9+_.-]+@(.+)$", mail))
            return new Error("email no valid");
        return Error.NOERROR;
    }
    public static Error isValidFullName(String fullName){
        if(fullName == null || fullName.isBlank())
            return new Error("Full Name required", User.Fields.FullName);
        if(fullName.length()<=3)
            return new Error("minimum 3 characters", User.Fields.FullName);
        if(!Pattern.matches("^[\\p{L}\\s-]+$", fullName))
            return new Error("Invalid name");
        return Error.NOERROR;
    }
    public static Error isValidIban(String iban){
        if(iban == null)
            return Error.NOERROR;
        else if(!Pattern.matches("^[A-Za-z]{2}\\d{14}$", iban))
            return new Error("Invalid Iban");
        return Error.NOERROR;
    }
    public static Error isValidPassword(String password){
        if(password == null || password.isBlank())
            return new Error("Password required", User.Fields.Password);
        if(!Pattern.matches("^.{8,}$", password))              //min 8 caractères, min une majuscule, min un chiffre et min un caractère dans @, #, $, %, ^, &, +, =, !
            return new Error("Invalid Password");
        return Error.NOERROR;
    }
    public static Error isValidPasswordConfirm(String password, String passwordConfirm){
        if(passwordConfirm == null || passwordConfirm.isBlank())
            return new Error("Confirm Password required", User.Fields.ConfirmPassword);
        if(!(password.compareTo(passwordConfirm)==0))
            return new Error("is not the same as password");
        return Error.NOERROR;
    }

    public static Error isExistMail(String mail){
        var user = User.getByMail(mail);
        if(user != null){
            return new Error("This mail already exist !", User.Fields.Mail);
        }
        return Error.NOERROR;
    }
}
