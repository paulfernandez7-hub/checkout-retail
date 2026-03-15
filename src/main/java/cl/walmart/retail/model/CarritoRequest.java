package cl.walmart.retail.model;

import java.util.List;

public class CarritoRequest {

    private List<ItemCarrito> items;
    private String medioPago;

    public CarritoRequest() {
    }

    public CarritoRequest(List<ItemCarrito> items, String medioPago) {
        this.items = items;
        this.medioPago = medioPago;
    }

    public List<ItemCarrito> getItems() {
        return items;
    }

    public void setItems(List<ItemCarrito> items) {
        this.items = items;
    }

    public String getMedioPago() {
        return medioPago;
    }

    public void setMedioPago(String medioPago) {
        this.medioPago = medioPago;
    }
}