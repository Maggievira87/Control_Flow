package Facturacion;

public class Supermercado {
    public static void calcularFactura(double totalCompra, int cantidadProductos, boolean tieneMembresia) {

        System.out.println("\n --- 1. Cálculo de descuento del supermercado");

        // Calcular Super

        double descuentoTotal = 0;


        if (tieneMembresia) {
            System.out.println("Tiene membresía → 10% de descuento");
            descuentoTotal += 0.10;
        } else {
            System.out.println("No tiene membresía → no aplica descuento inicial");
        }


        if (cantidadProductos > 10) {
            System.out.println("Compró más de 10 productos → 5% adicional");
            descuentoTotal += 0.05;
        } else {
            System.out.println("No aplica descuento por cantidad");
        }


        double totalFinal = totalCompra - (totalCompra * descuentoTotal);

        System.out.printf("Descuento total aplicado: %.2f%%\n", descuentoTotal * 100);
        System.out.println("Total a pagar: $" + totalFinal);
    }

    public static String estadoCompra(String estadoActual) {

        System.out.println("\n --- 2. Estado del proceso de compra (Switch)");

        String estado = estadoActual.toUpperCase();
        String mensaje = "";

        switch (estado) {

            case "NUEVA":
                System.out.println("Compra creada.");
                mensaje = "La compra ha sido registrada.";
                break;

            case "PROCESANDO":
                System.out.println("Compra en proceso.");
                mensaje = "Validando productos y descuentos.";
                break;

            case "FINALIZADA":
                System.out.println("Compra finalizada.");
                mensaje = "La compra está lista para entrega.";
                break;

            case "CANCELADA":
                System.out.println("Compra cancelada.");
                mensaje = "El cliente canceló el pedido.";
                break;

            default:
                System.out.println("Estado no válido.");
                mensaje = "No se reconoce el estado.";
        }

        System.out.println("Resultado: " + mensaje);
        return mensaje;
    }
}

