package com.example.module7.controller;

import com.example.module7.model.*;
import com.example.module7.service.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.util.StringConverter;
import java.time.LocalDate;

public class SaleController {
    @FXML private TextField quantityField;
    @FXML private ComboBox<Book> bookComboBox;
    @FXML private ComboBox<Customer> customerComboBox;
    @FXML private Label totalPriceLabel;
    @FXML private DatePicker datePicker;
    @FXML private TableView<Sale> saleTable;
    @FXML private TableColumn<Sale, Integer> quantityCol;
    @FXML private TableColumn<Sale, Double> priceCol, totalPriceCol;
    @FXML private TableColumn<Sale, LocalDate> dateCol;
    @FXML private TableColumn<Sale, String> bookCol, customerEmailCol;

    private final SaleService saleService = new SaleService();
    private final BookService bookService = new BookService();
    private final CustomerService customerService = new CustomerService();

    @FXML
    public void initialize() {
        quantityCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        totalPriceCol.setCellValueFactory(new PropertyValueFactory<>("totalPrice"));
        dateCol.setCellValueFactory(new PropertyValueFactory<>("saleDate"));
        bookCol.setCellValueFactory(new PropertyValueFactory<>("bookTitle"));
        customerEmailCol.setCellValueFactory(new PropertyValueFactory<>("customerEmail"));

        bookComboBox.setConverter(new StringConverter<>() {
            public String toString(Book b) { return b == null ? "" : b.getTitle(); }
            public Book fromString(String s) { return null; }
        });
        customerComboBox.setConverter(new StringConverter<>() {
            public String toString(Customer c) { return c == null ? "" : c.getName(); }
            public Customer fromString(String s) { return null; }
        });

        quantityField.textProperty().addListener((obs, o, n) -> updateTotal());
        bookComboBox.valueProperty().addListener((obs, o, n) -> updateTotal());
        refreshData();

        saleTable.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, s) -> {
            if (s != null) {
                quantityField.setText(String.valueOf(s.getQuantity()));
                datePicker.setValue(s.getSaleDate());
                totalPriceLabel.setText(String.valueOf(s.getTotalPrice()));
                bookComboBox.getItems().stream().filter(b -> b.getBookId() == s.getBookId()).findFirst().ifPresent(bookComboBox::setValue);
                customerComboBox.getItems().stream().filter(c -> c.getCustomerId() == s.getCustomerId()).findFirst().ifPresent(customerComboBox::setValue);
            }
        });
    }

    public void refreshData() {
        bookComboBox.setItems(bookService.findAllBooks());
        customerComboBox.setItems(customerService.findAllCustomers());
        saleTable.setItems(saleService.findAllSales());
    }

    private void updateTotal() {
        try {
            double total = bookComboBox.getValue().getPrice() * Integer.parseInt(quantityField.getText());
            totalPriceLabel.setText(String.valueOf(total));
        } catch (Exception e) { totalPriceLabel.setText("0.0"); }
    }

    private void clearFields() {
        quantityField.clear(); bookComboBox.setValue(null); customerComboBox.setValue(null);
        datePicker.setValue(null); totalPriceLabel.setText("0.0");
        saleTable.getSelectionModel().clearSelection();
    }

    private void showAlert(String msg) { new Alert(Alert.AlertType.WARNING, msg).showAndWait(); }

    @FXML
    private void handleAdd() {
        try {
            Book b = bookComboBox.getValue(); Customer c = customerComboBox.getValue();
            int qty = Integer.parseInt(quantityField.getText());
            saleService.addSale(new Sale(0, qty, b.getPrice() * qty, datePicker.getValue(), c.getCustomerId(), b.getBookId()));
            refreshData(); clearFields();
        } catch (Exception e) { showAlert("Pastikan semua input terisi dengan benar."); }
    }

    @FXML
    private void handleEdit() {
        Sale selected = saleTable.getSelectionModel().getSelectedItem();
        if (selected == null) { showAlert("Pilih transaksi terlebih dahulu."); return; }
        try {
            Book b = bookComboBox.getValue(); Customer c = customerComboBox.getValue();
            int qty = Integer.parseInt(quantityField.getText());
            selected.setQuantity(qty); selected.setTotalPrice(b.getPrice() * qty);
            selected.setSaleDate(datePicker.getValue()); selected.setBookId(b.getBookId()); selected.setCustomerId(c.getCustomerId());
            saleService.updateSale(selected);
            refreshData(); clearFields();
        } catch (Exception e) { showAlert("Pastikan semua input terisi dengan benar."); }
    }

    @FXML
    private void handleDelete() {
        Sale selected = saleTable.getSelectionModel().getSelectedItem();
        if (selected == null) { showAlert("Pilih transaksi terlebih dahulu."); return; }
        saleService.deleteSale(selected.getSaleId());
        refreshData(); clearFields();
    }
}