package dao;

import persistence.Order;

public interface OrderDao {

	/**
	 * Find order by id
	 * 
	 * @param id the given id
	 * @return {@code Order}
	 */
	Order get(long id);

}
