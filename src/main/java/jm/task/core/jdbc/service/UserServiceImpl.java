package jm.task.core.jdbc.service;

import jm.task.core.jdbc.dao.UserDaoJDBCImpl;
import jm.task.core.jdbc.model.User;

import java.util.List;

public class UserServiceImpl implements UserService {


    public void createUsersTable() {
        var instance = UserDaoJDBCImpl.getInstance();
        instance.createUsersTable();

    }

    public void dropUsersTable() {
        var instance = UserDaoJDBCImpl.getInstance();
        instance.dropUsersTable();
    }

    public void saveUser(String name, String lastName, byte age) {
        var instance = UserDaoJDBCImpl.getInstance();
        instance.saveUser(name, lastName, age);

    }

    public void removeUserById(long id) {
        var instance = UserDaoJDBCImpl.getInstance();
        instance.removeUserById(id);
    }

    public List<User> getAllUsers() {
        var instance = UserDaoJDBCImpl.getInstance();
        return instance.getAllUsers();
    }

    public void cleanUsersTable() {
        var instance = UserDaoJDBCImpl.getInstance();
        instance.cleanUsersTable();

    }
}
