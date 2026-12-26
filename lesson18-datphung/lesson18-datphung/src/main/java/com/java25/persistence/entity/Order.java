package com.java25.persistence.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.Objects;

@Entity
@Table(name = "T06_ORDER")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "C06_ORDER_ID")
    private Long id;

    @Column(name = "C06_DELIVERY_ADDRESS")
    private String deliveryAddress;

    @Column(name = "C06_ORDER_DATE")
    private LocalDateTime orderDate;

    @Column(name = "C06_EXPECTED_DELIVERY_DATE")
    private Date expectedDeliDate;

    public Order() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public Date getExpectedDeliDate() {
        return expectedDeliDate;
    }

    public void setExpectedDeliDate(Date expectedDeliDate) {
        this.expectedDeliDate = expectedDeliDate;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Order order)) return false;
        return Objects.equals(id, order.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", deliveryAddress='" + deliveryAddress + '\'' +
                ", orderDate=" + orderDate +
                ", expectedDeliDate=" + expectedDeliDate +
                '}';
    }
}
