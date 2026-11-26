package domain;

public class Boat extends BaseFareDistanceService {

    private double boardingFee;

    public Boat(String id, double baseFare, double pricePerKm, double kilometers, double boardingFee) {
        super(id, baseFare, pricePerKm, kilometers);
        setBoardingFee(boardingFee);
    }

    public double getBoardingFee() {
        return boardingFee;
    }

    public void setBoardingFee(double boardingFee) {
        if (boardingFee < 0) {
            throw new IllegalArgumentException("El cargo de embarque no puede ser negativo.");
        }
        this.boardingFee = boardingFee;
    }

    @Override
    public double calculateFare() {
        return baseFare + pricePerKm * kilometers + boardingFee;
    }

    @Override
    public String toString() {
    return super.toString()
            + " | Cargo de embarque: " + boardingFee
            + " | Tarifa: " + calculateFare();
    }
}
