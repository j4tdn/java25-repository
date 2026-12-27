package java25.com.repository;

import java25.com.entity.Employee;
import java25.com.entity.Item;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.util.List;

public class Lesson18Repository {

    // 1. Mặt hàng được bán trong ngày bất kỳ, sắp xếp CREATED_TIME DESC, ID ASC
    public List<Object[]> findItemsSoldByDate(EntityManager em, LocalDate date) {
        String jpql = """
            SELECT DISTINCT i.id, i.name, i.createdTime
            FROM OrderDetail od
            JOIN od.order o
            JOIN od.item i
            WHERE FUNCTION('DATE', o.createdAt) = :targetDate
            ORDER BY i.createdTime DESC, i.id ASC
        """;
        return em.createQuery(jpql, Object[].class)
                 .setParameter("targetDate", date)
                 .getResultList();
    }

    // 2. Thống kê số lượng tồn kho theo loại hàng
    public List<Object[]> countInventoryByItemGroup(EntityManager em) {
        String jpql = """
            SELECT ig.id, ig.name, COALESCE(SUM(i.quantity), 0)
            FROM ItemGroup ig
            LEFT JOIN ig.items i
            GROUP BY ig.id, ig.name
            ORDER BY ig.id ASC
        """;
        return em.createQuery(jpql, Object[].class)
                 .getResultList();
    }

    // 3. Top 3 mặt hàng bán nhiều nhất theo năm; nếu bằng số lượng ưu tiên ID lớn hơn
    public List<String> findTop3BestSellingItemNames(EntityManager em, int year) {
        String jpql = """
            SELECT i.name
            FROM OrderDetail od
            JOIN od.order o
            JOIN od.item i
            WHERE FUNCTION('YEAR', o.createdAt) = :year
            GROUP BY i.id, i.name
            ORDER BY SUM(od.quantity) DESC, i.id DESC
        """;
        return em.createQuery(jpql, String.class)
                 .setParameter("year", year)
                 .setMaxResults(3)
                 .getResultList();
    }

    // 4. Danh sách mặt hàng kèm thông tin loại hàng
    public List<Item> findAllItemsFetchGroup(EntityManager em) {
        String jpql = """
            SELECT i
            FROM Item i
            JOIN FETCH i.itemGroup ig
            ORDER BY ig.id ASC, i.id ASC
        """;
        return em.createQuery(jpql, Item.class)
                 .getResultList();
    }

    // 5. Nhân viên có lương cao hơn người quản lý
    public List<Employee> findEmployeesEarningMoreThanManager(EntityManager em) {
        String jpql = """
            SELECT e
            FROM Employee e
            JOIN e.manager m
            WHERE e.salary > m.salary
            ORDER BY e.id ASC
        """;
        return em.createQuery(jpql, Employee.class)
                 .getResultList();
    }
}
