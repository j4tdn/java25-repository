package entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "t14_item_detail")
public class ItemDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "C14_ITEM_DETAIL_ID")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "C14_ITEM_ID", nullable = false)
    private Item item;

    @Column(name = "C14_SIZE_ID", nullable = false)
    private Integer sizeId;

    @Column(name = "C14_SALES_PRICE", nullable = false, precision = 17, scale = 2)
    private BigDecimal salesPrice;

    @Column(name = "C14_AMOUNT", nullable = false)
    private Integer amount;

    public ItemDetail() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public Integer getSizeId() {
        return sizeId;
    }

    public void setSizeId(Integer sizeId) {
        this.sizeId = sizeId;
    }

    public BigDecimal getSalesPrice() {
        return salesPrice;
    }

    public void setSalesPrice(BigDecimal salesPrice) {
        this.salesPrice = salesPrice;
    }

    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }
}
