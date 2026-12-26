package service;

import dao.ShoppingDao;
import dto.ItemGroupStockDto;
import dto.SoldItemDto;
import entity.Employee;
import entity.Item;

import java.time.LocalDate;
import java.util.List;

public class ShoppingService {

    private final ShoppingDao shoppingDao;

    public ShoppingService() {
        this.shoppingDao = new ShoppingDao();
    }

    public List<SoldItemDto> getItemsSoldOnDate(LocalDate saleDate) {
        return shoppingDao.findItemsSoldOnDate(saleDate);
    }

    public List<ItemGroupStockDto> getStockByItemGroup() {
        return shoppingDao.countStockByItemGroup();
    }

    public List<String> getTop3BestSellingItemNamesByYear(int year) {
        return shoppingDao.findTop3BestSellingItemNamesByYear(year);
    }

    public List<Item> getItemsByEachGroup() {
        return shoppingDao.findItemsByEachGroup();
    }

    public List<Employee> getEmployeesEarningMoreThanManager() {
        return shoppingDao.findEmployeesEarningMoreThanManager();
    }
}
