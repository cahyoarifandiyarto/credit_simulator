package id.co.bcadigital.service;

import id.co.bcadigital.config.LoanConfiguration;

public class CarLoanCalculatorServiceImpl extends AbstractLoanCalculatorService {

    @Override
    protected double getBaseAnnualInterestRate() {
        return LoanConfiguration.InterestRates.CAR_BASE_ANNUAL_INTEREST;
    }

}
