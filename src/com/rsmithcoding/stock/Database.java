package com.rsmithcoding.stock;

import java.sql.*;

public class Database {

    private static final String url = "jdbc:sqlite:stock.db";

    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(url);
    }

    public void dbSetup() throws SQLException {

        try (Connection conn = DriverManager.getConnection(url)){

            createTables(conn);
            createStock(conn);
        }
        catch(SQLException e) {
            System.err.println("Database Error: " + e.getMessage());
        }

    }

    public void createTables(Connection conn) throws SQLException {

        String createProductSql = """
                CREATE TABLE IF NOT EXISTS product(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL UNIQUE,
                price REAL NOT NULL,
                quantity INTEGER NOT NULL,
                reorder INTEGER NOT NULL);
               """;

        String createHistorySql = """
                CREATE TABLE IF NOT EXISTS history(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                date TEXT NOT NULL,
                status TEXT NOT NULL,
                name TEXT NOT NULL UNIQUE,
                price REAL NOT NULL,
                quantity INTEGER NOT NULL);
                """;

        try (Statement statement = conn.createStatement()){
            statement.execute(createProductSql);
            statement.execute(createHistorySql);
        }
    }

    public void createStock(Connection conn) throws SQLException {

        String sql = "SELECT COUNT(*) FROM product;";

        try (Statement statement = conn.createStatement()){
            ResultSet rs = statement.executeQuery(sql);

            if(rs.next()) {
                insertproduct(conn, "pens", 0.80, 50, 20);
                insertproduct(conn, "notebooks", 2.50, 15, 10);
                insertproduct(conn, "staplers", 6.00, 4, 5);
            }

        }
    }

    public void insertproduct(Connection conn, String name, double price, int quantity, int reorder) throws SQLException {

        String sql = "INSERT INTO product(name, price, quantity, reorder) VALUES (?, ?, ?, ?);";
        try (PreparedStatement statement = conn.prepareStatement(sql)){
            statement.setString(1, name);
            statement.setDouble(2, price);
            statement.setInt(3, quantity);
            statement.setInt(4, reorder);
            statement.executeUpdate();
        }

    }



}
