package view;

import domain.Airplane;
import domain.Boat;
import domain.Bus;
import domain.Taxi;
import domain.Train;
import domain.TransportService;
import java.util.Scanner;

public class Main {

    private static final int MAX_SERVICES = 100;
    private static final Scanner scanner = new Scanner(System.in);

    private static TransportService[] services = new TransportService[MAX_SERVICES];
    private static int serviceCount = 0;

    public static void main(String[] args) {
        int option;
        do {
            showMenu();
            option = readInt("Seleccione una opción: ");
            switch (option) {
                case 1:
                    createService();
                    break;
                case 2:
                    showAllServices();
                    break;
                case 3:
                    showServiceById();
                    break;
                case 4:
                    showTotalFare();
                    break;
                case 5:
                    System.out.println("Hasta luego.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (option != 5);
    }

    private static void showMenu() {
        System.out.println();
        System.out.println("===== SERVICIOS DE TRANSPORTE =====");
        System.out.println("1. Crear un servicio de transporte");
        System.out.println("2. Mostrar todos los servicios");
        System.out.println("3. Consultar un servicio por id");
        System.out.println("4. Calcular el total de las tarifas");
        System.out.println("5. Salir");
    }

    private static void createService() {
        if (serviceCount == services.length) {
            System.out.println("No hay espacio para más servicios.");
            return;
        }

        System.out.println("Tipo de servicio:");
        System.out.println("1. Taxi");
        System.out.println("2. Bus");
        System.out.println("3. Train");
        System.out.println("4. Airplane");
        System.out.println("5. Boat");
        int type = readInt("Seleccione el tipo: ");
        if (type < 1 || type > 5) {
            System.out.println("Tipo no válido.");
            return;
        }

        String id = readText("Id del servicio: ");
        if (findById(id) != null) {
            System.out.println("Ya existe un servicio con ese id.");
            return;
        }

        try {
            TransportService service;
            switch (type) {
                case 1:
                    service = new Taxi(id,
                            readDouble("Tarifa base: "),
                            readDouble("Valor por kilómetro: "),
                            readDouble("Kilómetros recorridos: "));
                    break;
                case 2:
                    service = new Bus(id,
                            readDouble("Valor por pasajero: "),
                            readInt("Número de pasajeros: "));
                    break;
                case 3:
                    service = new Train(id,
                            readDouble("Valor por kilómetro: "),
                            readDouble("Kilómetros recorridos: "),
                            readDouble("Cargo del servicio ferroviario: "));
                    break;
                case 4:
                    service = new Airplane(id,
                            readDouble("Tarifa base: "),
                            readDouble("Valor por kilogramo de equipaje: "),
                            readDouble("Kilogramos de equipaje: "));
                    break;
                default:
                    service = new Boat(id,
                            readDouble("Tarifa base: "),
                            readDouble("Valor por kilómetro: "),
                            readDouble("Kilómetros recorridos: "),
                            readDouble("Cargo de embarque: "));
                    break;
            }
            services[serviceCount] = service;
            serviceCount++;
            System.out.println("Servicio creado correctamente.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("El servicio no fue creado.");
        }
    }

    private static void showAllServices() {
        if (serviceCount == 0) {
            System.out.println("No hay servicios almacenados.");
            return;
        }
        for (int i = 0; i < serviceCount; i++) {
            System.out.println(services[i]);
        }
    }

    private static void showServiceById() {
        String id = readText("Id del servicio a consultar: ");
        TransportService service = findById(id);
        if (service == null) {
            System.out.println("No existe un servicio con ese id.");
        } else {
            System.out.println(service);
        }
    }

    private static void showTotalFare() {
        if (serviceCount == 0) {
            System.out.println("No hay servicios almacenados.");
            return;
        }
        double total = 0;
        for (int i = 0; i < serviceCount; i++) {
            total += services[i].calculateFare();
        }
        System.out.println("Total de las tarifas: " + total);
    }

    private static TransportService findById(String id) {
        String cleanId = id.trim();
        for (int i = 0; i < serviceCount; i++) {
            if (services[i].getId().equals(cleanId)) {
                return services[i];
            }
        }
        return null;
    }

    private static String readText(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número entero válido.");
            }
        }
    }

    private static double readDouble(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido.");
            }
        }
    }
}
