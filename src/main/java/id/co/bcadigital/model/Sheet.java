package id.co.bcadigital.model;

import java.util.List;

public class Sheet {

    private final VehicleLoanSimulation vehicleLoanSimulation;
    private final List<PaymentInfo> paymentInfos;

    public Sheet(VehicleLoanSimulation vehicleLoanSimulation, List<PaymentInfo> paymentInfos) {
        this.vehicleLoanSimulation = vehicleLoanSimulation;
        this.paymentInfos = paymentInfos;
    }

    public VehicleLoanSimulation getVehicleLoanSimulation() {
        return vehicleLoanSimulation;
    }

    public List<PaymentInfo> getPaymentInfos() {
        return paymentInfos;
    }

    @Override
    public String toString() {
        return "Sheet{" +
                "vehicleLoanSimulation=" + vehicleLoanSimulation +
                ", paymentInfos=" + paymentInfos +
                '}';
    }

}
