package tech.kauaorcia.orderms.service;

import org.bson.Document;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.stereotype.Service;
import tech.kauaorcia.orderms.controller.dto.OrderResponse;
import tech.kauaorcia.orderms.entity.OrderEntity;
import tech.kauaorcia.orderms.entity.OrderItem;
import static org.springframework.data.mongodb.core.aggregation.Aggregation.group;
import static org.springframework.data.mongodb.core.aggregation.Aggregation.match;
import static org.springframework.data.mongodb.core.aggregation.Aggregation.newAggregation;
import tech.kauaorcia.orderms.listener.dto.OrderCreatedEvent;
import tech.kauaorcia.orderms.repository.OrderRepository;
import java.math.BigDecimal;

@Service
public class OrderService {

    public final OrderRepository orderRepository;
    private final MongoTemplate mongoTemplate;

    public OrderService(OrderRepository orderRepository, MongoTemplate mongoTemplate) {
        this.orderRepository = orderRepository;
        this.mongoTemplate = mongoTemplate;
    }

    public void save(OrderCreatedEvent event) {

        var entity = new OrderEntity();

        entity.setOrderId(event.codigoPedido());
        entity.setCustomerId(event.codigoCliente());
        getOrderItems(event, entity);
        entity.setTotal(getTotal(event));
        orderRepository.save(entity);
        

    }

    public Page<OrderResponse> findAllByCustomerId(Long customerId, Pageable pageRequest) {
            var orders = orderRepository.findAllByCustomerId(customerId, pageRequest);
            return orders.map(OrderResponse::fromEntity);

        }

        public BigDecimal findTotalByCustomerId(Long customerId) {
        var aggregations = newAggregation(
                match(Criteria.where("customerId").is(customerId)),
                group().sum("total").as("total")
            );

        var response = mongoTemplate.aggregate(aggregations, "tb_orders", Document.class);
        return (BigDecimal) response.getUniqueMappedResult().getOrDefault("total", BigDecimal.ZERO);

        }

    private BigDecimal getTotal(OrderCreatedEvent event) {
        return event.itens().stream()
                .map(i -> i.preco().multiply(BigDecimal.valueOf(i.quantidade())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private static void getOrderItems(OrderCreatedEvent event, OrderEntity entity) {
        entity.setItems(event.itens().stream()
                .map(i -> new OrderItem(i.produto(), i.quantidade(), i.preco()))
                .toList());
    }

}
