package dao;

import persistence.Order;

public class HibernateOrderDao extends GenericDao implements OrderDao {

	@Override
	public Order get(long id) {
		return openSession().find(Order.class, id);
	}

}
