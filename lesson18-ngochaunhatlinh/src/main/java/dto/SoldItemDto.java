package dto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SoldItemDto {

    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");

    private final Integer id;
    private final String name;
    private final LocalDateTime createdTime;

    public SoldItemDto(Integer id, String name, LocalDateTime createdTime) {
        this.id = id;
        this.name = name;
        this.createdTime = createdTime;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalDateTime getCreatedTime() {
        return createdTime;
    }

    public String getFormattedTime() {
        return createdTime != null ? createdTime.format(TIME_FORMATTER) : "";
    }

    @Override
    public String toString() {
        return String.format("%-5d | %-20s | %s", id, name, getFormattedTime());
    }
}
