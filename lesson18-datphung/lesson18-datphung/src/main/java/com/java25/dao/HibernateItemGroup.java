package com.java25.dao;

import com.java25.persistence.dto.ItemGroupDto;
import org.hibernate.transform.Transformers;
import org.hibernate.type.StandardBasicTypes;

import java.util.List;

public class HibernateItemGroup extends GenericDao implements ItemGroupDao {
    private final String Q_STATISTIC_INVENTORY = "SELECT ig.C02_ITEM_GROUP_ID AS ID, ig.C02_ITEM_GROUP_NAME AS NAME, SUM(it.C14_AMOUNT) AS AMOUNT_OF_ITEMS\n" +
            "    FROM T02_ITEM_GROUP ig\n" +
            "    LEFT JOIN T01_ITEM i ON i.C01_ITEM_GROUP_ID = ig.C02_ITEM_GROUP_ID\n" +
            "    LEFT JOIN T14_ITEM_DETAIL it ON i.C01_ITEM_ID = it.C14_ITEM_ID\n" +
            "    GROUP BY ig.C02_ITEM_GROUP_ID, ig.C02_ITEM_GROUP_NAME\n" +
            "ORDER BY  ID ;";

    @Override
    public List<ItemGroupDto> statisticInventory() {
        return openSession().createNativeQuery(Q_STATISTIC_INVENTORY, ItemGroupDto.class)
                .addScalar("ID", StandardBasicTypes.LONG)
                .addScalar("NAME", StandardBasicTypes.STRING)
                .addScalar("AMOUNT_OF_ITEMS", StandardBasicTypes.INTEGER)
                .setResultListTransformer(Transformers.aliasToBean(ItemGroupDto.class))
                .getResultList();
    }
}
