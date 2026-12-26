package com.java25.persistence.dto;

import com.java25.common.Color;

import java.time.LocalDateTime;

public class ComItemDto {
    private Long id;
    private String name;
    private String color;
    private String material;
    private String firstImage;
    private String secondImage;
    private LocalDateTime lastUpdated;
    private Long itemGroupId;
    private Long providerId;
    private String itemGroupName;

    public ComItemDto() {
    }

    public ComItemDto(Long id, String name, String color, String material, String firstImage, String secondImage, LocalDateTime lastUpdated, Long itemGroupId, Long providerId, String itemGroupName) {
        this.id = id;
        this.name = name;
        this.color = color;
        this.material = material;
        this.firstImage = firstImage;
        this.secondImage = secondImage;
        this.lastUpdated = lastUpdated;
        this.itemGroupId = itemGroupId;
        this.providerId = providerId;
        this.itemGroupName = itemGroupName;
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

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getFirstImage() {
        return firstImage;
    }

    public void setFirstImage(String firstImage) {
        this.firstImage = firstImage;
    }

    public String getSecondImage() {
        return secondImage;
    }

    public void setSecondImage(String secondImage) {
        this.secondImage = secondImage;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(LocalDateTime lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    public Long getItemGroupId() {
        return itemGroupId;
    }

    public void setItemGroupId(Long itemGroupId) {
        this.itemGroupId = itemGroupId;
    }

    public Long getProviderId() {
        return providerId;
    }

    public void setProviderId(Long providerId) {
        this.providerId = providerId;
    }

    public String getItemGroupName() {
        return itemGroupName;
    }

    public void setItemGroupName(String itemGroupName) {
        this.itemGroupName = itemGroupName;
    }

    @Override
    public String toString() {
        return "ComItemDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", color=" + Color.valueOf(color) +
                ", material='" + material + '\'' +
                ", firstImage='" + firstImage + '\'' +
                ", secondImage='" + secondImage + '\'' +
                ", lastUpdated=" + lastUpdated +
                ", itemGroupId=" + itemGroupId +
                ", providerId=" + providerId +
                ", itemGroupName='" + itemGroupName + '\'' +
                '}';
    }
}
