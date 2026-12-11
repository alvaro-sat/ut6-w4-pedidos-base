package es.dwes.pedidos;

import java.math.BigDecimal;

/** El evento que publica el servicio. tipo = CREADO o ESTADO. */
public record PedidoEvento(String tipo, Long id, String cliente, BigDecimal total, Estado estado) {

    static PedidoEvento creado(Pedido p) {
        return new PedidoEvento("CREADO", p.getId(), p.getCliente(), p.getTotal(), p.getEstado());
    }

    static PedidoEvento cambiado(Pedido p) {
        return new PedidoEvento("ESTADO", p.getId(), p.getCliente(), p.getTotal(), p.getEstado());
    }
}
