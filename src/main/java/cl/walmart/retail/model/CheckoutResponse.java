package cl.walmart.retail.model;

import java.util.List;

public class CheckoutResponse {

    private double subtotal;
    private List<DescuentoAplicado> descuentos;
    private double totalDescuentos;
    private double totalFinal;
    private String medioPago;
    private String estado;

    public CheckoutResponse() {
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public List<DescuentoAplicado> getDescuentos() {
        return descuentos;
    }

    public void setDescuentos(List<DescuentoAplicado> descuentos) {
        this.descuentos = descuentos;
    }

    public double getTotalDescuentos() {
        return totalDescuentos;
    }

    public void setTotalDescuentos(double totalDescuentos) {
        this.totalDescuentos = totalDescuentos;
    }

    public double getTotalFinal() {
        return totalFinal;
    }

    public void setTotalFinal(double totalFinal) {
        this.totalFinal = totalFinal;
    }

    public String getMedioPago() {
        return medioPago;
    }

    public void setMedioPago(String medioPago) {
        this.medioPago = medioPago;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}