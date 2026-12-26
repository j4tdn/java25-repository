package view;

import static utils.PrintUtils.generate;

import java.time.LocalDate;

import persistence.ItemGroup;
import service.EmployeeService;
import service.EmployeeServiceImpl;
import service.ItemGroupService;
import service.ItemGroupServiceImpl;
import service.ItemService;
import service.ItemServiceImpl;

public class Lesson18ExamView {

	private static ItemService itemService;
	private static ItemGroupService itemGroupService;
	private static EmployeeService employeeService;

	static {
		itemService = new ItemServiceImpl();
		itemGroupService = new ItemGroupServiceImpl();
		employeeService = new EmployeeServiceImpl();
	}

	public static void main(String[] args) {
		LocalDate salesDate = LocalDate.of(2026, 4, 18);
		generate(
			"1. Liệt kê các mặt hàng được bán trong ngày " + salesDate,
			itemService.getSoldItemsByDate(salesDate)
		);

		generate(
			"2. Thống kê số lượng mặt hàng đang tồn kho của mỗi loại hàng",
			itemGroupService.getInventoryPerGroup()
		);

		int year = 2026;
		generate(
			"3. Top 3 mặt hàng được bán nhiều nhất năm " + year,
			itemService.getTop3BestSellingItems(year)
		);

		generate(
			"4. Liệt kê danh sách các mặt hàng của mỗi loại hàng",
			itemGroupService.getAllWithItems(),
			ItemGroup::getItems
		);

		generate(
			"5. Liệt kê các nhân viên có mức lương cao hơn người quản lý",
			employeeService.getEmployeesWithHigherSalaryThanManager()
		);
	}

}
