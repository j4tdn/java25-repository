package persistence.entity;

import java.math.BigDecimal;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "t14_item_detail")
public class ItemDetail {

	@Id
	@Column(name = "C14_ITEM_DETAIL_ID")
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "C14_ITEM_ID", referencedColumnName = "C01_ITEM_ID")
	private Item item;

	@ManyToOne
	@JoinColumn(name = "C14_SIZE_ID", referencedColumnName = "C04_SIZE_ID")
	private Size size;

	@Column(name = "C14_SALES_PRICE")
	private BigDecimal salesPrice;

	@Column(name = "C14_AMOUNT")
	private Integer amount;

	public ItemDetail() {
	}

	public ItemDetail(Long id, Item item, Size size, BigDecimal salesPrice, Integer amount) {
		this.id = id;
		this.item = item;
		this.size = size;
		this.salesPrice = salesPrice;
		this.amount = amount;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Item getItem() {
		return item;
	}

	public void setItem(Item item) {
		this.item = item;
	}

	public Size getSize() {
		return size;
	}

	public void setSize(Size size) {
		this.size = size;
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
	
	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (!(o instanceof ItemDetail that)) {
			return false;
		}
		return Objects.equals(getId(), that.getId());
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(getId());
	}
	
	@Override
	public String toString() {
		return "ItemDetail [id=" + id + ", salesPrice=" + salesPrice + ", amount=" + amount + "]";
	}
}
