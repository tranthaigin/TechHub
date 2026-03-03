package util;

import java.util.regex.Pattern;

public class Validator {

    public static boolean isPhone(String phone) {
        if(phone == null) return false;
        return Pattern.matches("0\\d{9,10}", phone);
    }

    public static boolean isEmail(String email) {
        if(email == null) return false;
        return Pattern.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$", email);
    }

    public static boolean isPassword(String pass) {
        return pass != null && pass.length() >= 6;
    }

    public static boolean isPositiveInteger(String str) {
        try {
            return Integer.parseInt(str) > 0;
        } catch(Exception e) {
            return false;
        }
    }
}
