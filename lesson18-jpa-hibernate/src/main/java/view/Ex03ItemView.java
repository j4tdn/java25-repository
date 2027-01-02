package view;

import service.ItemService;
import service.ItemServiceImpl;

import static utils.PrintUtils.generate;

import java.util.List;
import java.util.stream.Collectors;

import persistence.entity.Item;
import persistence.entity.ItemDetail;
import persistence.entity.Size;

public class Ex03ItemView {

	private static ItemService itemService;

	static {
		itemService = new ItemServiceImpl();
	}

	public static void main(String[] args) {
		final List<Item> items = itemService.getAll();
		generate(
			"4. Liệt kê tất cả các mặt hàng trong hệ thống", 
			items
		);
		
		Item item1 = items.get(1);
		
		System.out.println("4.1 ItemGroup ==> " + item1.getGroup());
		
		List<Size> itemSizes = item1.getDetails()
			.stream()
			.map(ItemDetail::getSize)
			.collect(Collectors.toList());
		
		generate(
			"4.2 Danh sách các kích cỡ của mặt hàng", 
			itemSizes
		);
		
	}

}
