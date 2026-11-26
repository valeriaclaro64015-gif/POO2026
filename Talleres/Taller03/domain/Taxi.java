package domain;

public class Taxi extends BaseFareDistanceService {

    public Taxi(String id, double baseFare, double pricePerKm, double kilometers) {
        super(id, baseFare, pricePerKm, kilometers);
    }

    @Override
    public double calculateFare() {
        return baseFare + pricePerKm * kilometers;
    }

   @Override
   public String toString() {
    return super.toString() + " | Tarifa: " + calculateFare();
     }
}
