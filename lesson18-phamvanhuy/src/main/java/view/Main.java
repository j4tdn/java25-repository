package view;

import java.util.List;
import java.time.LocalDate;
import connection.DbConnection;
import dao.ExamDao;
import dto.ItemGroupStockDto;
import dto.SoldItemDto;

public class Main {

	public static void main(String[] args) {
		ExamDao dao = new ExamDao();
		try {
			LocalDate saleDate = LocalDate.of(2026, 4, 18);
			int year = 2026;
			System.out.println("==CAU 1===");
			List<SoldItemDto> soldItem = dao.getSoldItemsByDate(saleDate);
			soldItem.forEach(System.out::println);
			
			System.out.println("==CAU 2===");
			List<ItemGroupStockDto> stockList = dao.getStockByItemGroup();
			stockList.forEach(System.out::println);
			
			System.out.println("==CAU 3===");
			List<String> top3Items = dao.getTop3BestSellingItemsByYear(year);
			top3Items.forEach(System.out::println);
		} finally {
			DbConnection.close();
		}
		
	}
	
}