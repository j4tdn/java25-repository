package com.java25.dao;

import com.java25.persistence.dto.ItemGroupDto;

import java.util.List;

public interface ItemGroupDao {
    List<ItemGroupDto> statisticInventory();
}
