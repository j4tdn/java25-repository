package dao;

import java.time.LocalDate;
import java.util.List;

import org.hibernate.Session;

import persistence.ItemSoldDto;

public class HibernateItemDao extends GenericDao implements ItemDao {

	private static final String Q_GET_SOLD_ITEMS_BY_DATE = ""
			+ "SELECT DISTINCT new persistence.ItemSoldDto(i.id, i.name, CAST(o.orderDate AS LocalTime))\n"
			+ "  FROM OrderDetail od\n"
			+ "  JOIN od.order o\n"
			+ "  JOIN od.itemDetail d\n"
			+ "  JOIN d.item i\n"
			+ " WHERE CAST(o.orderDate AS LocalDate) = :p_date\n"
			+ " ORDER BY CAST(o.orderDate AS LocalTime) DESC, i.id ASC";

	private static final String Q_GET_TOP3_BEST_SELLING_ITEMS = ""
			+ "SELECT i.name\n"
			+ "  FROM OrderDetail od\n"
			+ "  JOIN od.order o\n"
			+ "  JOIN od.itemDetail d\n"
			+ "  JOIN d.item i\n"
			+ " WHERE YEAR(o.orderDate) = :p_year\n"
			+ " GROUP BY i.id, i.name\n"
			+ " ORDER BY SUM(od.amount) DESC, i.id DESC";

	@Override
	public List<ItemSoldDto> getSoldItemsByDate(LocalDate salesDate) {
		try (Session session = openSession()) {
			return session.createQuery(Q_GET_SOLD_ITEMS_BY_DATE, ItemSoldDto.class)
					.setParameter("p_date", salesDate)
					.getResultList();
		}
	}

	@Override
	public List<String> getTop3BestSellingItems(int year) {
		try (Session session = openSession()) {
			return session.createQuery(Q_GET_TOP3_BEST_SELLING_ITEMS, String.class)
					.setParameter("p_year", year)
					.setMaxResults(3)
					.getResultList();
		}
	}

}
