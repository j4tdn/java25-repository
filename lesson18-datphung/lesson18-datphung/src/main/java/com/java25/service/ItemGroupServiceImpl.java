package com.java25.service;

import com.java25.dao.HibernateItemGroup;
import com.java25.dao.ItemGroupDao;
import com.java25.persistence.dto.ItemGroupDto;

import java.util.List;

public class ItemGroupServiceImpl implements ItemGroupService{
    private final ItemGroupDao itemGroupDao;

    public ItemGroupServiceImpl(){
        itemGroupDao = new HibernateItemGroup();
    }

    @Override
    public List<ItemGroupDto> statisticInventory() {
        return itemGroupDao.statisticInventory();
    }
}
