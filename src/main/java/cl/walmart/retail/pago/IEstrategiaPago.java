package cl.walmart.retail.pago;

public interface IEstrategiaPago {

    boolean soporta(String medioPago);

    double calcularDescuento(double monto);

    String obtenerDescripcion();

}