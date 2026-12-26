package entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class OrderDetailId implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name = "C16_ORDER_ID")
    private Integer orderId;

    @Column(name = "C16_ITEM_DETAIL_ID")
    private Integer itemDetailId;

    public OrderDetailId() {
    }

    public OrderDetailId(Integer orderId, Integer itemDetailId) {
        this.orderId = orderId;
        this.itemDetailId = itemDetailId;
    }

    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public Integer getItemDetailId() {
        return itemDetailId;
    }

    public void setItemDetailId(Integer itemDetailId) {
        this.itemDetailId = itemDetailId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof OrderDetailId that)) return false;
        return Objects.equals(orderId, that.orderId)
                && Objects.equals(itemDetailId, that.itemDetailId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderId, itemDetailId);
    }
}
