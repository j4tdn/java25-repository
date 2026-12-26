package dto;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class SoldItemDto {

	private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm:ss");

	private Integer id;
	private String name;
	private LocalTime createdTime;

	public SoldItemDto(Integer id, String name, LocalDateTime orderDate) {
		this.id = id;
		this.name = name;
		this.createdTime = orderDate != null ? orderDate.toLocalTime() : null;
	}

	public Integer getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public LocalTime getCreatedTime() {
		return createdTime;
	}

	@Override
	public String toString() {
		String timeStr = createdTime != null ? createdTime.format(TIME_FMT) : "NULL";
		return String.format("%-4d | %-15s | %s", id, name, timeStr);
	}
}
