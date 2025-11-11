package dao;

import dao.model.Apartment;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ApartmentDAO extends AbstractDAO<Apartment> {

    public ApartmentDAO(Connection connection) {
        super(connection);
    }

    @Override
    public void insert(Apartment a) throws SQLException {
        String sql = "INSERT INTO apartments (district, address, area, rooms, price) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, a.getDistrict());
            ps.setString(2, a.getAddress());
            ps.setDouble(3, a.getArea());
            ps.setInt(4, a.getRooms());
            ps.setDouble(5, a.getPrice());
            ps.executeUpdate();
        }
    }

    @Override
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM apartments WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    @Override
    public List<Apartment> getAll() throws SQLException {
        List<Apartment> list = new ArrayList<>();
        String sql = "SELECT * FROM apartments";
        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Apartment a = new Apartment();
                a.setId(rs.getInt("id"));
                a.setDistrict(rs.getString("district"));
                a.setAddress(rs.getString("address"));
                a.setArea(rs.getDouble("area"));
                a.setRooms(rs.getInt("rooms"));
                a.setPrice(rs.getDouble("price"));
                list.add(a);
            }
        }
        return list;
    }

    public List<Apartment> getByPrice(double min, double max) throws SQLException {
        List<Apartment> list = new ArrayList<>();
        String sql = "SELECT * FROM apartments WHERE price BETWEEN ? AND ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setDouble(1, min);
            ps.setDouble(2, max);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Apartment a = new Apartment();
                a.setId(rs.getInt("id"));
                a.setDistrict(rs.getString("district"));
                a.setAddress(rs.getString("address"));
                a.setArea(rs.getDouble("area"));
                a.setRooms(rs.getInt("rooms"));
                a.setPrice(rs.getDouble("price"));
                list.add(a);
            }
        }
        return list;
    }

    public List<Apartment> getByArea(double minArea) throws SQLException {
        List<Apartment> list = new ArrayList<>();
        String sql = "SELECT * FROM apartments WHERE area > ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setDouble(1, minArea);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Apartment a = new Apartment();
                a.setId(rs.getInt("id"));
                a.setDistrict(rs.getString("district"));
                a.setAddress(rs.getString("address"));
                a.setArea(rs.getDouble("area"));
                a.setRooms(rs.getInt("rooms"));
                a.setPrice(rs.getDouble("price"));
                list.add(a);
            }
        }
        return list;
    }
}