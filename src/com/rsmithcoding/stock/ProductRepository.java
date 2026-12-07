package com.rsmithcoding.stock;

import java.sql.Connection;
import java.sql.SQLException;

public class ProductRepository {

    public Product findByName(String name) throws SQLException {

        try (Connection conn = Database.getConnection()) {

        }

    }
}
