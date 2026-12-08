package jm.task.core.jdbc.util;

import jm.task.core.jdbc.exception.DaoException;
import jm.task.core.jdbc.model.User;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;
import org.hibernate.service.ServiceRegistry;

import java.lang.reflect.Proxy;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public final class Util {


    // реализуйте настройку соеденения с БД
    private Util() {
    }
//    ----------Hibernate-----------

    private static SessionFactory sessionFactory;

    public static SessionFactory getSessionFactory() {
        try {
            if (sessionFactory == null) {
                Configuration configuration = new Configuration();
                Properties settings = new Properties();
                settings.put(Environment.DRIVER, "com.mysql.cj.jdbc.Driver");
                settings.put(Environment.URL, PropertiesUtil.getUrl());
                settings.put(Environment.USER, PropertiesUtil.getUser());
                settings.put(Environment.PASS, PropertiesUtil.getPassword());
                settings.put(Environment.DIALECT, "org.hibernate.dialect.MySQL8Dialect");
                settings.put(Environment.SHOW_SQL, true);
                settings.put(Environment.CURRENT_SESSION_CONTEXT_CLASS, "thread");
               // settings.put(Environment.HBM2DDL_AUTO, "create");

                configuration.setProperties(settings);
                configuration.addAnnotatedClass(User.class);

                ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder()
                        .applySettings(configuration.getProperties()).build();
                sessionFactory = configuration.buildSessionFactory(serviceRegistry);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return sessionFactory;
    }


    //    -----------JDBC------------
    public static Connection open() {
        try {
            return DriverManager.getConnection(
                    PropertiesUtil.getUrl(),
                    PropertiesUtil.getUser(),
                    PropertiesUtil.getPassword());
        } catch (SQLException e) {
            throw new DaoException(e);
        }
    }
}
