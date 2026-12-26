package dao;

import java.util.List;

import persistence.ItemGroupStock;

public interface ItemGroupDao {
	
	List<ItemGroupStock> getStockByGroup();
	
}