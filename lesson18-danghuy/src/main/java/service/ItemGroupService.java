package service;

import java.util.List;

import persistence.ItemGroupStock;

public interface ItemGroupService {

	List<ItemGroupStock> getStockByGroup();

}