package tgpr.tricount.model;

import tgpr.framework.Error;
import tgpr.framework.ErrorList;
import java.util.regex.Pattern;

public abstract class UserValidator {

    public static Error isValidMail(String mail){
        if (mail == null || mail.isBlank())
            return new Error("email required");
        if (!Pattern.matches("^[A-Za-z0-9+_.-]+@(.+)$", mail))
            return new Error("email no valid");
        return Error.NOERROR;
    }
}
