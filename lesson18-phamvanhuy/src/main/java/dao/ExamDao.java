package dao;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.Session;

import connection.DbConnection;
import dto.ItemGroupStockDto;
import dto.SoldItemDto;

public class ExamDao {

	public List<SoldItemDto> getSoldItemsByDate(LocalDate saleDate) {
		LocalDateTime startOfDay = saleDate.atStartOfDay();
		LocalDateTime nextDay = saleDate.plusDays(1).atStartOfDay();

		String hql = "SELECT DISTINCT new dto.SoldItemDto(i.id, i.name, o.orderDate) "
				+ "FROM OrderDetail od "
				+ "JOIN od.order o "
				+ "JOIN od.itemDetail idt "
				+ "JOIN idt.item i "
				+ "WHERE o.orderDate >= :startOfDay AND o.orderDate < :nextDay "
				+ "ORDER BY o.orderDate DESC, i.id ASC";

		try (Session session = DbConnection.getSessionFactory().openSession()) {
			return session.createQuery(hql, SoldItemDto.class)
					.setParameter("startOfDay", startOfDay)
					.setParameter("nextDay", nextDay)
					.getResultList();
		}
	}

	public List<ItemGroupStockDto> getStockByItemGroup() {
		String hql = "SELECT new dto.ItemGroupStockDto("
				+ "COALESCE(ig1.id, ig2.id), "
				+ "COALESCE(ig1.name, ig2.name), "
				+ "SUM(idt.amount)) "
				+ "FROM ItemDetail idt "
				+ "JOIN idt.item i "
				+ "LEFT JOIN i.itemGroup ig1 "
				+ "LEFT JOIN i.subItemGroup sig "
				+ "LEFT JOIN sig.itemGroup ig2 "
				+ "WHERE ig1.id IS NOT NULL OR ig2.id IS NOT NULL "
				+ "GROUP BY COALESCE(ig1.id, ig2.id), COALESCE(ig1.name, ig2.name) "
				+ "ORDER BY COALESCE(ig1.id, ig2.id) ASC";

		try (Session session = DbConnection.getSessionFactory().openSession()) {
			return session.createQuery(hql, ItemGroupStockDto.class).getResultList();
		}
	}

	public List<String> getTop3BestSellingItemsByYear(int year) {
		LocalDateTime startOfYear = LocalDate.of(year, 1, 1).atStartOfDay();
		LocalDateTime nextYear = LocalDate.of(year + 1, 1, 1).atStartOfDay();

		String hql = "SELECT i.name "
				+ "FROM OrderDetail od "
				+ "JOIN od.order o "
				+ "JOIN od.itemDetail idt "
				+ "JOIN idt.item i "
				+ "WHERE o.orderDate >= :startOfYear AND o.orderDate < :nextYear "
				+ "GROUP BY i.id, i.name "
				+ "ORDER BY SUM(od.quantity) DESC, i.id DESC";

		try (Session session = DbConnection.getSessionFactory().openSession()) {
			return session.createQuery(hql, String.class)
					.setParameter("startOfYear", startOfYear)
					.setParameter("nextYear", nextYear)
					.setMaxResults(3)
					.getResultList();
		}
	}
}
