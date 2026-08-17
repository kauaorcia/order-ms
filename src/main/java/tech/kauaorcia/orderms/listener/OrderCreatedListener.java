package tech.kauaorcia.orderms.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import tech.kauaorcia.orderms.config.RabbitMqConfig;
import tech.kauaorcia.orderms.listener.dto.OrderCreatedEvent;
import tech.kauaorcia.orderms.service.OrderService;

import static tech.kauaorcia.orderms.config.RabbitMqConfig.ORDER_CREATED_QUEUE;

@Component
public class OrderCreatedListener {

    private final Logger logger = LoggerFactory.getLogger(OrderCreatedListener.class);

    private final OrderService orderService;

    public OrderCreatedListener(OrderService orderService) {
        this.orderService = orderService;
    }

    @RabbitListener(queues = ORDER_CREATED_QUEUE)
    public void listen(OrderCreatedEvent event) {
        logger.info("Event consumed: {}", event);
        orderService.save(event);
    }
}
