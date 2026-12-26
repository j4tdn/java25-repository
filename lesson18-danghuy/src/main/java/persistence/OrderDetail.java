package persistence;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name = "t16_order_detail")
public class OrderDetail {

    @EmbeddedId
    private Id id;

    @MapsId("orderId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "C16_ORDER_ID", referencedColumnName = "C06_ORDER_ID")
    private Order order;

    @MapsId("itemDetailId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "C16_ITEM_DETAIL_ID", referencedColumnName = "C14_ITEM_DETAIL_ID")
    private ItemDetail itemDetail;

    @Column(name = "C16_AMOUNT")
    private Integer amount;

    public OrderDetail() {
    }

    public Id getId() {
        return id;
    }

    public void setId(Id id) {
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

    @Override
    public String toString() {
        return "OrderDetail [id=" + id + ", amount=" + amount + "]";
    }

    @Embeddable
    public static class Id implements Serializable {

        private static final long serialVersionUID = 1L;

        @Column(name = "C16_ORDER_ID")
        private Long orderId;

        @Column(name = "C16_ITEM_DETAIL_ID")
        private Long itemDetailId;

        public Id() {
        }

        public Id(Long orderId, Long itemDetailId) {
            this.orderId = orderId;
            this.itemDetailId = itemDetailId;
        }

        public Long getOrderId() {
            return orderId;
        }

        public void setOrderId(Long orderId) {
            this.orderId = orderId;
        }

        public Long getItemDetailId() {
            return itemDetailId;
        }

        public void setItemDetailId(Long itemDetailId) {
            this.itemDetailId = itemDetailId;
        }

        @Override
        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof Id that)) {
                return false;
            }
            return Objects.equals(orderId, that.orderId)
                    && Objects.equals(itemDetailId, that.itemDetailId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(orderId, itemDetailId);
        }

        @Override
        public String toString() {
            return "Id [orderId=" + orderId + ", itemDetailId=" + itemDetailId + "]";
        }
    }
}
