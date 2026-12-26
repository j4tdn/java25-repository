package service;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

import dao.HibernateItemDao;
import dao.ItemDao;
import persistence.ItemSoldDto;

public class ItemServiceImpl implements ItemService {

	private final ItemDao itemDao;

	public ItemServiceImpl() {
		this.itemDao = new HibernateItemDao();
	}

	@Override
	public List<ItemSoldDto> getSoldItemsByDate(LocalDate salesDate) {
		Objects.requireNonNull(salesDate, "salesDate must not be null");
		return itemDao.getSoldItemsByDate(salesDate);
	}

	@Override
	public List<String> getTop3BestSellingItems(int year) {
		return itemDao.getTop3BestSellingItems(year);
	}

}
