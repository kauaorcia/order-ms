package tech.kauaorcia.orderms.entity;

import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;
import org.springframework.data.mongodb.core.mapping.MongoId;

import java.math.BigDecimal;
import java.util.List;

@Document(collection = "tb_orders")
public class OrderEntity {

    @MongoId
    private Long orderID;

    @Indexed(name = "customer_id_index")
    private Long customerId;

    @Field(targetType = FieldType.DECIMAL128)
    private BigDecimal price;

    private List<OrderItem> items;

    public OrderEntity(Long orderID, Long customerId, BigDecimal total, List<OrderItem> items) {
        this.orderID = orderID;
        this.customerId = customerId;
        this.price = total;
        this.items = items;
    }

    public OrderEntity() {

    }

    public Long getOrderId() {
        return orderID;
    }

    public void setOrderId(Long orderId) {
        this.orderID = orderId;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public BigDecimal getTotal() {
        return price;
    }

    public void setTotal(BigDecimal total) {
        this.price = total;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }
}

