package persistence;

import java.time.LocalTime;
import java.util.Objects;

public class ItemSoldDto {

	private Long id;
	private String name;
	private LocalTime createdTime;

	public ItemSoldDto() {
	}

	public ItemSoldDto(Long id, String name, LocalTime createdTime) {
		this.id = id;
		this.name = name;
		this.createdTime = createdTime;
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

	public LocalTime getCreatedTime() {
		return createdTime;
	}

	public void setCreatedTime(LocalTime createdTime) {
		this.createdTime = createdTime;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (!(o instanceof ItemSoldDto that)) {
			return false;
		}
		return Objects.equals(getId(), that.getId()) && Objects.equals(getCreatedTime(), that.getCreatedTime());
	}

	@Override
	public int hashCode() {
		return Objects.hash(getId(), getCreatedTime());
	}

	@Override
	public String toString() {
		return "ItemSoldDto [id=" + id + ", name=" + name + ", createdTime=" + createdTime + "]";
	}

}
