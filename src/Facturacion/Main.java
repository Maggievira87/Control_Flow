package Facturacion;

public class Main {
    public static void main(String[] args) {

        Supermercado.calcularFactura(129, 11, true);
        Supermercado.calcularFactura(78, 4, false);

        //Calcular

        Supermercado.estadoCompra("nueva");
        Supermercado.estadoCompra("procesando");
        Supermercado.estadoCompra("finalizada");
        Supermercado.estadoCompra("cancelada");
    }
}

