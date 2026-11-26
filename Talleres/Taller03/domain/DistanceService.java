package domain;

public abstract class DistanceService extends TransportService {

    protected double pricePerKm;
    protected double kilometers;

    public DistanceService(String id, double pricePerKm, double kilometers) {
        super(id);
        setPricePerKm(pricePerKm);
        setKilometers(kilometers);
    }

    public double getPricePerKm() {
        return pricePerKm;
    }

    public void setPricePerKm(double pricePerKm) {
        if (pricePerKm < 0) {
            throw new IllegalArgumentException("El valor por kilómetro no puede ser negativo.");
        }
        this.pricePerKm = pricePerKm;
    }

    public double getKilometers() {
        return kilometers;
    }

    public void setKilometers(double kilometers) {
        if (kilometers < 0) {
            throw new IllegalArgumentException("Los kilómetros no pueden ser negativos.");
        }
        this.kilometers = kilometers;
    }


   @Override
    public String toString() {
    return super.toString()
            + " | Valor por km: " + pricePerKm
            + " | Kilómetros: " + kilometers;
         
     }

   
}
