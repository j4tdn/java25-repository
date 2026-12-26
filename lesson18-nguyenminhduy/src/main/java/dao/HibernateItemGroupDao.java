package dao;

import java.util.List;

import org.hibernate.Session;

import persistence.ItemGroup;
import persistence.ItemGroupDto;

public class HibernateItemGroupDao extends GenericDao implements ItemGroupDao {

	private static final String Q_GET_INVENTORY_PER_GROUP = ""
			+ "SELECT new persistence.ItemGroupDto(g.id, g.name, COALESCE(SUM(d.amount), 0L))\n"
			+ "  FROM ItemGroup g\n"
			+ "  LEFT JOIN g.items i\n"
			+ "  LEFT JOIN i.details d\n"
			+ " GROUP BY g.id, g.name\n"
			+ " ORDER BY g.id ASC";

	private static final String Q_GET_ALL_WITH_ITEMS = ""
			+ "SELECT DISTINCT g\n"
			+ "  FROM ItemGroup g\n"
			+ "  LEFT JOIN FETCH g.items i\n"
			+ " ORDER BY g.id ASC, i.id ASC";

	@Override
	public List<ItemGroupDto> getInventoryPerGroup() {
		try (Session session = openSession()) {
			return session.createQuery(Q_GET_INVENTORY_PER_GROUP, ItemGroupDto.class)
					.getResultList();
		}
	}

	@Override
	public List<ItemGroup> getAllWithItems() {
		try (Session session = openSession()) {
			return session.createQuery(Q_GET_ALL_WITH_ITEMS, ItemGroup.class)
					.getResultList();
		}
	}

}
