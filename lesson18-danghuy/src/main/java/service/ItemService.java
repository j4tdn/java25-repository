package service;

import java.time.LocalDate;
import java.util.List;

import persistence.Item;
import persistence.SoldItem;

public interface ItemService {

	List<SoldItem> findSoldByDate(LocalDate saleDate);
	
	
	List<String> getTop3ItemsByYear(int year);
	
	List<Item> getItemsByGroup();
}
