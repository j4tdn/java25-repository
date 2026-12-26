package com.java25.dao;

import com.java25.persistence.dto.ComItemDto;
import com.java25.persistence.dto.ItemDto;
import com.java25.persistence.dto.TopItemDto;
import com.java25.persistence.entity.Item;
import org.hibernate.transform.Transformers;
import org.hibernate.type.StandardBasicTypes;

import java.time.LocalDate;
import java.util.List;

public class HibernateItemDao extends GenericDao implements ItemDao {
    private final String Q_FIND_ITEM_SOLD_BY_DATE = "" +
            "SELECT DISTINCT i.C01_ITEM_ID as ID, i.C01_ITEM_NAME as NAME, TIME(o.C06_ORDER_DATE) as CREATED_TIME\n" +
            "    FROM T01_ITEM i\n" +
            "JOIN T14_ITEM_DETAIL id ON i.C01_ITEM_ID = id.C14_ITEM_ID\n" +
            "JOIN T16_ORDER_DETAIL od ON od.C16_ITEM_DETAIL_ID = id.C14_ITEM_DETAIL_ID\n" +
            "JOIN T06_ORDER o ON od.C16_ORDER_ID = o.C06_ORDER_ID\n" +
            "WHERE DATE(o.C06_ORDER_DATE) = :date\n" +
            "ORDER BY  CREATED_TIME desc, ID asc;";

    private final String Q_FIND_TOP_SOLD_ITEMS = "SELECT i.C01_ITEM_ID as ID, i.C01_ITEM_NAME as NAME,\n" +
            "       SUM(od.C16_AMOUNT) as AMOUNT\n" +
            "FROM T01_ITEM i\n" +
            "         JOIN T14_ITEM_DETAIL id ON i.C01_ITEM_ID = id.C14_ITEM_ID\n" +
            "         JOIN T16_ORDER_DETAIL od ON od.C16_ITEM_DETAIL_ID = id.C14_ITEM_DETAIL_ID\n" +
            "         JOIN T06_ORDER o ON od.C16_ORDER_ID = o.C06_ORDER_ID\n" +
            "WHERE YEAR(o.C06_ORDER_DATE) = :year\n" +
            "GROUP BY i.C01_ITEM_ID, i.C01_ITEM_NAME\n" +
            "ORDER BY AMOUNT DESC\n" +
            "LIMIT 3;";

    private final String Q_COMPLEX = "SELECT i.C01_ITEM_ID AS ID,\n" +
            "       i.C01_ITEM_NAME AS NAME,\n" +
            "       i.C01_COLOR AS COLOR,\n" +
            "       i.C01_MATERIAL AS MATERIAL,\n" +
            "       i.C01_IMAGE_01 AS IMAGE_01,\n" +
            "       i.C01_IMAGE_02 AS IMAGE_02,\n" +
            "       i.C01_LAST_UPDATED_AT AS LAST_UPDATED_AT,\n" +
            "       ig.C02_ITEM_GROUP_ID AS ITEM_GROUP_ID,\n" +
            "       p.C05_PROVIDER_ID AS PROVIDER_ID,\n" +
            "       ig.C02_ITEM_GROUP_NAME AS ITEM_GROUP_NAME\n" +
            "    FROM T01_ITEM i\n" +
            "    JOIN T02_ITEM_GROUP ig ON i.C01_ITEM_GROUP_ID = ig.C02_ITEM_GROUP_ID\n" +
            "    JOIN T15_ITEM_RECEIPT_DETAIL ir ON ir.C15_ITEM_ID = i.C01_ITEM_ID\n" +
            "    JOIN T05_PROVIDER p ON p.C05_PROVIDER_ID = ir.C15_PROVIDER_ID;\n";

    @Override
    // Sai doan nay ngo ngan that mat 25p =)))
    public List<ItemDto> findItemSoldByDate(LocalDate orderDate) {
        return openSession().createNativeQuery(Q_FIND_ITEM_SOLD_BY_DATE, ItemDto.class)
                .setParameter("date", orderDate, StandardBasicTypes.LOCAL_DATE)
                .addScalar("ID", StandardBasicTypes.LONG)
                .addScalar("NAME", StandardBasicTypes.STRING)
                .addScalar("CREATED_TIME", StandardBasicTypes.LOCAL_TIME)
                .setResultListTransformer(Transformers.aliasToBean(ItemDto.class))
                .getResultList();
    }

    @Override
    public List<TopItemDto> findTopSoldItem(int year) {
        return openSession().createNativeQuery(Q_FIND_TOP_SOLD_ITEMS, TopItemDto.class)
                .setParameter("year", year, StandardBasicTypes.INTEGER)
                .addScalar("ID", StandardBasicTypes.LONG)
                .addScalar("NAME", StandardBasicTypes.STRING)
                .addScalar("AMOUNT", StandardBasicTypes.INTEGER)
                .setResultListTransformer(Transformers.aliasToBean(TopItemDto.class))
                .getResultList();
    }

    @Override
    public List<ComItemDto> getComplexQuery() {
        return openSession().createNativeQuery(Q_COMPLEX, ComItemDto.class)
                .addScalar("ID", StandardBasicTypes.LONG)
                .addScalar("NAME", StandardBasicTypes.STRING)
                .addScalar("COLOR", StandardBasicTypes.STRING)
                .addScalar("MATERIAL", StandardBasicTypes.STRING)
                .addScalar("IMAGE_01", StandardBasicTypes.STRING)
                .addScalar("IMAGE_02", StandardBasicTypes.STRING)
                .addScalar("LAST_UPDATED_AT",StandardBasicTypes.LOCAL_DATE_TIME)
                .addScalar("ITEM_GROUP_ID", StandardBasicTypes.LONG)
                .addScalar("PROVIDER_ID", StandardBasicTypes.LONG)
                .addScalar("ITEM_GROUP_NAME", StandardBasicTypes.STRING)
                .setResultListTransformer(Transformers.aliasToBean(ComItemDto.class))
                .getResultList();
    }
}
