package view;

import java.util.List;

import org.hibernate.SessionFactory;

import connection.DbConnection;
import persistence.ItemGroupStock;
import service.ItemGroupService;
import service.ItemGroupServiceImpl;

public class Ex02 {

public static void main(String[] args) {
		
		
		
		 try (SessionFactory sessionFactory = DbConnection.getSessionFactory()) {
	            ItemGroupService itemGroupService = new ItemGroupServiceImpl();
	            List<ItemGroupStock> groups = itemGroupService.getStockByGroup();
	            
	            for(ItemGroupStock group: groups) {
	            	System.out.println(group.getId() + group.getName() + group.getAmountOfItems());
	            }
				
			};
		
	}
	
}
