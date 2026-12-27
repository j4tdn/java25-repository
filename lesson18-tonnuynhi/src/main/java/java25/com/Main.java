package java25.com;

import java25.com.entity.Employee;
import java25.com.entity.Item;
import java25.com.repository.Lesson18Repository;
import java25.com.util.JpaUtil;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Lesson18Repository repo = new Lesson18Repository();
        EntityManager em = JpaUtil.getEntityManagerFactory().createEntityManager();

        try {
            System.out.println("=== 1. ITEMS SOLD BY DATE ===");
            List<Object[]> soldItems = repo.findItemsSoldByDate(em, LocalDate.of(2023, 7, 9));
            for (Object[] row : soldItems) {
                System.out.printf("%s | %s | %s%n", row[0], row[1], row[2]);
            }

            System.out.println("=== 2. INVENTORY BY ITEM GROUP ===");
            List<Object[]> inventory = repo.countInventoryByItemGroup(em);
            for (Object[] row : inventory) {
                System.out.printf("%s | %s | %s%n", row[0], row[1], row[2]);
            }

            System.out.println("=== 3. TOP 3 BEST SELLING ITEMS ===");
            List<String> top3 = repo.findTop3BestSellingItemNames(em, 2023);
            top3.forEach(System.out::println);

            System.out.println("=== 4. ITEMS WITH ITEM GROUP ===");
            List<Item> items = repo.findAllItemsFetchGroup(em);
            for (Item i : items) {
                System.out.printf("%d | %s | %s | %s | %s | %s | %s | %d | %s%n",
                        i.getId(), i.getName(), i.getColor(), i.getMaterial(),
                        i.getImage01(), i.getImage02(), i.getLastUpdatedAt(),
                        i.getProviderId(), i.getItemGroup().getName());
            }

            System.out.println("=== 5. EMPLOYEES EARNING MORE THAN MANAGER ===");
            List<Employee> employees = repo.findEmployeesEarningMoreThanManager(em);
            for (Employee e : employees) {
                System.out.printf("%d | %s | %s | %d%n",
                        e.getId(), e.getName(), e.getSalary(), e.getManager().getId());
            }
        } finally {
            em.close();
            JpaUtil.close();
        }
    }
}
