package hust.soict.computerscience.aims.screen.customer;

import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.store.Store;
import hust.soict.computerscience.aims.screen.customer.controller.CustomerController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CustomerApp extends Application {
    private final Store store = new Store();
    private final Cart cart = new Cart();
    private Stage stage;

    @Override
    public void start(Stage stage) throws Exception {
        this.stage = stage;
        store.addMedia(new hust.soict.computerscience.aims.media.DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f));
        store.addMedia(new hust.soict.computerscience.aims.media.Book("Clean Code", "Programming", 32f));
        show("Store.fxml");
        stage.setTitle("AIMS Customer");
        stage.show();
    }

    public void show(String file) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("view/" + file));
        loader.setController(new CustomerController(this, store, cart));
        stage.setScene(new Scene(loader.load(), 1024, 768));
    }

    public static void main(String[] args) {
        launch(args);
    }
}
