package dao;

import java.util.List;

import org.hibernate.type.StandardBasicTypes;

import persistence.ItemGroupStock;

public class HibernateItemGroupDao extends GenericDao implements ItemGroupDao {


	private static final String Q_GET_STOCK_BY_GROUP = ""
			+ "SELECT g.C02_ITEM_GROUP_ID AS ID,"
			+ " 		g.C02_ITEM_GROUP_NAME AS NAME,"
			+ " 		COALESCE(SUM(d.C14_AMOUNT), 0) AS AMOUNT_OF_ITEMS,"
			+ "FROM t02_item_group g,"
			+ "LEFT JOIN t01_item i ON i.C01_ITEM_GROUP_ID = g.C02_ITEM_GROUP_ID,"
			+ "LEFT JOIN t14_item_detail d ON d.C14_ITEM_ID = i.C01_ITEM_ID,"
			+ "GROUP BY g.C02_ITEM_GROUP_ID, g.C02_ITEM_GROUP_NAME,"
			+ "ORDER BY g.C02_ITEM_GROUP_ID ASC;"; 

	@Override
	public List<ItemGroupStock> getStockByGroup() {
		return openSession()
				.createNativeQuery(Q_GET_STOCK_BY_GROUP, ItemGroupStock.class)
				.addScalar("ID", StandardBasicTypes.LONG)
				.addScalar("NAME", StandardBasicTypes.STRING)
				.addScalar("AMOUNTOFITEMS", StandardBasicTypes.LONG)
				.getResultList();
		}	
}