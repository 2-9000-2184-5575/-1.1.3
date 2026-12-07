package jm.task.core.jdbc.util;

import jm.task.core.jdbc.exception.DaoException;

import java.lang.reflect.Proxy;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public final class Util {
    // реализуйте настройку соеденения с БД
    private Util() {
    }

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
