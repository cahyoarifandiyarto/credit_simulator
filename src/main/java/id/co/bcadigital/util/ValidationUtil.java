package id.co.bcadigital.util;

import id.co.bcadigital.config.LoanConfiguration;
import id.co.bcadigital.model.VehicleCondition;

import java.time.Year;

public final class ValidationUtil {

    private ValidationUtil() {}

    public static boolean isValidMenuSelection(String input, int minOption, int maxOption) {
        try {
            int selection = Integer.parseInt(input);
            return selection >= minOption && selection <= maxOption;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isValidVehicleYear(String input) {
        if (input == null || !input.matches("\\d{" + LoanConfiguration.ValidationLimits.VEHICLE_YEAR_DIGITS + "}")) {
            return false;
        }
        try {
            Integer.parseInt(input);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isVehicleYearValidForCondition(int vehicleYear, VehicleCondition condition) {
        int currentYear = Year.now().getValue();
        if (condition == VehicleCondition.BARU) {
            return vehicleYear >= currentYear - LoanConfiguration.ValidationLimits.NEW_VEHICLE_MIN_YEAR_OFFSET;
        }
        return true;
    }

    public static boolean isValidLoanAmount(String input) {
        try {
            long amount = Long.parseLong(input);
            return amount > LoanConfiguration.LoanLimits.MIN_LOAN_AMOUNT && 
                   amount < LoanConfiguration.LoanLimits.MAX_LOAN_AMOUNT;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isValidTenorYears(String input) {
        try {
            int tenor = Integer.parseInt(input);
            return tenor >= LoanConfiguration.LoanLimits.MIN_TENOR_YEARS && 
                   tenor <= LoanConfiguration.LoanLimits.MAX_TENOR_YEARS;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isValidDownPayment(long downPayment, long loanAmount, VehicleCondition condition) {
        double requiredPercentage = (condition == VehicleCondition.BEKAS) ? 
            LoanConfiguration.DownPaymentPercentages.USED_VEHICLE : 
            LoanConfiguration.DownPaymentPercentages.NEW_VEHICLE;
        
        long minDownPayment = (long) Math.ceil(loanAmount * requiredPercentage);
        return downPayment >= minDownPayment;
    }

    public static long calculateMinDownPayment(long loanAmount, VehicleCondition condition) {
        double requiredPercentage = (condition == VehicleCondition.BEKAS) ? 
            LoanConfiguration.DownPaymentPercentages.USED_VEHICLE : 
            LoanConfiguration.DownPaymentPercentages.NEW_VEHICLE;
        
        return (long) Math.ceil(loanAmount * requiredPercentage);
    }

    public static int getDownPaymentPercentage(VehicleCondition condition) {
        double percentage = (condition == VehicleCondition.BEKAS) ? 
            LoanConfiguration.DownPaymentPercentages.USED_VEHICLE : 
            LoanConfiguration.DownPaymentPercentages.NEW_VEHICLE;
        
        return (int) (percentage * 100);
    }
}