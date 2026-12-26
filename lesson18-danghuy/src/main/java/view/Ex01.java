package view;

import java.time.LocalDate;
import java.util.List;

import org.hibernate.SessionFactory;

import connection.DbConnection;
import persistence.SoldItem;
import service.ItemService;
import service.ItemServiceImpl;

public class Ex01 {

	// 2026-04-18
	public static void main(String[] args) {
		
		LocalDate saleDate = LocalDate.of(2026, 4, 18);
		
		 try (SessionFactory sessionFactory = DbConnection.getSessionFactory()) {
	            ItemService itemService = new ItemServiceImpl();
	            List<SoldItem> items = itemService.findSoldByDate(saleDate);
	            
	            for(SoldItem item: items) {
	            	System.out.println(item.getId() + item.getName() + item.getCreatedTime());
	            }
				
			};
		
	}
	
}
