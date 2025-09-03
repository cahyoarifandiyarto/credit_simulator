package id.co.bcadigital.service;

import id.co.bcadigital.config.LoanConfiguration;

public class MotorCycleLoanCalculatorServiceImpl extends AbstractLoanCalculatorService {

    @Override
    protected double getBaseAnnualInterestRate() {
        return LoanConfiguration.InterestRates.MOTORCYCLE_BASE_ANNUAL_INTEREST;
    }

}
