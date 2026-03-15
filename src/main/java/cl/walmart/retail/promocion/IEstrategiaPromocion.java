package cl.walmart.retail.promocion;

import cl.walmart.retail.model.CarritoRequest;

public interface IEstrategiaPromocion {

    double calcularDescuento(CarritoRequest request, double subtotal);

    String obtenerDescripcion();

}