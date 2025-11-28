package Parqueadero;

public class AccesoParqueadero {
    public static void calcularCosto(String tipoVehiculo, int horaLlegada) {

        System.out.println("\n--- 1. Control de acceso al parqueadero ---");
        // Mascotas parqueadero

        String tipo = tipoVehiculo.toLowerCase();
        double costoBase = 0;


        switch (tipo) {
            case "auto":
                costoBase = 5000;
                System.out.println("Vehículo: Auto → Costo base $5.000");
                break;

            case "moto":
                costoBase = 3000;
                System.out.println("Vehículo: Moto → Costo base $3.000");
                break;

            case "bicicleta":
                costoBase = 1000;
                System.out.println("Vehículo: Bicicleta → Costo base $1.000");
                break;

            default:
                System.out.println("Tipo de vehículo no válido.");
                return;
        }

        double costoFinal = costoBase;


        if (horaLlegada > 20) {
            System.out.println("Llegó después de las 20:00 → Recargo del 20%");
            costoFinal *= 1.20;
        } else {
            System.out.println("No se aplica recargo.");
        }


        System.out.println("Costo final a pagar: $" + costoFinal);
    }

}
