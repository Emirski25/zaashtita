package com.mycompany.laptopservice;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RepairOrderRepository {

    public void addOrder(RepairOrder order) {
        String sql = "INSERT INTO repair_orders (customer_name, laptop_model, problem_description, status) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, order.getCustomerName());
            stmt.setString(2, order.getLaptopModel());
            stmt.setString(3, order.getProblemDescription());
            stmt.setString(4, order.getStatus());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Грешка при добавяне на заявка: " + e.getMessage(), e);
        }
    }

    public List<RepairOrder> getAllOrders() {
        String sql = "SELECT id, customer_name, laptop_model, problem_description, status FROM repair_orders ORDER BY id DESC";
        List<RepairOrder> orders = new ArrayList<>();

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                orders.add(mapRowToOrder(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Грешка при зареждане на заявките: " + e.getMessage(), e);
        }
        return orders;
    }

    public List<RepairOrder> searchOrders(String searchText, String statusFilter) {
        StringBuilder sql = new StringBuilder(
                "SELECT id, customer_name, laptop_model, problem_description, status FROM repair_orders WHERE 1=1"
        );
        List<Object> params = new ArrayList<>();

        if (searchText != null && !searchText.trim().isEmpty()) {
            sql.append(" AND (LOWER(customer_name) LIKE LOWER(?) OR LOWER(laptop_model) LIKE LOWER(?) OR LOWER(problem_description) LIKE LOWER(?))");
            String pattern = "%" + searchText.trim() + "%";
            params.add(pattern);
            params.add(pattern);
            params.add(pattern);
        }

        if (statusFilter != null && !statusFilter.trim().isEmpty() && !"Всички".equals(statusFilter.trim())) {
            sql.append(" AND status = ?");
            params.add(statusFilter.trim());
        }

        sql.append(" ORDER BY id DESC");

        List<RepairOrder> orders = new ArrayList<>();
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    orders.add(mapRowToOrder(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Грешка при търсене на заявки: " + e.getMessage(), e);
        }
        return orders;
    }

    public void updateStatus(int id, String newStatus) {
        String sql = "UPDATE repair_orders SET status = ? WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, newStatus);
            stmt.setInt(2, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Грешка при смяна на статус: " + e.getMessage(), e);
        }
    }

    public void deleteOrder(int id) {
        String sql = "DELETE FROM repair_orders WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Грешка при изтриване на заявка: " + e.getMessage(), e);
        }
    }

    private RepairOrder mapRowToOrder(ResultSet rs) throws SQLException {
        return new RepairOrder(
                rs.getInt("id"),
                rs.getString("customer_name"),
                rs.getString("laptop_model"),
                rs.getString("problem_description"),
                rs.getString("status")
        );
    }
}
