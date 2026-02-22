package com.citybookshop.controller;

import java.util.*;
import com.citybookshop.model.Book;
import javafx.collections.*;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import com.citybookshop.util.FileUtil;
import javafx.stage.Stage;

public class DashboardController {

    @FXML
    private Label lblRole;
    @FXML
    private Button btnAddBook;

    @FXML
    private TableView<Book> tableBooks;
    @FXML
    private TableColumn<Book, String> colId;
    @FXML
    private TableColumn<Book, String> colName;
    @FXML
    private TableColumn<Book, String> colCategory;
    @FXML
    private TableColumn<Book, Double> colPrice;
    @FXML
    private TableColumn<Book, Integer> colStock;

    public void setUserRole(String role) {
        lblRole.setText("Role: " + role);

        if (role.equals("Cashier")) {
            btnAddBook.setVisible(false);
            btnDeleteBook.setVisible(false);// hide for cashier
        }
    }

    @FXML
    public void initialize() {

        colId.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getId()));

        colName.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getName()));

        colCategory.setCellValueFactory(
                data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getCategory()));

        colPrice.setCellValueFactory(
                data -> new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getPrice()));

        colStock.setCellValueFactory(
                data -> new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getStock()));

        tableBooks.setItems(
                FXCollections.observableArrayList(FileUtil.loadBooks()));
    }

    @FXML
    private void handleAddBook() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/citybookshop/add-book.fxml"));

            Stage stage = new Stage();
            Scene scene = new Scene(loader.load(), 500, 550);
            scene.getStylesheets().add(getClass().getResource("/com/citybookshop/style.css").toExternalForm());
            stage.setScene(scene);
            stage.setTitle("Add Book");
            stage.showAndWait();

            tableBooks.setItems(
                    FXCollections.observableArrayList(FileUtil.loadBooks()));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private TextField txtSearch;

    @FXML
    private void handleSearch() {

        String keyword = txtSearch.getText().toLowerCase();

        List<Book> allBooks = FileUtil.loadBooks();

        List<Book> filtered = new ArrayList<>();

        for (Book book : allBooks) {
            if (book.getName().toLowerCase().contains(keyword)
                    || book.getCategory().toLowerCase().contains(keyword)
                    || String.valueOf(book.getPrice()).contains(keyword)) {

                filtered.add(book);
            }
        }

        tableBooks.setItems(FXCollections.observableArrayList(filtered));
    }

    @FXML
    private Button btnDeleteBook;

    @FXML
    private void handleDeleteBook() {

        Book selectedBook = tableBooks.getSelectionModel().getSelectedItem();

        if (selectedBook == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("No Selection");
            alert.setHeaderText(null);
            alert.setContentText("Please select a book to delete.");
            alert.showAndWait();
            return;
        }

        List<Book> books = FileUtil.loadBooks();

        books.removeIf(book -> book.getId().equals(selectedBook.getId()));

        FileUtil.overwriteBooks(books);

        tableBooks.setItems(
                FXCollections.observableArrayList(FileUtil.loadBooks()));
    }

    @FXML
    private void handleLogout() {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/citybookshop/login.fxml"));

            Stage stage = new Stage();
            Scene scene = new Scene(loader.load(), 600, 450);
            scene.getStylesheets().add(getClass().getResource("/com/citybookshop/style.css").toExternalForm());
            stage.setScene(scene);
            stage.setTitle("City Bookshop Login");
            stage.show();

            // Close current dashboard window
            Stage currentStage = (Stage) lblRole.getScene().getWindow();
            currentStage.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}