package TiendaRopa;

public class Promociones {
    public static void calcularTotal(String prenda, int cantidad) {
        //  parqueadero

        System.out.println("\n--- 1. Cálculo de compra en tienda de ropa Maggie Shop---");

        String tipo = prenda.toLowerCase();
        double precioBase = 0;
        //


        switch (tipo) {

            case "camisa":
                precioBase = 30000;
                System.out.println("Prenda: Camisa → $30.000");
                break;

            case "pantalón":
            case "pantalon":   // por si lo escribes sin tilde
                precioBase = 50000;
                System.out.println("Prenda: Pantalón → $50.000");
                break;

            case "chaqueta":
                precioBase = 80000;
                System.out.println("Prenda: Chaqueta → $80.000");
                break;

            default:
                System.out.println("Tipo de prenda no válido.");
                return;
        }

        double total = precioBase * cantidad;


        if (cantidad > 5) {
            System.out.println("Cantidad mayor a 5 → Descuento del 15%");
            total *= 0.85;
        } else {
            System.out.println("No aplica descuento.");
        }


        System.out.println("Total a pagar: $" + total);
    }


}
