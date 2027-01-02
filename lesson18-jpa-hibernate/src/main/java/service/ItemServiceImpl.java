package service;

import java.util.List;

import dao.HibernateItemDao;
import dao.ItemDao;
import persistence.entity.Item;

public class ItemServiceImpl implements ItemService {
	
	private final ItemDao itemDao;
	
	public ItemServiceImpl() {
		itemDao = new HibernateItemDao();
	}

	@Override
	public List<Item> getAll() {
		return itemDao.getAll();
	}

}
