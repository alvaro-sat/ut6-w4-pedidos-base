package es.dwes.pedidos;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Proyecto base del W4. El servicio funciona, pero todavía NO avisa a nadie.
 * En el laboratorio le añadirás ApplicationEventPublisher y publicarás un PedidoEvento en crear y cambiarEstado.
 */
@Service
public class PedidoService {

    private final PedidoRepository repo;

    public PedidoService(PedidoRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public PedidoResponse crear(PedidoRequest req) {
        Pedido p = repo.save(new Pedido(req.cliente(), req.total()));
        // TODO W4: publicar el evento CREADO
        return PedidoResponse.of(p);
    }

    @Transactional
    public PedidoResponse cambiarEstado(Long id, Estado nuevo) {
        Pedido p = repo.findById(id).orElseThrow(() -> new PedidoNotFoundException(id));
        if (nuevo.ordinal() <= p.getEstado().ordinal())
            throw new TransicionInvalidaException(p.getEstado(), nuevo);
        p.setEstado(nuevo);
        // TODO W4: publicar el evento ESTADO
        return PedidoResponse.of(p);
    }

    @Transactional(readOnly = true)
    public List<PedidoResponse> todos() {
        return repo.findAll().stream().map(PedidoResponse::of).toList();
    }
}
