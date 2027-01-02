package view;

import static utils.PrintUtils.generate;

import persistence.entity.Order;
import service.OrderSerivce;
import service.OrderServiceImpl;

public class Ex04OrderView {
	
	private static OrderSerivce orderSerivce;
	
	static {
		orderSerivce = new OrderServiceImpl();
	}
	
	public static void main(String[] args) {
		final Order order = orderSerivce.get(4);
		generate(
			"5.1 Liệt kê đơn hàng theo mã đơn", 
			order
		);
		
		generate(
			"5.2 Liệt kê đơn hàng(chi tiết) theo mã đơn", 
			order.getDetails()
		);
	}
	
}
