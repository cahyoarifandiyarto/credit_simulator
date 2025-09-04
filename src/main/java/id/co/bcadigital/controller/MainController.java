package id.co.bcadigital.controller;

import id.co.bcadigital.factory.LoanCalculatorFactory;
import id.co.bcadigital.model.PaymentInfo;
import id.co.bcadigital.model.Sheet;
import id.co.bcadigital.model.VehicleLoanSimulation;
import id.co.bcadigital.model.VehicleType;
import id.co.bcadigital.service.ApiService;
import id.co.bcadigital.service.LoanCalculatorService;
import id.co.bcadigital.service.SheetService;
import id.co.bcadigital.util.CurrencyFormatter;
import id.co.bcadigital.view.ConsoleView;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class MainController {

    private final ConsoleView consoleView;
    private final SheetService sheetService;
    private final ApiService apiService;

    public MainController(Scanner scanner) {
        this(new ConsoleView(scanner), new SheetService(), new ApiService());
    }
    
    public MainController(ConsoleView consoleView, SheetService sheetService, ApiService apiService) {
        this.consoleView = consoleView;
        this.sheetService = sheetService;
        this.apiService = apiService;
    }

    public void run() {
        while (true) {
            int selected = consoleView.showMenuAndGetSelection();
            switch (selected) {
                case 1 -> handleSimulation();
                case 2 -> handleSheetList();
                case 3 -> handleLoadExisting();
                case 4 -> {
                    System.out.println("Terima kasih.");
                    return;
                }
                default -> System.out.println("Input tidak valid. Masukkan angka 1, 2, 3 atau 4.");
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
        } catch (IllegalStateException e) {
            System.out.println("Input tidak tersedia. Program dihentikan.");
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

    private void handleLoadExisting() {
        try {
            System.out.println("Memuat data existing...");
            
            Optional<VehicleLoanSimulation> simulationOpt = apiService.loadExistingSimulation();
            
            if (simulationOpt.isPresent()) {
                VehicleLoanSimulation simulation = simulationOpt.get();
                System.out.println("Data berhasil dimuat dari API");
                
                List<PaymentInfo> paymentInfos = calculateLoanPayments(simulation);
                Sheet sheet = new Sheet(simulation, paymentInfos);
                sheetService.put(sheet);
                displayPaymentSchedule(paymentInfos);
            } else {
                System.out.println("Tidak ada data yang ditemukan dari API");
            }
            
        } catch (ApiService.ApiException e) {
            System.out.println("Terjadi kesalahan saat memuat data dari API: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Data dari API tidak valid: " + e.getMessage());
        } catch (IllegalStateException e) {
            System.out.println("Input tidak tersedia. Program dihentikan.");
        } catch (Exception e) {
            System.out.println("Terjadi kesalahan tidak terduga: " + e.getMessage());
        }
    }

}
