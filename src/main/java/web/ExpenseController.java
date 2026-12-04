package web;

import dao.ExpenseDAO;
import model.Expense;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import util.DBConnection;

import java.sql.*;
import java.util.*;

@RestController
@RequestMapping("/api")
public class ExpenseController {

    private final ExpenseDAO dao = new ExpenseDAO();

    @GetMapping("/expenses")
    public List<Expense> all() throws SQLException {
        return dao.getAll();
    }

    @PostMapping("/expenses")
    public Expense add(@RequestBody Expense e) throws SQLException {
        if (e.getTitle() == null || e.getTitle().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Title is required");
        if (e.getAmount() <= 0)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Amount must be greater than zero");
        if (e.getDate() == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Date is required");
        dao.add(e);
        return e;
    }

    @DeleteMapping("/expenses/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) throws SQLException {
        return dao.delete(id) ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    @GetMapping("/summary")
    public Map<String, Double> summary() throws SQLException {
        return dao.totalByCategory();
    }

    @GetMapping("/categories")
    public List<Map<String, Object>> categories() throws SQLException {
        List<Map<String, Object>> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT id, name FROM categories ORDER BY name");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Map<String, Object> m = new LinkedHashMap<>();
                m.put("id", rs.getInt("id"));
                m.put("name", rs.getString("name"));
                list.add(m);
            }
        }
        return list;
    }
}