package es.dwes.pedidos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record PedidoRequest(@NotBlank String cliente, @NotNull @Positive BigDecimal total) {
}
