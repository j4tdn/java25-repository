package com.java25.dao;

import com.java25.connection.DbConnection;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class GenericDao {

    private final SessionFactory sessionFactory;

    public GenericDao() {
        sessionFactory = DbConnection.getConnection();
    }

    Session openSession() {
        return sessionFactory.openSession();
    }

    Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }

}
