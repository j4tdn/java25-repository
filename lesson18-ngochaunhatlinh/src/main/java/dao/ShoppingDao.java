package dao;

import dto.ItemGroupStockDto;
import dto.SoldItemDto;
import entity.Employee;
import entity.Item;
import jakarta.persistence.EntityManager;
import util.JpaUtil;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class ShoppingDao {

    /**
     * Cau 1: Liet ke cac mat hang duoc ban trong ngay bat ky.
     * Sap xep theo CREATED_TIME desc, ID asc.
     */
    public List<SoldItemDto> findItemsSoldOnDate(LocalDate saleDate) {
        LocalDateTime startOfDay = saleDate.atStartOfDay();
        LocalDateTime nextDay = saleDate.plusDays(1).atStartOfDay();

        EntityManager em = JpaUtil.getEntityManager();
        try {
            String jpql = """
                    SELECT DISTINCT new dto.SoldItemDto(i.id, i.name, o.orderDate)
                    FROM OrderDetail od
                    JOIN od.order o
                    JOIN od.itemDetail idet
                    JOIN idet.item i
                    WHERE o.orderDate >= :startOfDay AND o.orderDate < :nextDay
                    ORDER BY o.orderDate DESC, i.id ASC
                    """;
            return em.createQuery(jpql, SoldItemDto.class)
                    .setParameter("startOfDay", startOfDay)
                    .setParameter("nextDay", nextDay)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Cau 2: Thong ke so luong mat hang dang ton kho cua moi loai hang.
     */
    public List<ItemGroupStockDto> countStockByItemGroup() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            String jpql = """
                    SELECT new dto.ItemGroupStockDto(g.id, g.name, COALESCE(SUM(idet.amount), 0L))
                    FROM ItemGroup g
                    LEFT JOIN g.items i
                    LEFT JOIN i.itemDetails idet
                    GROUP BY g.id, g.name
                    ORDER BY g.id ASC
                    """;
            return em.createQuery(jpql, ItemGroupStockDto.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Cau 3: Liet ke top 3 mat hang duoc ban nhieu nhat cua nam bat ky.
     * Neu bang so luong, chon mat hang co ma mat hang lon hon.
     * Ket qua tra ve List<String> chua ten cac mat hang.
     */
    public List<String> findTop3BestSellingItemNamesByYear(int year) {
        LocalDateTime startOfYear = LocalDate.of(year, 1, 1).atStartOfDay();
        LocalDateTime startOfNextYear = LocalDate.of(year + 1, 1, 1).atStartOfDay();

        EntityManager em = JpaUtil.getEntityManager();
        try {
            String jpql = """
                    SELECT i.name
                    FROM OrderDetail od
                    JOIN od.order o
                    JOIN od.itemDetail idet
                    JOIN idet.item i
                    WHERE o.orderDate >= :startOfYear AND o.orderDate < :startOfNextYear
                    GROUP BY i.id, i.name
                    ORDER BY SUM(od.amount) DESC, i.id DESC
                    """;
            return em.createQuery(jpql, String.class)
                    .setParameter("startOfYear", startOfYear)
                    .setParameter("startOfNextYear", startOfNextYear)
                    .setMaxResults(3)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Cau 4: Liet ke danh sach cac mat hang cua moi loai hang.
     */
    public List<Item> findItemsByEachGroup() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            String jpql = """
                    SELECT i
                    FROM Item i
                    JOIN FETCH i.itemGroup g
                    ORDER BY g.id ASC, i.id ASC
                    """;
            return em.createQuery(jpql, Item.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Cau 5: Liet ke thong tin cac nhan vien co muc luong cao hon nguoi quan ly.
     */
    public List<Employee> findEmployeesEarningMoreThanManager() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            String jpql = """
                    SELECT e
                    FROM Employee e
                    JOIN FETCH e.manager m
                    WHERE e.salary > m.salary
                    ORDER BY e.id ASC
                    """;
            return em.createQuery(jpql, Employee.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}
