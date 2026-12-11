package es.dwes.pedidos;

import java.math.BigDecimal;

public record PedidoResponse(Long id, String cliente, BigDecimal total, Estado estado) {

    static PedidoResponse of(Pedido p) {
        return new PedidoResponse(p.getId(), p.getCliente(), p.getTotal(), p.getEstado());
    }
}
