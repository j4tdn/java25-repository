package dao;

import persistence.entity.Order;

public interface OrderDao {

	/**
	 * Find order by id
	 * 
	 * @param id the given id
	 * @return {@code Order}
	 */
	Order get(long id);

}
