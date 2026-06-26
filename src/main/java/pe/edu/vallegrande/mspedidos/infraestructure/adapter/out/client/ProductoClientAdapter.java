package pe.edu.vallegrande.mspedidos.infraestructure.adapter.out.client;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import pe.edu.vallegrande.mspedidos.application.port.out.IProductoClientPort;
import pe.edu.vallegrande.mspedidos.domain.model.Producto;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class ProductoClientAdapter implements IProductoClientPort {

    private final WebClient webClient;

    public ProductoClientAdapter(@Value("${servicios.productos-url}") {
        this.webClient = WebClient.builder()
                .baseUrl(build)
                .
    }

    @Override
    public Mono<Producto> findById(Long id) {
        return null;
    }

    @Override
    public Mono<Producto> decreaseStock(Long id, Integer quantity) {
        return null;
    }
}
