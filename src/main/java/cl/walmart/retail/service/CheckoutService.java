package cl.walmart.retail.service;

import cl.walmart.retail.model.CarritoRequest;
import cl.walmart.retail.model.CheckoutResponse;
import cl.walmart.retail.model.DescuentoAplicado;
import cl.walmart.retail.model.ItemCarrito;
import cl.walmart.retail.model.Producto;
import cl.walmart.retail.pago.IEstrategiaPago;
import cl.walmart.retail.promocion.IEstrategiaPromocion;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CheckoutService {

    private final CatalogoService catalogoService;
    private final IEstrategiaPromocion estrategiaPromocion;
    private final List<IEstrategiaPago> estrategiasPago;

    public CheckoutService(
            CatalogoService catalogoService,
            IEstrategiaPromocion estrategiaPromocion,
            List<IEstrategiaPago> estrategiasPago
    ) {
        this.catalogoService = catalogoService;
        this.estrategiaPromocion = estrategiaPromocion;
        this.estrategiasPago = estrategiasPago;
    }

    public CheckoutResponse procesar(CarritoRequest request) {
        double subtotal = calcularSubtotal(request);
        List<DescuentoAplicado> descuentos = new ArrayList<>();

        double descuentoPromocion = estrategiaPromocion.calcularDescuento(request, subtotal);

        if (descuentoPromocion > 0) {
            descuentos.add(new DescuentoAplicado(
                    "PROMOCION",
                    estrategiaPromocion.obtenerDescripcion(),
                    descuentoPromocion
            ));
        }

        double montoConPromocion = subtotal - descuentoPromocion;

        double descuentoPago = estrategiasPago.stream()
                .filter(estrategia -> estrategia.soporta(request.getMedioPago()))
                .findFirst()
                .map(estrategia -> {
                    double descuento = estrategia.calcularDescuento(montoConPromocion);
                    descuentos.add(new DescuentoAplicado(
                            "MEDIO_PAGO",
                            estrategia.obtenerDescripcion(),
                            descuento
                    ));
                    return descuento;
                })
                .orElse(0.0);

        double totalDescuentos = descuentoPromocion + descuentoPago;
        double totalFinal = subtotal - totalDescuentos;

        CheckoutResponse response = new CheckoutResponse();
        response.setSubtotal(subtotal);
        response.setDescuentos(descuentos);
        response.setTotalDescuentos(totalDescuentos);
        response.setTotalFinal(totalFinal);
        response.setMedioPago(request.getMedioPago());
        response.setEstado("CONFIRMADO");

        return response;
    }

    private double calcularSubtotal(CarritoRequest request) {
        return request.getItems()
                .stream()
                .mapToDouble(this::calcularSubtotalItem)
                .sum();
    }

    private double calcularSubtotalItem(ItemCarrito item) {
        Producto producto = catalogoService.obtenerPorId(item.getProductoId());

        if (producto == null) {
            throw new RuntimeException("Producto no encontrado: " + item.getProductoId());
        }

        return producto.getPrecio() * item.getCantidad();
    }
}