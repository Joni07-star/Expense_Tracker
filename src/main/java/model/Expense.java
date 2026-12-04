package model;

import java.time.LocalDate;

public class Expense {
    private int id;
    private String title;
    private double amount;
    private int categoryId;
    private String categoryName;
    private LocalDate date;
    private String note;

    public Expense() {}

    public Expense(String title, double amount, int categoryId, LocalDate date, String note) {
        this.title = title;
        this.amount = amount;
        this.categoryId = categoryId;
        this.date = date;
        this.note = note;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }

    @Override
    public String toString() {
        return id + " | " + title + " | ₹" + amount + " | " + categoryName + " | " + date + " | " + note;
    }
}