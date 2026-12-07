package com.example.module7.model;

import java.time.LocalDate;

public class Sale {
    private int saleId;
    private int quantity;
    private double totalPrice;
    private LocalDate saleDate;
    private int customerId;
    private int bookId;

    private double price;
    private String bookTitle;
    private String customerEmail;

    public Sale(int saleId, int quantity, double totalPrice, LocalDate saleDate, int customerId, int bookId) {
        this.saleId = saleId;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.saleDate = saleDate;
        this.customerId = customerId;
        this.bookId = bookId;
    }

    public Sale(int saleId, int quantity, double price, double totalPrice, LocalDate saleDate,
                int customerId, int bookId, String bookTitle, String customerEmail) {
        this(saleId, quantity, totalPrice, saleDate, customerId, bookId);
        this.price = price;
        this.bookTitle = bookTitle;
        this.customerEmail = customerEmail;
    }

    public int getSaleId() { return saleId; }
    public void setSaleId(int saleId) { this.saleId = saleId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }

    public LocalDate getSaleDate() { return saleDate; }
    public void setSaleDate(LocalDate saleDate) { this.saleDate = saleDate; }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getBookTitle() { return bookTitle; }
    public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }

    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }
}