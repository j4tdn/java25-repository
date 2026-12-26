package entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "t01_item")
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "C01_ITEM_ID")
    private Integer id;

    @Column(name = "C01_ITEM_NAME", nullable = false)
    private String name;

    @Column(name = "C01_BUY_PRICE", nullable = false, precision = 17, scale = 2)
    private BigDecimal buyPrice;

    @Column(name = "C01_MATERIAL", nullable = false)
    private String material;

    @Column(name = "C01_COLOR", length = 50)
    private String color;

    @Column(name = "C01_SIG_ID")
    private Integer subItemGroupId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "C01_ITEM_GROUP_ID")
    private ItemGroup itemGroup;

    @OneToMany(mappedBy = "item", fetch = FetchType.LAZY)
    private List<ItemDetail> itemDetails = new ArrayList<>();

    public Item() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getBuyPrice() {
        return buyPrice;
    }

    public void setBuyPrice(BigDecimal buyPrice) {
        this.buyPrice = buyPrice;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Integer getSubItemGroupId() {
        return subItemGroupId;
    }

    public void setSubItemGroupId(Integer subItemGroupId) {
        this.subItemGroupId = subItemGroupId;
    }

    public ItemGroup getItemGroup() {
        return itemGroup;
    }

    public void setItemGroup(ItemGroup itemGroup) {
        this.itemGroup = itemGroup;
    }

    public List<ItemDetail> getItemDetails() {
        return itemDetails;
    }

    public void setItemDetails(List<ItemDetail> itemDetails) {
        this.itemDetails = itemDetails;
    }

    @Override
    public String toString() {
        return "Item{id=" + id
                + ", name='" + name + "'"
                + ", buyPrice=" + buyPrice
                + ", material='" + material + "'"
                + ", color='" + color + "'"
                + ", subItemGroupId=" + subItemGroupId
                + "}";
    }
}
