package cl.walmart.retail.service;

import cl.walmart.retail.model.Producto;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class CatalogoService {

    private final Map<String, Producto> productos = new HashMap<>();

    public CatalogoService() {
        productos.put("P1", new Producto("P1", "Notebook", 100.0));
        productos.put("P2", new Producto("P2", "Mouse", 200.0));
        productos.put("P3", new Producto("P3", "Teclado", 150.0));
    }

    public Producto obtenerPorId(String productoId) {
        return productos.get(productoId);
    }
}