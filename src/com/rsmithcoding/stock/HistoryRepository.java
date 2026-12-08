package com.rsmithcoding.stock;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class HistoryRepository {

    public List<HistoryItem> findAll() throws SQLException {

        String sql = "SELECT * FROM history";
        List<HistoryItem> items =new ArrayList<>();

        try (Connection conn = Database.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()){
            while(rs.next()) {
                items.add(new HistoryItem(
                LocalDateTime.parse(rs.getString("date")),
                rs.getString("status"),
                rs.getString("name"),
                rs.getDouble("price"),
                rs.getInt("quantity")));
            }
        }
        return items;
    }
    public void addHistoryItem(HistoryItem item) throws SQLException {

        String sql = "INSERT INTO history(date, status, name, price, quantity) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();PreparedStatement statement = conn.prepareStatement(sql)) {

            statement.setString(1, item.getDate().toString());
            statement.setString(2, item.getStatus());
            statement.setString(3,item.getName());
            statement.setDouble(4, item.getPrice());
            statement.setInt(5, item.getQuantity());
            statement.executeUpdate();
        }
    }
}
