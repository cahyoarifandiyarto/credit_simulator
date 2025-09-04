package id.co.bcadigital.util;

import id.co.bcadigital.model.VehicleCondition;
import id.co.bcadigital.model.VehicleLoanSimulation;
import id.co.bcadigital.model.VehicleType;

public class JsonParser {
    
    public static VehicleLoanSimulation parseVehicleLoanSimulation(String jsonResponse) {
        if (jsonResponse == null || jsonResponse.trim().isEmpty()) {
            throw new IllegalArgumentException("JSON response cannot be null or empty");
        }
        
        try {
            String vehicleTypeStr = extractJsonValue(jsonResponse, "vehicleType");
            String vehicleConditionStr = extractJsonValue(jsonResponse, "vehicleCondition");
            String vehicleYearsStr = extractJsonValue(jsonResponse, "vehicleYear");
            String loanAmountStr = extractJsonValue(jsonResponse, "totalLoanAmount");
            String tenorYearsStr = extractJsonValue(jsonResponse, "loanTenure");
            String downPaymentAmountStr = extractJsonValue(jsonResponse, "downPayment");
            
            validateRequiredFields(vehicleTypeStr, vehicleConditionStr, vehicleYearsStr, 
                                 loanAmountStr, tenorYearsStr, downPaymentAmountStr);
            
            VehicleType vehicleType = VehicleType.fromString(vehicleTypeStr);
            VehicleCondition vehicleCondition = VehicleCondition.fromString(vehicleConditionStr);
            
            if (vehicleType == null) {
                throw new IllegalArgumentException("Invalid vehicle type: " + vehicleTypeStr);
            }
            if (vehicleCondition == null) {
                throw new IllegalArgumentException("Invalid vehicle condition: " + vehicleConditionStr);
            }
            
            int vehicleYear = parseIntegerField(vehicleYearsStr, "vehicleYear");
            long loanAmount = parseLongField(loanAmountStr, "totalLoanAmount");
            int tenorYears = parseIntegerField(tenorYearsStr, "loanTenure");
            long downPaymentAmount = parseLongField(downPaymentAmountStr, "downPayment");
            
            validateBusinessRules(vehicleYear, loanAmount, tenorYears, downPaymentAmount);
            
            return new VehicleLoanSimulation(vehicleType, vehicleCondition, vehicleYear, 
                                           loanAmount, tenorYears, downPaymentAmount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format in JSON: " + e.getMessage(), e);
        } catch (Exception e) {
            throw new IllegalArgumentException("Error parsing JSON: " + e.getMessage(), e);
        }
    }
    
    private static void validateRequiredFields(String... fields) {
        for (int i = 0; i < fields.length; i++) {
            if (fields[i] == null || fields[i].trim().isEmpty()) {
                String[] fieldNames = {"vehicleType", "vehicleCondition", "vehicleYear", 
                                     "totalLoanAmount", "loanTenure", "downPayment"};
                throw new IllegalArgumentException("Required field missing: " + fieldNames[i]);
            }
        }
    }
    
    private static int parseIntegerField(String value, String fieldName) {
        try {
            int result = Integer.parseInt(value.trim());
            if (result < 0) {
                throw new IllegalArgumentException(fieldName + " cannot be negative: " + result);
            }
            return result;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid integer value for " + fieldName + ": " + value);
        }
    }
    
    private static long parseLongField(String value, String fieldName) {
        try {
            long result = Long.parseLong(value.trim());
            if (result < 0) {
                throw new IllegalArgumentException(fieldName + " cannot be negative: " + result);
            }
            return result;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid long value for " + fieldName + ": " + value);
        }
    }
    
    
    private static void validateBusinessRules(int vehicleYear, long loanAmount, 
                                            int tenorYears, long downPaymentAmount) {
        int currentYear = java.time.Year.now().getValue();
        if (vehicleYear < currentYear - 50) {
            throw new IllegalArgumentException("Vehicle year cannot be older than 50 years: " + vehicleYear);
        }
        if (tenorYears > 30) {
            throw new IllegalArgumentException("Tenor years cannot exceed 30: " + tenorYears);
        }
        if (loanAmount <= downPaymentAmount) {
            throw new IllegalArgumentException("Loan amount must be greater than down payment");
        }
        if (loanAmount > 10_000_000_000L) {
            throw new IllegalArgumentException("Loan amount too large: " + loanAmount);
        }
    }
    
    public static String extractJsonValue(String json, String key) {
        if (json == null || key == null) {
            return "";
        }
        
        String searchKey = "\"" + key + "\"";
        int keyIndex = json.indexOf(searchKey);
        if (keyIndex == -1) {
            return "";
        }
        
        int colonIndex = json.indexOf(":", keyIndex);
        if (colonIndex == -1) {
            return "";
        }
        
        int startIndex = colonIndex + 1;
        while (startIndex < json.length() && isWhitespace(json.charAt(startIndex))) {
            startIndex++;
        }
        
        if (startIndex >= json.length()) {
            return "";
        }
        
        char startChar = json.charAt(startIndex);
        int endIndex;
        
        if (startChar == '"') {
            startIndex++;
            endIndex = json.indexOf('"', startIndex);
            if (endIndex == -1) {
                return "";
            }
        } else {
            endIndex = startIndex;
            while (endIndex < json.length() && 
                   !isJsonValueTerminator(json.charAt(endIndex))) {
                endIndex++;
            }
        }
        
        if (endIndex <= startIndex) {
            return "";
        }
        
        return json.substring(startIndex, endIndex).trim();
    }
    
    private static boolean isWhitespace(char c) {
        return c == ' ' || c == '\t' || c == '\n' || c == '\r';
    }
    
    private static boolean isJsonValueTerminator(char c) {
        return c == ',' || c == '}' || c == ']' || c == '\n' || c == ' ' || c == '\t' || c == '\r';
    }
}