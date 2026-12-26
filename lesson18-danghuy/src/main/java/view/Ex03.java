package view;

import java.util.List;

import service.ItemService;
import service.ItemServiceImpl;

public class Ex03 {

	public static void main(String[] args) {
		
		int year = 2026;
		ItemService itemService = new ItemServiceImpl();
        List<String> names = itemService.getTop3ItemsByYear(year);
        
        for(String name: names) {
        	System.out.println(name);
        }
		
	}
	
}
