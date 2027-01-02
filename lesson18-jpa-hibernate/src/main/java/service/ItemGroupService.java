package service;

import java.util.List;
import java.util.Set;

import persistence.dto.ItemGroupDto;
import persistence.entity.ItemGroup;

public interface ItemGroupService {

	/**
	 * Find all item groups
	 * 
	 * @return {@code list of ItemGroup}
	 */
	List<ItemGroup> getAll();
	
	/**
	 * Count amount of items per group
	 * 
	 * @return {@code list of ItemGroupDto}
	 */
	List<ItemGroupDto> countItemsPerGroup();
	
	/**
	 * Find item group by id
	 * 
	 * @param id the given id
	 * @return {@code ItemGroup}
	 */
	ItemGroup get(long id);

	/**
	 * Find item group by name
	 * 
	 * @param name the given name
	 * @return {@code ItemGroup}
	 */
	ItemGroup get(String name);
	
	/**
	 * Save the given {@link ItemGroup}
	 * 
	 * @param group the group
	 */
	void save(ItemGroup group);
	
	/**
	 * Save or update the given {@link ItemGroup}
	 * 
	 * @param group the group
	 */
	void saveOrUpdate(ItemGroup group);
	
	/**
	 * Delete the given {@link ItemGroup}
	 * 
	 * @param group the group
	 */
	void delete(ItemGroup group);
	
	/**
	 * Delete group by the given group id
	 * 
	 * @param groupId the group id
	 */
	void delete(long groupId);
	
	/**
	 * Delete group by the given group ids
	 * 
	 * @param groupIds the group ids
	 */
	void delete(Set<Long> groupIds);

}
