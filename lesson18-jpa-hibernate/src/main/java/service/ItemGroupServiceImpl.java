package service;

import java.util.List;
import java.util.Objects;
import java.util.Set;

import dao.HibernateItemGroupDao;
import dao.ItemGroupDao;
import persistence.dto.ItemGroupDto;
import persistence.entity.ItemGroup;

public class ItemGroupServiceImpl implements ItemGroupService {
	
	private final ItemGroupDao itemGroupDao;
	
	public ItemGroupServiceImpl() {
		this.itemGroupDao = new HibernateItemGroupDao();
	}
	
	@Override
	public List<ItemGroup> getAll() {
		return itemGroupDao.getAll();
	}
	
	@Override
	public List<ItemGroupDto> countItemsPerGroup() {
		return itemGroupDao.countItemsPerGroup();
	}
	
	@Override
	public ItemGroup get(long id) {
		return itemGroupDao.get(id);
	}
	
	@Override
	public ItemGroup get(String name) {
		Objects.requireNonNull(name, "name must not be null");
		return itemGroupDao.get(name);
	}
	
	@Override
	public void save(ItemGroup group) {
		Objects.requireNonNull(group, "group must not be null");
		itemGroupDao.save(group);
	}
	
	@Override
	public void saveOrUpdate(ItemGroup group) {
		Objects.requireNonNull(group, "group must not be null");
		itemGroupDao.saveOrUpdate(group);
	}
	
	@Override
	public void delete(ItemGroup group) {
		Objects.requireNonNull(group, "group must not be null");
		Objects.requireNonNull(group.getId(), "group id must not be null");
		itemGroupDao.delete(group);
	}
	
	@Override
	public void delete(long groupId) {
		itemGroupDao.delete(groupId);
	}
	
	@Override
	public void delete(Set<Long> groupIds) {
		Objects.requireNonNull(groupIds, "group must not be null");
		if (!groupIds.isEmpty()) {
			itemGroupDao.delete(groupIds);
		}
	}
}
