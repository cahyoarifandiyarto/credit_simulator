package id.co.bcadigital.util;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public final class CurrencyFormatter {

    private static final DecimalFormat CURRENCY_FORMAT;
    
    static {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);
        symbols.setGroupingSeparator(',');
        symbols.setDecimalSeparator('.');
        CURRENCY_FORMAT = new DecimalFormat("#,##0.00", symbols);
    }

    private CurrencyFormatter() {}

    public static String format(double amount) {
        return CURRENCY_FORMAT.format(amount);
    }

    public static String formatInterestRate(double rate) {
        if (rate == Math.floor(rate)) {
            return String.format("%.0f", rate) + "%";
        } else {
            return String.format(Locale.US, "%.1f", rate) + "%";
        }
    }

    public static String formatPaymentInfo(int year, double monthlyPayment, double interestRate) {
        return String.format("Tahun %d : Rp. %s/bln , Suku Bunga : %s", 
            year, 
            format(monthlyPayment), 
            formatInterestRate(interestRate)
        );
    }
}