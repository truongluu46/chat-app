package com.be.chat_app.utility;

import java.util.regex.Pattern;

public class PasswordValidator {
    public static final String PASSWORD_PATTERN = "^(?=.*[0-9])" + "(?=.*[a-z])" + "(?=.*[A-Z])" + "(?=.*[@#$%^&+=])" + "(?=\\S+$).{8,}$";

    public static final Pattern pattern = Pattern.compile(PASSWORD_PATTERN);

    public static boolean isValid(String password) {
        if(password == null){
            return false;
        }

        return pattern.matcher(password).matches();
    }
}
