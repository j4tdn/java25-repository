package view;

import static utils.PrintUtils.generate;

import java.util.List;
import java.util.Set;

import enumeration.Status;
import persistence.entity.ItemGroup;
import service.ItemGroupService;
import service.ItemGroupServiceImpl;

public class Ex02ItemGroupView {
	
	private static ItemGroupService itemGroupService;
	
	static {
		itemGroupService = new ItemGroupServiceImpl();
	}
	
	public static void main(String[] args) {
		final List<ItemGroup> groups = itemGroupService.getAll();
		generate(
			"1. Liệt kê tất cả các loại hàng trong hệ thống", 
			groups
		);
		final ItemGroup group1 = groups.get(1);
		generate(
			"1#. Mặt hàng của loại hàng 'group1'", 
			group1.getItems()
		);
		
		generate(
			"2. Liệt kê loại hàng theo mã loại", 
			itemGroupService.get(6)
		);
		
		generate(
			"3. Liệt kê loại hàng theo tên loại", 
			itemGroupService.get("Giày")
		);
		
		generate(
			"7. Đếm các mặt hàng của từng loại hàng", 
			itemGroupService.countItemsPerGroup()
		);
		
		System.out.println("\n========================");
		
		// System.out.println("\n8.1 Thêm mới / cập nhật loại hàng(theo dạng entity)");
		// itemGroupService.saveOrUpdate(new ItemGroup(99L, "Loại Hàng A99", Status.Disabled));
		
		// System.out.println("\n8.2 Thêm mới loại hàng(theo dạng entity)");
		// itemGroupService.saveOrUpdate(new ItemGroup("Loại Hàng B1", Status.Active));
		
		// Tồn tại => Xóa
		// Không   => Báo lỗi
		// System.out.println("\n8.3 Xóa loại hàng(theo dạng entity)");
		// itemGroupService.delete(new ItemGroup(11L, "not_used", Status.Active));
		
		// System.out.println("\n8.4 Xóa loại hàng theo mã loại(dùng query)");
        // itemGroupService.delete(99l);
        
        System.out.println("\n8.5 Xóa loại hàng theo mã loại(dùng query)");
        itemGroupService.delete(Set.of(10l, 100l, 12l));
	}
	
}
