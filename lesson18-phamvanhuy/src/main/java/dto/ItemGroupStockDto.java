package dto;

public class ItemGroupStockDto {

	private Integer id;
	private String name;
	private Long amountOfItems;

	public ItemGroupStockDto(Integer id, String name, Long amountOfItems) {
		this.id = id;
		this.name = name;
		this.amountOfItems = amountOfItems;
	}

	public Integer getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public Long getAmountOfItems() {
		return amountOfItems;
	}

	@Override
	public String toString() {
		return String.format("%-4d | %-15s | %d", id, name, amountOfItems);
	}
}
