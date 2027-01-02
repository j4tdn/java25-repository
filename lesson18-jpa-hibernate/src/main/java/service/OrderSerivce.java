package service;

import persistence.entity.Order;

public interface OrderSerivce {
	
	/**
	 * Find order by id
	 * 
	 * @param id the given id
	 * @return {@code Order}
	 */
	Order get(long id);
	
}
