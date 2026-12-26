package persistence;

public class ItemGroupStock {

	private long id;
	private String name;
	private long amountOfItems;
	
	public ItemGroupStock() {
	}

	public ItemGroupStock(long id, String name, long amountOfItems) {
		this.id = id;
		this.name = name;
		this.amountOfItems = amountOfItems;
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

	public long getAmountOfItems() {
		return amountOfItems;
	}

	public void setAmountOfItems(long amountOfItems) {
		this.amountOfItems = amountOfItems;
	}

	@Override
	public String toString() {
		return "ItemGroupStock [id=" + id + ", name=" + name + ", amountOfItems=" + amountOfItems + "]";
	}
	
	
}
