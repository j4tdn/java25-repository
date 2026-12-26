package persistence;

import java.time.LocalDateTime;

public class SoldItem {

	private long id;
	private String name;
	private LocalDateTime createdTime;
	
	public SoldItem() {
	}

	public SoldItem(long id, String name, LocalDateTime createdTime) {
		this.id = id;
		this.name = name;
		this.createdTime = createdTime;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public LocalDateTime getCreatedTime() {
		return createdTime;
	}

	public void setCreatedTime(LocalDateTime createdTime) {
		this.createdTime = createdTime;
	}

	@Override
	public String toString() {
		return "SoldItem [id=" + id + ", name=" + name + ", createdTime=" + createdTime + "]";
	}
	
}
