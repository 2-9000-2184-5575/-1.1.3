package jm.task.core.jdbc.dao;

import jm.task.core.jdbc.exception.DaoException;
import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.util.Util;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDaoJDBCImpl implements UserDao {

    private static final UserDaoJDBCImpl INSTANCE = new UserDaoJDBCImpl();
    public static final String REMOVE_USER_SQL = """
            DELETE FROM User 
            WHERE id = ?
            """;
    public static final String SAVE_USER_SQL = """
            INSERT INTO User (name, lastName, age)
            VALUES (?, ?, ?)
            """;
    public static final String GET_All_USER_SQL = """
                SELECT id,
                       name,
                       lastName,
                       age
                FROM User
            """;
    public static final String CREATE_USER_TABLE_SQL = """
            CREATE TABLE IF NOT EXISTS User (
                id BIGINT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(50),
                lastName VARCHAR(50),
                age TINYINT
            )
            """;
    public static final String DROP_USERS_TABLE_SQL = """
            DROP TABLE IF EXISTS User
            """;
    public static final String CLEAN_USERS_TABLE_SQL = """
            TRUNCATE TABLE User
            """;

    public static UserDaoJDBCImpl getInstance() {
        return INSTANCE;
    }

    public UserDaoJDBCImpl() {
    }


    public void createUsersTable() {
        try (var connection = Util.get();
             var preparedStatement = connection.prepareStatement(CREATE_USER_TABLE_SQL)) {
            var i = preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException(e);
        }

    }

    public void dropUsersTable() {
        try (var connection = Util.get();
             var preparedStatement = connection.prepareStatement(DROP_USERS_TABLE_SQL)) {
            var i = preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException(e);
        }

    }

    public void saveUser(String name, String lastName, byte age) {
        try (var connection = Util.get();
             var preparedStatement = connection.prepareStatement(SAVE_USER_SQL, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, lastName);
            preparedStatement.setByte(3, age);
            preparedStatement.executeUpdate();
            //var generatedKeys = preparedStatement.getGeneratedKeys();

        } catch (SQLException e) {
            throw new DaoException(e);
        }

    }

    public void removeUserById(long id) {
        try (var connection = Util.get();
             var preparedStatement = connection.prepareStatement(REMOVE_USER_SQL)) {
            preparedStatement.setLong(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException(e);
        }


    }

    public List<User> getAllUsers() {
        try (var connection = Util.get();
             var preparedStatement = connection.prepareStatement(GET_All_USER_SQL)) {
            var resultSet = preparedStatement.executeQuery();
            List<User> userList = new ArrayList<>();
            User user = null;
            while (resultSet.next()) {
                userList.add(buildUser(resultSet));
            }
            return userList;
        } catch (SQLException e) {
            throw new DaoException(e);
        }
    }

    private User buildUser(ResultSet resultSet) throws SQLException {
        return new User(
                //resultSet.getLong("id"),
                resultSet.getString("name"),
                resultSet.getString("lastName"),
                resultSet.getByte("age")
        );

    }

    public void cleanUsersTable() {
        try (var connection = Util.get();
             var preparedStatement = connection.prepareStatement(CLEAN_USERS_TABLE_SQL)) {
            var i = preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException(e);

        }

    }
}
