package cl.walmart.retail.pago;

import org.springframework.stereotype.Component;

@Component
public class DescuentoDebito implements IEstrategiaPago {

    @Override
    public boolean soporta(String medioPago) {
        return "DEBITO".equalsIgnoreCase(medioPago);
    }

    @Override
    public double calcularDescuento(double monto) {
        return monto * 0.10;
    }

    @Override
    public String obtenerDescripcion() {
        return "Descuento del 10% por pago con débito";
    }

}