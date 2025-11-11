package dao;

import java.sql.*;
import java.util.List;

public abstract class AbstractDAO<T> {
    protected Connection connection;

    public AbstractDAO(Connection connection) {
        this.connection = connection;
    }

    public abstract void insert(T entity) throws SQLException;
    public abstract void delete(int id) throws SQLException;
    public abstract List<T> getAll() throws SQLException;
}