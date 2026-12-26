package service;

import java.time.LocalDate;
import java.util.List;

import persistence.ItemSoldDto;

public interface ItemService {

	List<ItemSoldDto> getSoldItemsByDate(LocalDate salesDate);

	List<String> getTop3BestSellingItems(int year);

}
