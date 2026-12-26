package com.java25.persistence.dto;

import java.time.LocalDateTime;
import java.time.LocalTime;

public class ItemDto {
    private Long id;
    private String name;
    private LocalTime createdTime;

    public ItemDto() {}

    public ItemDto(Long id, String name, LocalTime createdTime) {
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
    public String toString() {
        return "ItemDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", createdTime=" + createdTime +
                '}';
    }
}
