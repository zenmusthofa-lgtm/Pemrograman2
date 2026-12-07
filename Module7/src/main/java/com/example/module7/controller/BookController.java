package com.example.module7.controller;

import com.example.module7.model.Book;
import com.example.module7.service.BookService;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class BookController {
    @FXML private TextField titleField, authorField, priceField, stockField;
    @FXML private TableView<Book> bookTable;
    @FXML private TableColumn<Book, String> titleCol, authorCol;
    @FXML private TableColumn<Book, Double> priceCol;
    @FXML private TableColumn<Book, Integer> stockCol;

    private final BookService bookService = new BookService();

    @FXML
    public void initialize() {
        titleCol.setCellValueFactory(new PropertyValueFactory<>("title"));
        authorCol.setCellValueFactory(new PropertyValueFactory<>("author"));
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        stockCol.setCellValueFactory(new PropertyValueFactory<>("stock"));
        loadBooks();

        bookTable.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, b) -> {
            if (b != null) {
                titleField.setText(b.getTitle());
                authorField.setText(b.getAuthor());
                priceField.setText(String.valueOf(b.getPrice()));
                stockField.setText(String.valueOf(b.getStock()));
            }
        });
    }

    private void loadBooks() { bookTable.setItems(bookService.findAllBooks()); }

    private void clearFields() {
        titleField.clear(); authorField.clear(); priceField.clear(); stockField.clear();
        bookTable.getSelectionModel().clearSelection();
    }

    private void showAlert(String msg) {
        new Alert(Alert.AlertType.WARNING, msg).showAndWait();
    }

    @FXML
    private void handleAdd() {
        try {
            Book b = new Book(0, titleField.getText(), authorField.getText(),
                    Double.parseDouble(priceField.getText()), Integer.parseInt(stockField.getText()));
            bookService.addBook(b);
            loadBooks(); clearFields();
        } catch (Exception e) { showAlert(e.getMessage()); }
    }

    @FXML
    private void handleEdit() {
        Book selected = bookTable.getSelectionModel().getSelectedItem();
        if (selected == null) { showAlert("Pilih buku terlebih dahulu."); return; }
        try {
            selected.setTitle(titleField.getText());
            selected.setAuthor(authorField.getText());
            selected.setPrice(Double.parseDouble(priceField.getText()));
            selected.setStock(Integer.parseInt(stockField.getText()));
            bookService.updateBook(selected);
            loadBooks(); clearFields();
        } catch (Exception e) { showAlert(e.getMessage()); }
    }

    @FXML
    private void handleDelete() {
        Book selected = bookTable.getSelectionModel().getSelectedItem();
        if (selected == null) { showAlert("Pilih buku terlebih dahulu."); return; }
        bookService.deleteBook(selected.getBookId());
        loadBooks(); clearFields();
    }
}