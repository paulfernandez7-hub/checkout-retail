package cl.walmart.retail.promocion;

import cl.walmart.retail.model.CarritoRequest;
import org.springframework.stereotype.Component;

@Component
public class PromocionPorcentajeFija implements IEstrategiaPromocion {

    @Override
    public double calcularDescuento(CarritoRequest request, double subtotal) {
        return subtotal * 0.10;
    }

    @Override
    public String obtenerDescripcion() {
        return "Descuento del 10% por promoción";
    }

}