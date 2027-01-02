package dao;

import java.util.List;

import persistence.entity.Item;

public interface ItemDao {

	/**
	 * Find all items.
	 * 
	 * @return list of {@code Item}
	 */
	List<Item> getAll();
}
