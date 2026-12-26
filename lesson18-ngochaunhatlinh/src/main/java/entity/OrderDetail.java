package entity;

import jakarta.persistence.*;

@Entity
@Table(name = "t16_order_detail")
public class OrderDetail {

    @EmbeddedId
    private OrderDetailId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("orderId")
    @JoinColumn(name = "C16_ORDER_ID")
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("itemDetailId")
    @JoinColumn(name = "C16_ITEM_DETAIL_ID")
    private ItemDetail itemDetail;

    @Column(name = "C16_AMOUNT", nullable = false)
    private Integer amount;

    public OrderDetail() {
    }

    public OrderDetailId getId() {
        return id;
    }

    public void setId(OrderDetailId id) {
        this.id = id;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public ItemDetail getItemDetail() {
        return itemDetail;
    }

    public void setItemDetail(ItemDetail itemDetail) {
        this.itemDetail = itemDetail;
    }

    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }
}
