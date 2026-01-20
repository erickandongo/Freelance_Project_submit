package org.example.freelance.Controllers.Company;

import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.Pane;
import javafx.util.Callback;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.IOException;

public class GigStatusController {

    @FXML
    private TableView<Pane> table_activeproject;

    @FXML
    private TableColumn<Pane, Pane> colActiveProject;

    @FXML
    public void initialize() {
        // Sample list to hold Panes
        ObservableList<Pane> rows = FXCollections.observableArrayList();
        Pane test = new Pane();
        test.setPrefHeight(150);
        test.setStyle("-fx-background-color: red;");

        table_activeproject.setItems(FXCollections.observableArrayList(test));
//colActiveProject.setCellFactory(data -> new SimpleObjectProperty<>(data.getValue()));
        // Add 3–4 dummy items
        for (int i = 0; i < 4; i++) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXML/item.fxml"));
                Pane pane = loader.load();

                // You can access the controller if you want to set dynamic data:
                ItemController itemController = loader.getController();
                itemController.setTitle("Project " + (i + 1));
                itemController.setId("gig-10" + (i + 1));
                itemController.setPaymentStatus("1st: Paid | 2nd: N/A");
                itemController.setDeadline("13/03/2026");

                rows.add(pane);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        colActiveProject.setCellValueFactory(data -> new javafx.beans.property.SimpleObjectProperty<>(data.getValue()));

        // Set the cell factory to show the Pane
        colActiveProject.setCellFactory(new Callback<TableColumn<Pane, Pane>, TableCell<Pane, Pane>>() {
            @Override
            public TableCell<Pane, Pane> call(TableColumn<Pane, Pane> param) {
                return new TableCell<Pane, Pane>() {
                    @Override
                    protected void updateItem(Pane item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty || item == null) {
                            setGraphic(null);
                        } else {
                            setGraphic(item);
                        }
                    }
                };
            }
        });

        table_activeproject.setItems(rows);
    }
}
