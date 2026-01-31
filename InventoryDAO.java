package com.inventory.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.inventory.model.InventoryForm;
import com.inventory.util.InventoryUtil;

public class InventoryDAO {

    public List<InventoryForm> searchInventory(
            String q, String category, Double minPrice, Double maxPrice) {

        List<InventoryForm> list = new ArrayList<>();

        StringBuilder sql = new StringBuilder(
                "SELECT * FROM inventory WHERE 1=1 ");

        if (q != null && !q.isEmpty()) {
            sql.append(" AND LOWER(product_name) LIKE ?");
        }
        if (category != null && !category.isEmpty()) {
            sql.append(" AND category = ?");
        }
        if (minPrice != null) {
            sql.append(" AND price >= ?");
        }
        if (maxPrice != null) {
            sql.append(" AND price <= ?");
        }

        try (Connection con = InventoryUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql.toString())) {

            int index = 1;

            if (q != null && !q.isEmpty()) {
                ps.setString(index++, "%" + q.toLowerCase() + "%");
            }
            if (category != null && !category.isEmpty()) {
                ps.setString(index++, category);
            }
            if (minPrice != null) {
                ps.setDouble(index++, minPrice);
            }
            if (maxPrice != null) {
                ps.setDouble(index++, maxPrice);
            }

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                InventoryForm inv = new InventoryForm();
                inv.setId(rs.getInt("id"));
                inv.setProductName(rs.getString("product_name"));
                inv.setCategory(rs.getString("category"));
                inv.setPrice(rs.getDouble("price"));
                list.add(inv);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
