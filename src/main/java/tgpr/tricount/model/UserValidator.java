package tgpr.tricount.model;

import tgpr.framework.Error;
import tgpr.framework.ErrorList;
import tgpr.framework.Tools;

import java.util.List;
import java.util.regex.Pattern;

public abstract class UserValidator{

    public static Error isValidMail(String mail) {
        if (mail == null || mail.isBlank())
            return new Error("Email required", User.Fields.Mail);

        if (!Pattern.matches("^[A-Za-z0-9+_.-]+@[^.].*\\.[a-z]+$", mail))
            return new Error("Invalid email", User.Fields.Mail);

        return Error.NOERROR;
    }

    public static Error emailAlreadyExist(String mail){
        var user = User.getByMail(mail);
        if(user != null){
            return new Error("This mail already exist !", User.Fields.Mail);
        }
        return Error.NOERROR;
    }
    public static Error isValidFullName(String fullName){
        if(fullName == null || fullName.isBlank())
            return new Error("Full Name required", User.Fields.FullName);
        if(fullName.length()<3)
            return new Error("minimum 3 characters", User.Fields.FullName);
        if(!Pattern.matches("^[\\p{L}\\s-]+$", fullName))
            return new Error("Invalid name", User.Fields.FullName);
        return Error.NOERROR;
    }
    public static Error fullNameAlreadyExist(String fullName){
        var user = User.getByFullName(fullName);
        if(user != null){
            return new Error("This FullName already exist !", User.Fields.FullName);
        }
        return Error.NOERROR;
    }
    public static Error isValidIban(String iban){
        if(iban == null || iban.isBlank())
            return Error.NOERROR;
        if(!Pattern.matches("^[A-Za-z]{2}\\d{14}$", iban))
            return new Error("Invalid Iban", User.Fields.Iban);
        return Error.NOERROR;
    }
    public static Error isValidPassword(String password){
        if(password == null || password.isBlank())
            return new Error("Password required", User.Fields.Password);
        if(!eightCharMin(password))
            return new Error("Password required 8 caracters", User.Fields.Password);
        if(!containsOneDigit(password))
            return new Error("Password required a digital caracter", User.Fields.Password);
        if(!containsSpecialChar(password))
            return new Error("Password required a special caracter", User.Fields.Password);
        if(!containsCapitalLetter(password))
            return  new Error("Password required a capital caracter", User.Fields.Password);
        if(!Pattern.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.*[^a-zA-Z0-9])(?=.*\\d).{8,}$", password))           //min 8 caractères
            return new Error("Invalid Password", User.Fields.Password);


        return Error.NOERROR;
    }
    public static Error isValidPasswordConfirm(String password, String passwordConfirm){
        if(passwordConfirm == null || passwordConfirm.isBlank())
            return new Error("Confirm Password required", User.Fields.ConfirmPassword);
        if(!(password.compareTo(passwordConfirm)==0))
            return new Error("is not the same as password", User.Fields.ConfirmPassword);
        return Error.NOERROR;
    }
    public static List<Error> validate(User user){
        var errors = new ErrorList();
        errors.add(isValidMail(user.getMail()));
        errors.add(isValidFullName(user.getFullName()));
        errors.add(isValidIban(user.getIban()));
        return errors;
    }

    private static boolean eightCharMin(String txt){
        return txt.length()>=8;
    }
    private static boolean containsSpecialChar(String txt){
        String special = "&|@\"#'(§!{})°^$*'%µ£=+,;.:/~";
        for (char spe : txt.toCharArray()){
            if (special.indexOf(spe) != -1){
                return true;
            }

        }
        return false;
    }

    private static boolean containsCapitalLetter(String txt){
        for (int i = 0 ; i < txt.length() ; ++i){

            int c = txt.charAt(i);
            int A = 'A';
            int Z = 'Z';

            if (c >= A && c <= Z)
                return true;
        }
        return false;
    }
    private static boolean containsOneDigit(String txt){
        String digits = "0123456789";
        for (char c : digits.toCharArray()){
            if (txt.indexOf(c) != -1)
                return true;
        }
        return false;
    }

}
