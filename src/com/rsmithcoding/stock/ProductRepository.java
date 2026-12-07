package com.rsmithcoding.stock;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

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
}
