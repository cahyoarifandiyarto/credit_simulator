package id.co.bcadigital.model;

public class PaymentInfo {

    private final int year;
    private final double monthlyPayment;
    private final double annualInterestRate;

    public PaymentInfo(int year, double monthlyPayment, double annualInterestRate) {
        this.year = year;
        this.monthlyPayment = monthlyPayment;
        this.annualInterestRate = annualInterestRate;
    }

    public int getYear() {
        return year;
    }

    public double getMonthlyPayment() {
        return monthlyPayment;
    }

    public double getAnnualInterestRate() {
        return annualInterestRate;
    }

    @Override
    public String toString() {
        return "PaymentInfo{" +
                "year=" + year +
                ", monthlyPayment=" + monthlyPayment +
                ", annualInterestRate=" + annualInterestRate +
                '}';
    }

}
