package id.co.bcadigital.model;

public class VehicleLoanSimulation {

    private final VehicleType vehicleType;
    private final VehicleCondition vehicleCondition;
    private final int vehicleYears;
    private final long loanAmount;
    private final int tenorYears;
    private final long downPaymentAmount;

    public VehicleLoanSimulation(VehicleType vehicleType, VehicleCondition vehicleCondition, int vehicleYears, long loanAmount, int tenorYears, long downPaymentAmount) {
        this.vehicleType = vehicleType;
        this.vehicleCondition = vehicleCondition;
        this.vehicleYears = vehicleYears;
        this.loanAmount = loanAmount;
        this.tenorYears = tenorYears;
        this.downPaymentAmount = downPaymentAmount;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public VehicleCondition getVehicleCondition() {
        return vehicleCondition;
    }

    public int getVehicleYears() {
        return vehicleYears;
    }

    public long getLoanAmount() {
        return loanAmount;
    }

    public int getTenorYears() {
        return tenorYears;
    }

    public long getDownPaymentAmount() {
        return downPaymentAmount;
    }

    @Override
    public String toString() {
        return "VehicleLoanSimulation{" +
                "vehicleType=" + vehicleType +
                ", vehicleCondition=" + vehicleCondition +
                ", vehicleYears=" + vehicleYears +
                ", loanAmount=" + loanAmount +
                ", tenorYears=" + tenorYears +
                ", downPaymentAmount=" + downPaymentAmount +
                '}';
    }

}
