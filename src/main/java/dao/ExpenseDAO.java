package dao;
import java.util.LinkedHashMap;
import java.util.Map;
import model.Expense;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExpenseDAO {

    public void add(Expense e) throws SQLException {
        String sql = "INSERT INTO expenses (title, amount, category_id, expense_date, note) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, e.getTitle());
            ps.setDouble(2, e.getAmount());
            ps.setInt(3, e.getCategoryId());
            ps.setDate(4, Date.valueOf(e.getDate()));
            ps.setString(5, e.getNote());
            ps.executeUpdate();
        }
    }

    public List<Expense> getAll() throws SQLException {
        String sql = "SELECT e.id, e.title, e.amount, e.category_id, c.name, e.expense_date, e.note " +
                "FROM expenses e JOIN categories c ON e.category_id = c.id " +
                "ORDER BY e.expense_date DESC";
        List<Expense> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Expense e = new Expense();
                e.setId(rs.getInt("id"));
                e.setTitle(rs.getString("title"));
                e.setAmount(rs.getDouble("amount"));
                e.setCategoryId(rs.getInt("category_id"));
                e.setCategoryName(rs.getString("name"));
                e.setDate(rs.getDate("expense_date").toLocalDate());
                e.setNote(rs.getString("note"));
                list.add(e);
            }
        }
        return list;
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM expenses WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
    public Map<String, Double> totalByCategory() throws SQLException {
        String sql = "SELECT c.name, SUM(e.amount) AS total FROM expenses e " +
                "JOIN categories c ON e.category_id = c.id " +
                "GROUP BY c.name ORDER BY total DESC";
        Map<String, Double> map = new LinkedHashMap<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                map.put(rs.getString("name"), rs.getDouble("total"));
            }
        }
        return map;
    }
}
