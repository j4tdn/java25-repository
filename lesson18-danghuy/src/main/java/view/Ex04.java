package view;

import java.util.List;

import persistence.Item;
import persistence.ItemGroup;
import service.ItemService;
import service.ItemServiceImpl;

public class Ex04 {

	public static void main(String[] args) {
		
		ItemService itemService = new ItemServiceImpl();
		List<Item> items = itemService.getItemsByGroup();
		
		for(Item item: items) {
			ItemGroup group = item.getGroup();
			System.out.println(item.getId() 
					+ item.getName() 
					+ item.getColor()
					+ item.getMaterial()
					+ item.getImage01() 
					+ item.getImage02() 
					+ item.getLastUpdatedAt()
					+ group.getId()
					+ item.getProviderId()
					+ group.getName());
		}
		
	}
	
}
