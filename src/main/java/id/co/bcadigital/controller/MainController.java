package id.co.bcadigital.controller;

import id.co.bcadigital.factory.LoanCalculatorFactory;
import id.co.bcadigital.model.PaymentInfo;
import id.co.bcadigital.model.Sheet;
import id.co.bcadigital.model.VehicleLoanSimulation;
import id.co.bcadigital.model.VehicleType;
import id.co.bcadigital.service.LoanCalculatorService;
import id.co.bcadigital.service.SheetService;
import id.co.bcadigital.util.CurrencyFormatter;
import id.co.bcadigital.view.ConsoleView;

import java.util.List;
import java.util.Scanner;

public class MainController {

    private final ConsoleView consoleView;
    private final SheetService sheetService;

    public MainController(Scanner scanner) {
        this.consoleView = new ConsoleView(scanner);
        this.sheetService = new SheetService();
    }

    public void run() {
        while (true) {
            int selected = consoleView.showMenuAndGetSelection();
            switch (selected) {
                case 1 -> handleSimulation();
                case 2 -> handleSheetList();
                case 3 -> {
                    System.out.println("Terima kasih.");
                    return;
                }
                default -> System.out.println("Input tidak valid. Masukkan angka 1 atau 2.");
            }
        }
    }

    private void handleSimulation() {
        try {
            VehicleLoanSimulation simulation = collectLoanInformation();
            List<PaymentInfo> paymentInfos = calculateLoanPayments(simulation);
            Sheet sheet = new Sheet(simulation, paymentInfos);
            sheetService.put(sheet);
            displayPaymentSchedule(paymentInfos);
        } catch (Exception e) {
            System.out.println("Terjadi kesalahan saat memproses simulasi: " + e.getMessage());
        }
    }
    
    private VehicleLoanSimulation collectLoanInformation() {
        VehicleType vehicleType = consoleView.promptVehicleType();
        var vehicleCondition = consoleView.promptVehicleCondition();
        int vehicleYears = consoleView.promptVehicleYears(vehicleCondition);
        long loanAmount = consoleView.promptLoanAmount();
        int tenorYears = consoleView.promptTenorYears();
        long downPaymentAmount = consoleView.promptDownPaymentAmount(loanAmount, vehicleCondition, vehicleType);

        return new VehicleLoanSimulation(vehicleType, vehicleCondition, vehicleYears, loanAmount, tenorYears, downPaymentAmount);
    }
    
    private List<PaymentInfo> calculateLoanPayments(VehicleLoanSimulation simulation) {
        LoanCalculatorService loanCalculatorService = LoanCalculatorFactory.create(simulation.getVehicleType());
        return loanCalculatorService.simulate(simulation);
    }
    
    private void displayPaymentSchedule(List<PaymentInfo> paymentInfos) {
        for (PaymentInfo paymentInfo : paymentInfos) {
            System.out.println(CurrencyFormatter.formatPaymentInfo(
                paymentInfo.getYear(), 
                paymentInfo.getMonthlyPayment(), 
                paymentInfo.getAnnualInterestRate()
            ));
        }
    }

    private void handleSheetList() {
        sheetService.printAll();
    }

}
