package dao;

import dao.model.Apartment;
import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String baseUrl = "jdbc:mysql://localhost:3306/?serverTimezone=Europe/Kiev";
        String dbName = "apartmentdb";
        String user = "root";
        String password = "Motia1505!";

        try (Connection conn = DriverManager.getConnection(baseUrl, user, password)) {

            // 1️⃣ Создаём базу, если нет
            try (Statement st = conn.createStatement()) {
                st.executeUpdate("CREATE DATABASE IF NOT EXISTS " + dbName);
                System.out.println("✅ Database checked/created: " + dbName);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return;
        }

        String url = "jdbc:mysql://localhost:3306/" + dbName + "?serverTimezone=Europe/Kiev";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {

            try (Statement st = conn.createStatement()) {
                st.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS apartments (
                        id INT PRIMARY KEY AUTO_INCREMENT,
                        district VARCHAR(100) NOT NULL,
                        address VARCHAR(200) NOT NULL,
                        area DOUBLE NOT NULL,
                        rooms INT NOT NULL,
                        price DOUBLE NOT NULL
                    )
                """);
                System.out.println("Table checked/created: apartments");
            }

            ApartmentDAO dao = new ApartmentDAO(conn);
            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.println("\n=== Apartment DB Menu ===");
                System.out.println("1: Add apartment");
                System.out.println("2: View all apartments");
                System.out.println("3: Delete apartment");
                System.out.println("4: Find by price range");
                System.out.println("5: Find by area greater than X");
                System.out.println("0: Exit");
                System.out.print("-> ");

                switch (sc.nextLine()) {
                    case "1" -> {
                        System.out.print("District: ");
                        String district = sc.nextLine();
                        System.out.print("Address: ");
                        String address = sc.nextLine();
                        System.out.print("Area: ");
                        double area = Double.parseDouble(sc.nextLine());
                        System.out.print("Rooms: ");
                        int rooms = Integer.parseInt(sc.nextLine());
                        System.out.print("Price: ");
                        double price = Double.parseDouble(sc.nextLine());

                        dao.insert(new Apartment(district, address, area, rooms, price));
                        System.out.println("Apartment added!");
                    }
                    case "2" -> dao.getAll().forEach(System.out::println);
                    case "3" -> {
                        System.out.print("Enter id to delete: ");
                        dao.delete(Integer.parseInt(sc.nextLine()));
                        System.out.println("Apartment deleted.");
                    }
                    case "4" -> {
                        System.out.print("Min price: ");
                        double min = Double.parseDouble(sc.nextLine());
                        System.out.print("Max price: ");
                        double max = Double.parseDouble(sc.nextLine());
                        dao.getByPrice(min, max).forEach(System.out::println);
                    }
                    case "5" -> {
                        System.out.print("Min area: ");
                        double minArea = Double.parseDouble(sc.nextLine());
                        dao.getByArea(minArea).forEach(System.out::println);
                    }
                    case "0" -> {
                        System.out.println("Bye!");
                        return;
                    }
                    default -> System.out.println("Unknown command!");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}