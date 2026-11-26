package domain;

public abstract class TransportService {

    private String id;

    public TransportService(String id) {
        setId(id);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede estar vacío.");
        }
        this.id = id.trim();
    }

    public abstract double calculateFare();

    @Override
    public String toString() {
        return "ID: " + id + " | Tipo: " + getClass().getSimpleName();
    }
}
