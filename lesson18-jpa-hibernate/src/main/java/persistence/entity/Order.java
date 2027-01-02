package persistence.entity;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "t06_order")
public class Order {
	
	@Id
	@Column(name = "C06_ORDER_ID")
	private Long id;
	
	@Column(name = "C06_DELIVERY_ADDRESS")
	private String deliveryAddress;
	
	@Column(name = "C06_ORDER_DATE")
	private LocalDateTime orderDate;
	
	@OneToMany(mappedBy = "order")
	private List<OrderDetail> details;
	
	public Order() {
	}

	public Order(Long id, String deliveryAddress, LocalDateTime orderDate) {
		this.id = id;
		this.deliveryAddress = deliveryAddress;
		this.orderDate = orderDate;
	}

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
	
	public List<OrderDetail> getDetails() {
		return details;
	}
	
	public void setDetails(List<OrderDetail> details) {
		this.details = details;
	}
	
	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (!(o instanceof Order that)) {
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
		return "Order [id=" + id + ", deliveryAddress=" + deliveryAddress + ", orderDate=" + orderDate + "]";
	}
	
}
