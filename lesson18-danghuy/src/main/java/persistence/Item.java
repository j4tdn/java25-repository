package persistence;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import enumeration.Color;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "t01_item")
public class Item {

    @Id
    @Column(name = "C01_ITEM_ID")
    private Long id;

    @Column(name = "C01_ITEM_NAME")
    private String name;

    @Column(name = "C01_BUY_PRICE")
    private BigDecimal buyPrice;

    @Column(name = "C01_MATERIAL")
    private String material;

    @Enumerated(EnumType.STRING)
    @Column(name = "C01_COLOR")
    private Color color;

    @Column(name = "C01_IMAGE_01")
    private String image01;
    
    @Column(name = "C01_IMAGE_02")
    private String image02;
    
    @Column(name = "C01_LAST_UPDATED_AT")
    private LocalDateTime lastUpdatedAt;
    
    @Column(name = "C01_PROVIDER_ID")
    private Long providerId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "C01_ITEM_GROUP_ID", referencedColumnName = "C02_ITEM_GROUP_ID")
    private ItemGroup group;
    
    @OneToMany(mappedBy = "item")
    private List<ItemDetail> details;

    public Item() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public ItemGroup getGroup() {
        return group;
    }

    public void setGroup(ItemGroup group) {
        this.group = group;
    }
    
    public String getImage01() {
		return image01;
	}

	public void setImage01(String image01) {
		this.image01 = image01;
	}

	public String getImage02() {
		return image02;
	}

	public void setImage02(String image02) {
		this.image02 = image02;
	}

	public LocalDateTime getLastUpdatedAt() {
		return lastUpdatedAt;
	}

	public void setLastUpdatedAt(LocalDateTime lastUpdatedAt) {
		this.lastUpdatedAt = lastUpdatedAt;
	}

	public Long getProviderId() {
		return providerId;
	}

	public void setProviderId(Long providerId) {
		this.providerId = providerId;
	}

	public List<ItemDetail> getDetails() {
		return details;
	}

	public void setDetails(List<ItemDetail> details) {
		this.details = details;
	}

	@Override
    public String toString() {
        return "Item [id=" + id + ", name=" + name + ", buyPrice=" + buyPrice
                + ", material=" + material + ", color=" + color + "]";
    }
}
