package cl.walmart.retail.controller;

import cl.walmart.retail.model.CarritoRequest;
import cl.walmart.retail.model.CheckoutResponse;
import cl.walmart.retail.service.CheckoutService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/checkout")
public class CheckoutController {

    private final CheckoutService checkoutService;

    public CheckoutController(CheckoutService checkoutService) {
        this.checkoutService = checkoutService;
    }

    @GetMapping("/ping")
    public String ping() {
        return "ok";
    }

    @PostMapping
    public CheckoutResponse procesarCheckout(@RequestBody CarritoRequest request) {
        return checkoutService.procesar(request);
    }
}