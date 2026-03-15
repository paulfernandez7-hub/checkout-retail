package cl.walmart.retail;


import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

@SpringBootApplication
public class RetailApplication {

    public static void main(String[] args) {
        SpringApplication.run(RetailApplication.class, args);
    }

    @Bean
    public ApplicationRunner mostrarRutas(RequestMappingHandlerMapping mapping) {
        return args -> mapping.getHandlerMethods()
                .forEach((info, method) -> System.out.println("RUTA REGISTRADA -> " + info));
    }
}