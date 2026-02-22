package com.citybookshop.controller;

import com.citybookshop.model.Book;
import com.citybookshop.util.FileUtil;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AddBookController {

    @FXML private TextField txtId;
    @FXML private TextField txtName;
    @FXML private TextField txtCategory;
    @FXML private TextField txtPrice;
    @FXML private TextField txtStock;

    @FXML
    private void handleSave() {

        Book book = new Book(
                txtId.getText(),
                txtName.getText(),
                txtCategory.getText(),
                Double.parseDouble(txtPrice.getText()),
                Integer.parseInt(txtStock.getText())
        );

        FileUtil.saveBook(book);

        Stage stage = (Stage) txtId.getScene().getWindow();
        stage.close();
    }
}