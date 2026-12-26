package com.java25.service;

import com.java25.dao.HibernateItemDao;
import com.java25.dao.ItemDao;
import com.java25.persistence.dto.ComItemDto;
import com.java25.persistence.dto.ItemDto;
import com.java25.persistence.dto.TopItemDto;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public class ItemServiceImpl implements ItemService{
    private final ItemDao itemDao;

    public ItemServiceImpl() {
        itemDao = new HibernateItemDao();
    }

    @Override
    public List<ItemDto> findItemSoldByDate(LocalDate date) {
        Objects.requireNonNull(date, "Date is required");
        return itemDao.findItemSoldByDate(date);
    }

    @Override
    public List<TopItemDto> findTopSoldItem(int year) {
        return itemDao.findTopSoldItem(year);
    }

    @Override
    public List<ComItemDto> getComplexQuery() {
        return itemDao.getComplexQuery();
    }
}
