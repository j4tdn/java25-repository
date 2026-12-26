package service;

import java.time.LocalDate;
import java.util.List;

import dao.HibernateItemDao;
import dao.ItemDao;
import persistence.Item;
import persistence.SoldItem;

public class ItemServiceImpl implements ItemService{

	private final ItemDao itemDao;
	
	public ItemServiceImpl() {
		itemDao = new HibernateItemDao();
	}
	
	@Override
	public List<SoldItem> findSoldByDate(LocalDate saleDate) {
		if(saleDate == null) {
			System.out.println("No empty");
		}
		return itemDao.findSoldByDate(saleDate);
	}
	
	@Override
	public List<String> getTop3ItemsByYear(int year) {
		return itemDao.getTop3ItemsByYear(year);
	}
	
	@Override
	public List<Item> getItemsByGroup() {
		return itemDao.getItemsByGroup();
	}
}
