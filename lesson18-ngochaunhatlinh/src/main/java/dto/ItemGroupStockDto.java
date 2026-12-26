package dto;

public class ItemGroupStockDto {

    private final Integer id;
    private final String name;
    private final Long amountOfItems;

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
        return String.format("%-5d | %-20s | %d", id, name, amountOfItems);
    }
}
