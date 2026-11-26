package domain;

public class Bus extends TransportService {

    private double pricePerPassenger;
    private int passengerCount;

    public Bus(String id, double pricePerPassenger, int passengerCount) {
        super(id);
        setPricePerPassenger(pricePerPassenger);
        setPassengerCount(passengerCount);
    }

    public double getPricePerPassenger() {
        return pricePerPassenger;
    }

    public void setPricePerPassenger(double pricePerPassenger) {
        if (pricePerPassenger < 0) {
            throw new IllegalArgumentException("El valor por pasajero no puede ser negativo.");
        }
        this.pricePerPassenger = pricePerPassenger;
    }

    public int getPassengerCount() {
        return passengerCount;
    }

    public void setPassengerCount(int passengerCount) {
        if (passengerCount <= 0) {
            throw new IllegalArgumentException("El número de pasajeros debe ser mayor que cero.");
        }
        this.passengerCount = passengerCount;
    }

    @Override
    public double calculateFare() {
        return pricePerPassenger * passengerCount;
    }

   @Override
    public String toString() {
    return super.toString()
            + " | Valor por pasajero: " + pricePerPassenger
            + " | Pasajeros: " + passengerCount
            + " | Tarifa: " + calculateFare();
    }
}
