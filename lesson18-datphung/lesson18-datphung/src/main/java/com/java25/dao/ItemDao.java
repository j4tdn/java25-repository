package com.java25.dao;

import com.java25.persistence.dto.ComItemDto;
import com.java25.persistence.dto.ItemDto;
import com.java25.persistence.dto.TopItemDto;

import java.time.LocalDate;
import java.util.List;

public interface ItemDao {
    List<ItemDto> findItemSoldByDate(LocalDate orderDate);

    List<TopItemDto> findTopSoldItem(int year);

    List<ComItemDto> getComplexQuery();
}
