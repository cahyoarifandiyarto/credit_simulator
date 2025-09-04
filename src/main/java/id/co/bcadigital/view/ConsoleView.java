package id.co.bcadigital.view;

import id.co.bcadigital.model.VehicleCondition;
import id.co.bcadigital.model.VehicleType;
import id.co.bcadigital.util.ValidationUtil;

import java.util.Scanner;

public class ConsoleView {

    private final Scanner scanner;

    public ConsoleView(Scanner scanner) {
        this.scanner = scanner;
    }

    public int showMenuAndGetSelection() {
        System.out.println("===== MENU =====");
        System.out.println("1. Simulasi kredit kendaraan");
        System.out.println("2. Daftar sheet");
        System.out.println("3. Muat yang sudah ada");
        System.out.println("4. Keluar");
        System.out.print("Pilih menu: ");
        if (!scanner.hasNextLine()) {
            return -1;
        }
        String line = getNextLine();
        
        if (ValidationUtil.isValidMenuSelection(line, 1, 4)) {
            return Integer.parseInt(line);
        }
        return -1;
    }

    private String getNextLine() {
        if (!scanner.hasNextLine()) {
            throw new IllegalStateException("No more input available");
        }
        return scanner.nextLine();
    }

    public VehicleType promptVehicleType() {
        while (true) {
            System.out.print("1. Jenis kendaraan (motor / mobil): ");
            VehicleType vehicleType = VehicleType.fromString(getNextLine());
            if (vehicleType != null) return vehicleType;
            System.out.println("Jenis kendaraan tidak ditemukan. Coba lagi.");
        }
    }

    public VehicleCondition promptVehicleCondition() {
        while (true) {
            System.out.print("2. Kondisi kendaraan (bekas / baru): ");
            VehicleCondition vehicleCondition = VehicleCondition.fromString(getNextLine());
            if (vehicleCondition != null) return vehicleCondition;
            System.out.println("Kondisi kendaraan tidak ditemukan. Coba lagi.");
        }
    }

    public int promptVehicleYears(VehicleCondition vehicleCondition) {
        while (true) {
            System.out.print("3. Tahun kendaraan: ");
            String vehicleYearsStr = getNextLine();
            
            if (!ValidationUtil.isValidVehicleYear(vehicleYearsStr)) {
                System.out.println("Input tidak valid. Masukkan 4 digit numerik, contoh: 2025.");
                continue;
            }
            
            int vehicleYears = Integer.parseInt(vehicleYearsStr);
            if (!ValidationUtil.isVehicleYearValidForCondition(vehicleYears, vehicleCondition)) {
                System.out.println("Tahun kendaraan tidak sesuai dengan kondisi kendaraan yang dipilih.");
                continue;
            }
            return vehicleYears;
        }
    }

    public long promptLoanAmount() {
        while (true) {
            System.out.print("4. Jumlah pinjaman: ");
            String loanAmountStr = getNextLine();
            
            if (!ValidationUtil.isValidLoanAmount(loanAmountStr)) {
                System.out.println("Jumlah pinjaman tidak valid. Masukkan angka antara 1 - 999,999,999.");
                continue;
            }
            
            return Long.parseLong(loanAmountStr);
        }
    }

    public int promptTenorYears() {
        while (true) {
            System.out.print("5. Tenor pinjaman (tahun): ");
            String tenorYearsStr = getNextLine();
            
            if (!ValidationUtil.isValidTenorYears(tenorYearsStr)) {
                System.out.println("Tenor pinjaman tidak valid. Masukkan angka antara 1-6 tahun.");
                continue;
            }
            
            return Integer.parseInt(tenorYearsStr);
        }
    }

    public long promptDownPaymentAmount(long loanAmount, VehicleCondition vehicleCondition, VehicleType vehicleType) {
        long minDownPaymentAmount = ValidationUtil.calculateMinDownPayment(loanAmount, vehicleCondition);
        int requiredPercentage = ValidationUtil.getDownPaymentPercentage(vehicleCondition);
        
        while (true) {
            System.out.print("6. Jumlah uang muka: ");
            String downPaymentAmountStr = getNextLine();
            
            try {
                long downPaymentAmount = Long.parseLong(downPaymentAmountStr);
                
                if (!ValidationUtil.isValidDownPayment(downPaymentAmount, loanAmount, vehicleCondition)) {
                    System.out.println("Jumlah minimal uang muka untuk " + vehicleType.name().toLowerCase() + 
                        " " + vehicleCondition.name().toLowerCase() + " adalah " + requiredPercentage + 
                        "% dari jumlah pinjaman " + loanAmount + " yaitu " + minDownPaymentAmount);
                    continue;
                }
                
                return downPaymentAmount;
            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid. Masukkan angka.");
            }
        }
    }

}
