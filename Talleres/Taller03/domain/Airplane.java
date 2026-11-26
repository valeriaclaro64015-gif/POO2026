package domain;

public class Airplane extends TransportService {

    private double baseFare;
    private double pricePerKg;
    private double luggageWeight;

    public Airplane(String id, double baseFare, double pricePerKg, double luggageWeight) {
        super(id);
        setBaseFare(baseFare);
        setPricePerKg(pricePerKg);
        setLuggageWeight(luggageWeight);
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

    public double getPricePerKg() {
        return pricePerKg;
    }

    public void setPricePerKg(double pricePerKg) {
        if (pricePerKg < 0) {
            throw new IllegalArgumentException("El valor por kilogramo no puede ser negativo.");
        }
        this.pricePerKg = pricePerKg;
    }

    public double getLuggageWeight() {
        return luggageWeight;
    }

    public void setLuggageWeight(double luggageWeight) {
        if (luggageWeight < 0) {
            throw new IllegalArgumentException("El peso del equipaje no puede ser negativo.");
        }
        this.luggageWeight = luggageWeight;
    }

    @Override
    public double calculateFare() {
        return baseFare + pricePerKg * luggageWeight;
    }

   @Override
    public String toString() {
    return super.toString()
            + " | Tarifa base: " + baseFare
            + " | Valor por kg: " + pricePerKg
            + " | Equipaje (kg): " + luggageWeight
            + " | Tarifa: " + calculateFare();
    }
}
