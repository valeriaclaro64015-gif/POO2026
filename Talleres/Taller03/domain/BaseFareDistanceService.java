package domain;

public abstract class BaseFareDistanceService extends DistanceService {

    protected double baseFare;

    public BaseFareDistanceService(String id, double baseFare, double pricePerKm, double kilometers) {
        super(id, pricePerKm, kilometers);
        setBaseFare(baseFare);
    }

    public double getBaseFare() {
        return baseFare;
    }

    public void setBaseFare(double baseFare) {
        if (baseFare < 0) {
            throw new IllegalArgumentException("La tarifa base no puede ser negativa.");
        }
        this.baseFare = baseFare;
    }
    @Override
    public String toString() {
    return super.toString() + " | Tarifa base: " + baseFare;
  }

   
}
