package jm.task.core.jdbc.dao;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.util.Util;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDaoJDBCImpl implements UserDao {
    public UserDaoJDBCImpl() {

    }

    private static final String CREATE_TABLE_SQL =
            "CREATE TABLE IF NOT EXISTS users (" +
                    "id BIGSERIAL PRIMARY KEY, " +
                    "name VARCHAR(50) NOT NULL, " +
                    "lastName VARCHAR(50) NOT NULL, " +
                    "age SMALLINT" +
                    ")";

    private static final String DROP_TABLE_SQL = "DROP TABLE IF EXISTS users";
    private static final String INSERT_SQL = "INSERT INTO users (name, lastName, age) VALUES (?, ?, ?)";
    private static final String DELETE_BY_ID_SQL = "DELETE FROM users WHERE id = ?";
    private static final String SELECT_ALL_SQL = "SELECT id, name, lastName, age FROM users";
    private static final String TRUNCATE_SQL = "TRUNCATE TABLE users";

@Override
    public void createUsersTable() {
    try (Connection conn = Util.getConnection();
         Statement stmt = conn.createStatement()) {
        stmt.executeUpdate(CREATE_TABLE_SQL);
    } catch (SQLException e) {
        System.err.println("createUsersTable: " + e.getMessage());
    }
    }

    @Override
    public void dropUsersTable() {
    try (Connection conn = Util.getConnection();
    Statement stmt = conn.createStatement()) {
        stmt.executeUpdate(DROP_TABLE_SQL);
    } catch (SQLException e) {
        System.err.println("dropUsersTable: " + e.getMessage());
    }
    }

    @Override
    public void saveUser(String name, String lastName, byte age) {
    try (Connection conn = Util.getConnection();
    PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {
        ps.setString(1, name);
        ps.setString(2, lastName);
        ps.setByte(3, age);
        ps.executeUpdate();
    }catch (SQLException e) {
        System.err.println("saveUser error: " + e.getMessage());
    }
    }

    @Override
    public void removeUserById(long id) {
    try (Connection conn = Util.getConnection();
    PreparedStatement ps = conn.prepareStatement(DELETE_BY_ID_SQL)) {
        ps.setLong(1, id);
        ps.executeUpdate();
    } catch (SQLException e) {
        System.err.println("removeUserById error: " + e.getMessage());
    }
    }

    @Override
    public List<User> getAllUsers() {
    List<User> users = new ArrayList<>();
    try (Connection conn = Util.getConnection();
    Statement stmt = conn.createStatement();
    ResultSet rs = stmt.executeQuery(SELECT_ALL_SQL)) {
        while (rs.next()) {
            User u = new User();
            u.setId(rs.getLong("id"));
            u.setName(rs.getString("name"));
            u.setLastName(rs.getString("lastName"));
            u.setAge(rs.getByte("age"));
            users.add(u);
        }
    } catch (SQLException e) {
        System.err.println("getAllUsers error: " + e.getMessage());
    }
    return users;
    }

    @Override
    public void cleanUsersTable() {
    try (Connection conn = Util.getConnection();
    Statement stmt = conn.createStatement()) {
        stmt.executeUpdate(TRUNCATE_SQL);
    } catch (SQLException e) {
        System.err.println("cleanUsersTable error: " + e.getMessage());
    }
    }
}
