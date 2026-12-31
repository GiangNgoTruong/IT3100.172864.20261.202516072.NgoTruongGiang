package hust.soict.computerscience.aims.screen.customer.controller;

import hust.soict.computerscience.aims.screen.customer.CustomerApp;
import hust.soict.computerscience.aims.store.Store;
import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.Playable;
import hust.soict.computerscience.aims.exception.PlayerException;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class CustomerController {
    private final CustomerApp app;
    private final Store store;
    private final Cart cart;
    @FXML private GridPane items;
    @FXML private TableView<Media> table;
    @FXML private Label total;
    @FXML private TextField filter;
    @FXML private RadioButton byId;
    @FXML private Button play;
    @FXML private Button remove;

    public CustomerController(CustomerApp app, Store store, Cart cart) {
        this.app = app;
        this.store = store;
        this.cart = cart;
    }

    @FXML private void initialize() {
        if (items != null) {
            int index = 0;
            for (Media media : store.getItemsInStore()) {
                VBox cell = new VBox(8, new Label(media.getTitle()), new Label(media.getCost() + " $"));
                Button add = new Button("Add to Cart");
                add.setOnAction(event -> cart.addMedia(media));
                cell.getChildren().add(add);
                if (media instanceof Playable) {
                    Button button = new Button("Play");
                    button.setOnAction(event -> playMedia(media));
                    cell.getChildren().add(button);
                }
                items.add(cell, index % 3, index / 3);
                index++;
            }
        }
        if (table != null) {
            TableColumn<Media, Number> id = new TableColumn<>("ID");
            id.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getId()));
            TableColumn<Media, String> title = new TableColumn<>("Title");
            title.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getTitle()));
            TableColumn<Media, Number> cost = new TableColumn<>("Cost");
            cost.setCellValueFactory(data -> new javafx.beans.property.SimpleFloatProperty(data.getValue().getCost()));
            table.getColumns().addAll(id, title, cost);
            refresh();
            table.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, selected) -> {
                play.setVisible(selected instanceof Playable);
                remove.setVisible(selected != null);
            });
            play.setVisible(false);
            remove.setVisible(false);
            filter.textProperty().addListener((observable, oldValue, newValue) -> refresh());
            byId.selectedProperty().addListener((observable, oldValue, newValue) -> refresh());
        }
    }

    private void refresh() {
        String query = filter.getText().trim();
        table.setItems(FXCollections.observableArrayList(cart.getItemsOrdered().stream().filter(media ->
                query.isEmpty() || (byId.isSelected() ? String.valueOf(media.getId()).contains(query) : media.isMatch(query)))
                .collect(java.util.stream.Collectors.toList())));
        total.setText(String.format("%.2f $", cart.totalCost()));
    }

    private void playMedia(Media media) {
        try {
            ((Playable) media).play();
        } catch (PlayerException exception) {
            new Alert(Alert.AlertType.ERROR, exception.getMessage()).showAndWait();
        }
    }

    @FXML private void viewCart() throws Exception { app.show("Cart.fxml"); }
    @FXML private void viewStore() throws Exception { app.show("Store.fxml"); }
    @FXML private void playSelected() { if (table.getSelectionModel().getSelectedItem() instanceof Playable) playMedia(table.getSelectionModel().getSelectedItem()); }
    @FXML private void removeSelected() { cart.removeMedia(table.getSelectionModel().getSelectedItem()); refresh(); }
    @FXML private void placeOrder() { cart.clear(); refresh(); }
}
