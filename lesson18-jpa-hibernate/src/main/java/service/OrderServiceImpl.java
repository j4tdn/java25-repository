package service;

import dao.HibernateOrderDao;
import dao.OrderDao;
import persistence.entity.Order;

public class OrderServiceImpl implements OrderSerivce {

	private OrderDao orderDao;

	public OrderServiceImpl() {
		orderDao = new HibernateOrderDao();
	}

	@Override
	public Order get(long id) {
		return orderDao.get(id);
	}

}
