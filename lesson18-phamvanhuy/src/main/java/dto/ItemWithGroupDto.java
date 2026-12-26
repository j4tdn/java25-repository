package dto;

import java.math.BigDecimal;

public class ItemWithGroupDto {

	private Integer itemId;
	private String itemName;
	private String color;
	private String material;
	private BigDecimal buyPrice;
	private Integer itemGroupId;
	private String itemGroupName;

	public ItemWithGroupDto(Integer itemId, String itemName, String color, String material,
			BigDecimal buyPrice, Integer itemGroupId, String itemGroupName) {
		this.itemId = itemId;
		this.itemName = itemName;
		this.color = color;
		this.material = material;
		this.buyPrice = buyPrice;
		this.itemGroupId = itemGroupId;
		this.itemGroupName = itemGroupName;
	}

	public Integer getItemId() {
		return itemId;
	}

	public String getItemName() {
		return itemName;
	}

	public String getColor() {
		return color;
	}

	public String getMaterial() {
		return material;
	}

	public BigDecimal getBuyPrice() {
		return buyPrice;
	}

	public Integer getItemGroupId() {
		return itemGroupId;
	}

	public String getItemGroupName() {
		return itemGroupName;
	}

	@Override
	public String toString() {
		return String.format("%-4d | %-15s | %-10s | %-12s | %10s | %-4d | %s",
				itemId, itemName, color, material, buyPrice, itemGroupId, itemGroupName);
	}
}
