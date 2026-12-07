package com.example.module7.dao.impl;

import com.example.module7.config.DatabaseConnection;
import com.example.module7.dao.SaleDao;
import com.example.module7.model.Sale;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.sql.*;

public class SaleDaoImpl implements SaleDao {
    @Override
    public void addSale(Sale sale) {
        String query = "INSERT INTO sales (quantity, total_price, sale_date, customer_id, book_id) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, sale.getQuantity());
            pstmt.setDouble(2, sale.getTotalPrice());
            pstmt.setDate(3, Date.valueOf(sale.getSaleDate()));
            pstmt.setInt(4, sale.getCustomerId());
            pstmt.setInt(5, sale.getBookId());
            pstmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public ObservableList<Sale> findAllSales() {
        ObservableList<Sale> list = FXCollections.observableArrayList();
        String query = "SELECT s.*, b.price, b.title, c.email FROM sales s " +
                "JOIN books b ON s.book_id = b.book_id " +
                "JOIN customers c ON s.customer_id = c.customer_id";
        try (Connection conn = DatabaseConnection.getConnection(); Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                list.add(new Sale(
                        rs.getInt("sale_id"), rs.getInt("quantity"), rs.getDouble("price"),
                        rs.getDouble("total_price"), rs.getDate("sale_date").toLocalDate(),
                        rs.getInt("customer_id"), rs.getInt("book_id"),
                        rs.getString("title"), rs.getString("email")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void updateSale(Sale sale) {
        String query = "UPDATE sales SET quantity = ?, total_price = ?, sale_date = ?, customer_id = ?, book_id = ? WHERE sale_id = ?";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, sale.getQuantity());
            pstmt.setDouble(2, sale.getTotalPrice());
            pstmt.setDate(3, Date.valueOf(sale.getSaleDate()));
            pstmt.setInt(4, sale.getCustomerId());
            pstmt.setInt(5, sale.getBookId());
            pstmt.setInt(6, sale.getSaleId());
            pstmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void deleteSale(int saleId) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement("DELETE FROM sales WHERE sale_id = ?")) {
            pstmt.setInt(1, saleId);
            pstmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}