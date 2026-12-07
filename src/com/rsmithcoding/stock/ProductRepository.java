package com.rsmithcoding.stock;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductRepository {

    public Product findByName(String name) throws SQLException {

        String sql = "SELECT * FROM product WHERE name = ?";

        try (Connection conn = Database.getConnection(); PreparedStatement statement = conn.prepareStatement(sql)){

            statement.setString(1, name);

            try (ResultSet rs = statement.executeQuery()){
                if (rs.next()) {
                    return new Product(
                    rs.getString("name"),
                    rs.getDouble("price"),
                    rs.getInt("quantity"),
                    rs.getInt("reorder"));
                }
            }
        }
        return null;
    }

    public List<Product> findAll() throws SQLException {

        String sql = "SELECT * FROM product";
        List<Product> products = new ArrayList<>();

        try (Connection conn = Database.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()){
            while (rs.next()) {
                products.add(new Product(
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getInt("quantity"),
                        rs.getInt("reorder")));
            }
        }
        return products;
    }

    public void addProduct(Product product) throws SQLException {

        String sql = "INSERT INTO product(name, price, quantity, reorder) VALUES (?, ?, ?, ?);";

        try (Connection conn = Database.getConnection(); PreparedStatement statement = conn.prepareStatement(sql)){

            statement.setString(1, product.getName());
            statement.setDouble(2, product.getPrice());
            statement.setInt(3, product.getQuantity());
            statement.setInt(4, product.getReorder());
            statement.executeUpdate();
        }
    }
    public void updateQuantity(Product product) throws SQLException {
        String sql = "UPDATE product SET quantity = ? WHERE name = ?;";

        try (Connection conn = Database.getConnection(); PreparedStatement statement = conn.prepareStatement(sql)){

            statement.setInt(1, product.getQuantity());
            statement.setString(2, product.getName());
            statement.executeUpdate();
        }
    }
}
