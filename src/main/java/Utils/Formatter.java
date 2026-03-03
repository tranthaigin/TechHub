package util;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Formatter {
    private static final DecimalFormat moneyFormat = new DecimalFormat("#,###");

    public static String formatMoney(double value) {
        return moneyFormat.format(value) + " đ";
    }

    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    public static String formatDate(Date date) {
        if(date == null) return "";
        return dateFormat.format(date);
    }
}
