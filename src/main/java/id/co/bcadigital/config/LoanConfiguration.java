package id.co.bcadigital.config;

public final class LoanConfiguration {
    
    public static final class InterestRates {
        public static final double CAR_BASE_ANNUAL_INTEREST = 8.0;
        public static final double MOTORCYCLE_BASE_ANNUAL_INTEREST = 9.0;
        public static final double EVEN_YEAR_INCREMENT = 0.1;
        public static final double ODD_YEAR_INCREMENT = 0.5;
        
        private InterestRates() {}
    }
    
    public static final class DownPaymentPercentages {
        public static final double NEW_VEHICLE = 0.35;
        public static final double USED_VEHICLE = 0.25;
        
        private DownPaymentPercentages() {}
    }
    
    public static final class LoanLimits {
        public static final long MIN_LOAN_AMOUNT = 1L;
        public static final long MAX_LOAN_AMOUNT = 1_000_000_000L;
        public static final int MIN_TENOR_YEARS = 1;
        public static final int MAX_TENOR_YEARS = 6;
        public static final double PRECISION_THRESHOLD = 0.0001;
        
        private LoanLimits() {}
    }
    
    public static final class ValidationLimits {
        public static final int VEHICLE_YEAR_DIGITS = 4;
        public static final int NEW_VEHICLE_MIN_YEAR_OFFSET = 1;
        
        private ValidationLimits() {}
    }
    
    private LoanConfiguration() {}
}