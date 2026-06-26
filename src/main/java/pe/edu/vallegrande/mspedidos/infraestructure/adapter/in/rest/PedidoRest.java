package pe.edu.vallegrande.mspedidos.infraestructure.adapter.in.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import pe.edu.vallegrande.mspedidos.application.port.in.IPedidoServicePort;
import pe.edu.vallegrande.mspedidos.domain.model.Pedido;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoRest {

    private final IPedidoServicePort servicePort;

    @GetMapping
    public Flux<Pedido> findAll() {
        return servicePort.findAll();
    }

    @GetMapping("/{id}")
    public Flux<Pedido> findById() {
        return servicePort.findById();
    }

    @PostMapping("")
    public Flux<Pedido> save() {
        return servicePort.save();
    }

    @PutMapping
    public Flux<Pedido> save() {
        return servicePort.save();
    }

    @PatchMapping
    public Flux<Pedido> save() {
        return servicePort.save();
    }
}
