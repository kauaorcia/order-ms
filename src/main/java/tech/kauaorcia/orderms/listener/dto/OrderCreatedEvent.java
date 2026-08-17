package tech.kauaorcia.orderms.listener.dto;

import java.util.List;

public record OrderCreatedEvent(Long codigoPedido,
                                Long codigoCliente,
                                List<OrdemItemEvent> itens) {
}
