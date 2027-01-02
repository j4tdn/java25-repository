package dao;

import java.sql.SQLException;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.hibernate.type.StandardBasicTypes;

import persistence.dto.ItemGroupDto;
import persistence.entity.ItemGroup;

public class HibernateItemGroupDao extends GenericDao implements ItemGroupDao {

	// native query | java persistence query language
	
	// createNativeQuery | createQuery
	
	// createNamedQuery ==> pass name(from Entity) of the query(native/jpql) instead of real query
	
	private static final String PARAM_GROUP_ID = "groupId";
	private static final String PARAM_GROUP_NAME = "groupName";
	
	private static final String SQL_PARAM_GROUP_ID = ":" + PARAM_GROUP_ID;
	private static final String SQL_PARAM_GROUP_NAME = ":" + PARAM_GROUP_NAME;
	
	private static String Q_GET_ALL = "" 
			+ "SELECT * FROM t02_item_group";
	
	private static String Q_GET_ITEM_GROUP_BY_NAME = ""
			+ "SELECT *\n"
			+ "  FROM t02_item_group\n"
			+ " WHERE C02_ITEM_GROUP_NAME = " + SQL_PARAM_GROUP_NAME;
	
	private static final String Q_COUNT_ITEMS_PER_GROUP = ""
			+ "SELECT t02.C02_ITEM_GROUP_ID   " + ItemGroupDto.PROP_ID + ",\n"
			+ "       t02.C02_ITEM_GROUP_NAME " + ItemGroupDto.PROP_NAME + ",\n"
			+ "       COUNT(*)                " + ItemGroupDto.PROP_AMOUNT_OF_ITEMS + "\n"
			+ "  FROM t02_item_group t02\n"
			+ "  JOIN t01_item t01\n"
			+ "    ON t02.C02_ITEM_GROUP_ID = t01.C01_ITEM_GROUP_ID\n"
			+ "  GROUP BY t02.C02_ITEM_GROUP_ID";
	
	private static final String Q_DELETE_GROUP_BY_ID = ""
			+ "DELETE FROM t02_item_group\n"
			+ " WHERE C02_ITEM_GROUP_ID = " + SQL_PARAM_GROUP_ID;

	@Override
	public List<ItemGroup> getAll() {
		return openSession()
				.createNativeQuery(Q_GET_ALL, ItemGroup.class)
				.getResultList();
	}
	
	@Override
	public List<ItemGroupDto> countItemsPerGroup() {
		return createNativeQuery(Q_COUNT_ITEMS_PER_GROUP, ItemGroupDto.class)
				.addScalar(ItemGroupDto.PROP_ID, StandardBasicTypes.INTEGER)
				.addScalar(ItemGroupDto.PROP_NAME, StandardBasicTypes.STRING)
				.addScalar(ItemGroupDto.PROP_AMOUNT_OF_ITEMS, StandardBasicTypes.LONG)
				.getResultList();
	}
	
	@Override
	public ItemGroup get(long id) {
		return openSession().find(ItemGroup.class, id);
	}
	
	@Override
	public ItemGroup get(String name) {
		return openSession().createNativeQuery(Q_GET_ITEM_GROUP_BY_NAME, ItemGroup.class)
				.setParameter(PARAM_GROUP_NAME, name, StandardBasicTypes.STRING)
				.uniqueResult();
	}
	
	@Override
	public void save(ItemGroup group) {
		executeUpdate(session -> session.persist(group));
		System.out.println("LOGGING >> Save group " + group.getId() + " successful");
	}
	
	@Override
	public void saveOrUpdate(ItemGroup group) {
		executeUpdate(session -> session.merge(group));
		System.out.println("LOGGING >> SaveOrUpdate group " + group.getId() + " successful");
	}
	
	@Override
	public void delete(ItemGroup group) {
		executeUpdate(session -> session.remove(group));
		System.out.println("LOGGING >> Remove group " + group.getId() + " successful");
	}
	
	@Override
	public void delete(long groupId) {
		executeUpdate(session -> session.createNativeMutationQuery(Q_DELETE_GROUP_BY_ID)
				.setParameter(PARAM_GROUP_ID, groupId)
				.executeUpdate());
		System.out.println("LOGGING >> Remove group " + groupId + " successful");
	}
	
	@Override
	public void delete(Set<Long> groupIds) {
		var sql = "DELETE FROM t02_item_group WHERE C02_ITEM_GROUP_ID = ?";
		executeUpdate(session -> {
			session.doWork(connection -> {
				var batchCount = 0;
				try (var pst = connection.prepareStatement(sql)) {
					for (var groupId : groupIds) {
						pst.setLong(1, groupId);
						pst.addBatch();
						if (++batchCount % 1000 == 0) {
							pst.executeBatch();
						}
					}
					pst.executeBatch();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			});
		});
		final String ids = groupIds.stream().map(String::valueOf).collect(Collectors.joining(", "));
		System.out.println("LOGGING >> Remove groups " + ids + " successful");
	}
	
}
