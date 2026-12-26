package com.java25.service;

import com.java25.persistence.dto.ComItemDto;
import com.java25.persistence.dto.ItemDto;
import com.java25.persistence.dto.TopItemDto;

import java.time.LocalDate;
import java.util.List;

public interface ItemService {
    List<ItemDto> findItemSoldByDate(LocalDate date);
    List<TopItemDto> findTopSoldItem(int year);

    List<ComItemDto> getComplexQuery();
}
