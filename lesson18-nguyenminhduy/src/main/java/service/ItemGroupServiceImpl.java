package service;

import java.util.List;

import dao.HibernateItemGroupDao;
import dao.ItemGroupDao;
import persistence.ItemGroup;
import persistence.ItemGroupDto;

public class ItemGroupServiceImpl implements ItemGroupService {

	private final ItemGroupDao itemGroupDao;

	public ItemGroupServiceImpl() {
		this.itemGroupDao = new HibernateItemGroupDao();
	}

	@Override
	public List<ItemGroupDto> getInventoryPerGroup() {
		return itemGroupDao.getInventoryPerGroup();
	}

	@Override
	public List<ItemGroup> getAllWithItems() {
		return itemGroupDao.getAllWithItems();
	}

}
