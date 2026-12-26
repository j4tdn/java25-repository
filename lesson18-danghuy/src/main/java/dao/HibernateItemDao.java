package dao;

import java.time.LocalDate;
import java.util.List;

import org.hibernate.type.StandardBasicTypes;

import persistence.Item;
import persistence.SoldItem;

public class HibernateItemDao extends GenericDao implements ItemDao {

	private static final String Q_SOLD_BY_DATE = ""
			+ "SELECT DISTINCT i.C01_ITEM_ID AS ID"
			+ " 				i.C01_ITEM_NAME AS NAME,"
			+ " 				o.C06_ORDER_DATE AS CREATED_TIME"
			+ "FROM t16_order_detail od"
			+ "JOIN t06_order o ON o.C06_ORDER_ID = od.C16_ORDER_ID"
			+ "JOIN t14_item_detail d ON d.C14_ITEM_DETAIL_ID = od.C16_ITEM_DETAIL_ID"
			+ "JOIN t01_item i ON i.C01_ITEM_ID = d.C14_ITEM_ID"
			+ "WHERE o.C06_ORDER_DATE >= :startOfDay"
			+ "	AND o.C06_ORDER_DATE < :endOfDay"
			+ "ORDER BY CREATED_TIME DESC, ID ASC;"; 

	private static final String Q_GET_TOP_3_ITEMS_BY_YEAR = ""
			+ "SELECT i.C01_ITEM_NAME"
			+ "FROM t16_order_detail od,"
			+ "JOIN t06_order o ON o.C06_ORDER_ID = od.C16_ORDER_ID"
			+ "JOIN t14_item_detail d ON d.C14_ITEM_DETAIL_ID = od.C16_ITEM_DETAIL_ID"
			+ "JOIN t01_item i ON i.C01_ITEM_ID = d.C14_ITEM_ID"
			+ "WHERE YEAR(o.C06_ORDER_DATE) = :p_year"
			+ "	GROUP BY i.C01_ITEM_ID, i.C01_ITEM_NAME"
			+ "ORDER BY SUM(od.C16_AMOUNT) DESC, i.C01_ITEM_ID DESC"
			+ "LIMIT 3"; 
	
	private static final String Q_GET_ITEMS_BY_GROUP = ""
			+ "SELECT i.*"
			+ "FROM t01_item i,"
			+ "JOIN t02_item_group g ON g.C02_ITEM_GROUP_ID = i.C01_ITEM_GROUP_ID"
			+ "ORDER BY g.C02_ITEM_GROUP_ID ASC, i.C01_ITEM_ID ASC"; 
	
	@Override
	public List<SoldItem> findSoldByDate(LocalDate saleDate) {
		return openSession()
				.createNativeQuery(Q_SOLD_BY_DATE, SoldItem.class)
				.addScalar("ID", StandardBasicTypes.LONG)
				.addScalar("NAME", StandardBasicTypes.STRING)
				.addScalar("CREATEDTIME", StandardBasicTypes.LOCAL_DATE_TIME)
				.setParameter("p_start_of_day", saleDate.atStartOfDay(), StandardBasicTypes.LOCAL_DATE_TIME)
				.setParameter("p_end_of_day", saleDate.plusDays(1).atStartOfDay(), StandardBasicTypes.LOCAL_DATE_TIME)
				.getResultList();
	}
	
	@Override
	public List<String> getTop3ItemsByYear(int year) {
		return openSession()
				.createNativeQuery(Q_GET_TOP_3_ITEMS_BY_YEAR, String.class)
				.setParameter("p_year", year, StandardBasicTypes.INTEGER)
				.getResultList();
	}

	@Override
	public List<Item> getItemsByGroup() {
		return openSession()
				.createNativeQuery(Q_GET_ITEMS_BY_GROUP, Item.class)
				.getResultList();
	}
	
}