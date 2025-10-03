package co.edu.uniquindio.fx10;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App2 extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Carga el Dashboard.fxml
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/co/edu/uniquindio/fx10/vista/Dashboard.fxml")
        );
        Parent root = loader.load();

        // Opcional: si DashboardController necesita el mismo VBox,
        // ya está inyectado vía FXML, no hace falta pasar nada más aquí.

        Scene scene = new Scene(root);
        primaryStage.setTitle("Dashboard de Productos");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
