package id.co.bcadigital.service;

import id.co.bcadigital.config.LoanConfiguration;
import id.co.bcadigital.model.PaymentInfo;
import id.co.bcadigital.model.VehicleLoanSimulation;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractLoanCalculatorService implements LoanCalculatorService {

    protected abstract double getBaseAnnualInterestRate();

    @Override
    public List<PaymentInfo> simulate(VehicleLoanSimulation vehicleLoanSimulation) {
        double baseAnnualInterest = getBaseAnnualInterestRate();
        return calculateLoanPayments(vehicleLoanSimulation, baseAnnualInterest);
    }

    private List<PaymentInfo> calculateLoanPayments(VehicleLoanSimulation vehicleLoanSimulation, double baseAnnualInterest) {
        List<PaymentInfo> result = new ArrayList<>();
        double remainingPrincipal = (double) vehicleLoanSimulation.getLoanAmount() - vehicleLoanSimulation.getDownPaymentAmount();

        for (int year = 1; year <= vehicleLoanSimulation.getTenorYears(); year++) {
            if (year != 1) {
                baseAnnualInterest += (year % 2 == 0) ? 
                    LoanConfiguration.InterestRates.EVEN_YEAR_INCREMENT : 
                    LoanConfiguration.InterestRates.ODD_YEAR_INCREMENT;
            }

            int remainingYears = vehicleLoanSimulation.getTenorYears() - (year - 1);
            double annualRate = baseAnnualInterest / 100.0;
            double yearlyPayment = (remainingPrincipal * (1.0 + annualRate)) / remainingYears;
            double monthlyPayment = yearlyPayment / 12.0;
            double interestForYear = remainingPrincipal * annualRate;
            double principalReductionThisYear = yearlyPayment - interestForYear;
            
            remainingPrincipal -= principalReductionThisYear;
            if (remainingPrincipal < LoanConfiguration.LoanLimits.PRECISION_THRESHOLD) {
                remainingPrincipal = 0.0;
            }

            result.add(new PaymentInfo(year, monthlyPayment, baseAnnualInterest));
        }
        return result;
    }
}