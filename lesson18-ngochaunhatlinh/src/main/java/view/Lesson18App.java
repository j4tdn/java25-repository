package view;

import dto.ItemGroupStockDto;
import dto.SoldItemDto;
import entity.Employee;
import entity.Item;
import entity.ItemGroup;
import service.ShoppingService;
import util.JpaUtil;

import java.time.LocalDate;
import java.util.List;

public class Lesson18App {

    public static void main(String[] args) {
        ShoppingService service = new ShoppingService();

        try {
            // Cau 1: Mat hang duoc ban trong ngay bat ky (du lieu mau co ngay 2026-04-18)
            LocalDate saleDate = LocalDate.of(2026, 4, 18);
            System.out.println("=== CAU 1: CAC MAT HANG DUOC BAN NGAY " + saleDate + " ===");
            System.out.printf("%-5s | %-20s | %s%n", "ID", "NAME", "CREATED_TIME");
            System.out.println("--------------------------------------------------");
            List<SoldItemDto> soldItems = service.getItemsSoldOnDate(saleDate);
            if (soldItems.isEmpty()) {
                System.out.println("(Khong co du lieu ban hang trong ngay nay)");
            } else {
                soldItems.forEach(System.out::println);
            }

            // Cau 2: Thong ke so luong ton kho cua moi loai hang
            System.out.println("\n=== CAU 2: SO LUONG MAT HANG TON KHO THEO LOAI ===");
            System.out.printf("%-5s | %-20s | %s%n", "ID", "NAME", "AMOUNT_OF_ITEMS");
            System.out.println("--------------------------------------------------");
            List<ItemGroupStockDto> stocks = service.getStockByItemGroup();
            stocks.forEach(System.out::println);

            // Cau 3: Top 3 mat hang ban nhieu nhat cua nam bat ky (du lieu mau nam 2026)
            int year = 2026;
            System.out.println("\n=== CAU 3: TOP 3 MAT HANG BAN NHIEU NHAT NAM " + year + " ===");
            System.out.println("ITEM_NAME");
            System.out.println("-------------------------");
            List<String> top3Names = service.getTop3BestSellingItemNamesByYear(year);
            if (top3Names.isEmpty()) {
                System.out.println("(Khong co du lieu ban hang trong nam nay)");
            } else {
                top3Names.forEach(System.out::println);
            }

            // Cau 4: Danh sach cac mat hang cua moi loai hang
            System.out.println("\n=== CAU 4: DANH SACH MAT HANG CUA MOI LOAI HANG ===");
            System.out.printf("%-4s | %-15s | %-10s | %-8s | %-6s | %-6s | %-5s | %-12s%n",
                    "ID", "NAME", "BUY_PRICE", "MATERIAL", "COLOR", "SIG_ID", "G_ID", "GROUP_NAME");
            System.out.println("----------------------------------------------------------------------------------");
            List<Item> items = service.getItemsByEachGroup();
            for (Item item : items) {
                ItemGroup group = item.getItemGroup();
                System.out.printf("%-4d | %-15s | %-10s | %-8s | %-6s | %-6s | %-5d | %-12s%n",
                        item.getId(),
                        item.getName(),
                        item.getBuyPrice(),
                        item.getMaterial(),
                        item.getColor(),
                        item.getSubItemGroupId(),
                        group.getId(),
                        group.getName());
            }

            // Cau 5: Nhan vien co muc luong cao hon nguoi quan ly
            System.out.println("\n=== CAU 5: NHAN VIEN CO LUONG CAO HON NGUOI QUAN LY ===");
            System.out.printf("%-11s | %-18s | %-12s | %-10s%n",
                    "EMPLOYEE_ID", "NAME", "SALARY", "MANAGER_ID");
            System.out.println("-------------------------------------------------------------");
            List<Employee> employees = service.getEmployeesEarningMoreThanManager();
            if (employees.isEmpty()) {
                System.out.println("(Khong co nhan vien nao co luong cao hon nguoi quan ly)");
            } else {
                for (Employee emp : employees) {
                    System.out.printf("%-11d | %-18s | %-12s | %-10d%n",
                            emp.getId(),
                            emp.getName(),
                            emp.getSalary(),
                            emp.getManager().getId());
                }
            }
        } finally {
            JpaUtil.closeFactory();
        }
    }
}
