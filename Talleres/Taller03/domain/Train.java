package domain;

public class Train extends DistanceService {

    private double railServiceFee;

    public Train(String id, double pricePerKm, double kilometers, double railServiceFee) {
        super(id, pricePerKm, kilometers);
        setRailServiceFee(railServiceFee);
    }

    public double getRailServiceFee() {
        return railServiceFee;
    }

    public void setRailServiceFee(double railServiceFee) {
        if (railServiceFee < 0) {
            throw new IllegalArgumentException("El cargo del servicio ferroviario no puede ser negativo.");
        }
        this.railServiceFee = railServiceFee;
    }

    @Override
    public double calculateFare() {
        return pricePerKm * kilometers + railServiceFee;
    }

   @Override
    public String toString() {
    return super.toString()
            + " | Cargo ferroviario: " + railServiceFee
            + " | Tarifa: " + calculateFare();
         
     }
}
