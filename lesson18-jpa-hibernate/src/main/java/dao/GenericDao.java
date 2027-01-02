package dao;

import java.util.function.Consumer;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.NativeQuery;
import org.hibernate.transform.Transformers;

import connection.DbConnection;
import persistence.dto.ItemGroupDto;
import persistence.entity.ItemGroup;

class GenericDao {

	private SessionFactory sessionFactory;

	GenericDao() {
		sessionFactory = DbConnection.getSessionFactory();
	}

	Session openSession() {
		return sessionFactory.openSession();
	}

	Session getCurrentSession() {
		return sessionFactory.getCurrentSession();
	}

	@SuppressWarnings({ "unchecked", "deprecation" })
	<T> NativeQuery<T> createNativeQuery(String sql, Class<T> mappedClass) {
		return openSession()
				.createNativeQuery(sql)
				.setResultTransformer(Transformers.aliasToBean(ItemGroupDto.class));
	}
	
	void executeUpdate(Consumer<Session> consumer) {
		Session session = openSession();
		Transaction transaction = session.beginTransaction();
		try {
			consumer.accept(session);
			transaction.commit();
		} catch (Exception e) {
			transaction.rollback();
			e.printStackTrace();
		}
	}

}
