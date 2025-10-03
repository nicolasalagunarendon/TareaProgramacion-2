package co.edu.uniquindio.fx10.controlador;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import java.io.IOException;

public class DashboardController {

    @FXML
    private VBox contenedorPrincipal;

    @FXML
    private Button btnFormulario;

    @FXML
    private Button btnListado;

    @FXML
    public void initialize() {
        // No hay lógica de tabla aquí
    }

    @FXML
    private void onMostrarFormulario() {
        cargarVistaEnContenedor("/co/edu/uniquindio/fx10/vista/FormularioProducto.fxml");
    }

    @FXML
    private void onMostrarListado() {
        cargarVistaEnContenedor("/co/edu/uniquindio/fx10/vista/ListadoProductos.fxml");
    }

    /**
     * Carga un FXML dentro del mismo VBox principal,
     * inyectando referencias según el controlador destino.
     */
    private void cargarVistaEnContenedor(String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent vista = loader.load();

            var controlador = loader.getController();

            if (controlador instanceof FormularioProductoController) {
                ((FormularioProductoController) controlador)
                        .setDashboardController(this);
            }

            if (controlador instanceof ListaProductosController) {
                ((ListaProductosController) controlador)
                        .setContenedorPrincipal(contenedorPrincipal);
            }

            contenedorPrincipal.getChildren().setAll(vista);

        } catch (IOException e) {
            mostrarAlerta(
                    "Error",
                    "No se pudo cargar la vista:\n" + fxmlPath,
                    Alert.AlertType.ERROR
            );
            e.printStackTrace();
        }
    }

    /**
     * Vuelve a mostrar la vista original del Dashboard.
     * Reusa cargarVistaEnContenedor con el mismo FXML.
     */
    public void restaurarVista() {
        cargarVistaEnContenedor("/co/edu/uniquindio/fx10/vista/Dashboard.fxml");
    }

    /** Getter para que otros controladores inyecten este VBox */
    public VBox getContenedorPrincipal() {
        return contenedorPrincipal;
    }

    /** Setter para inyección desde ListadoProductoController (opcional) */
    public void setContenedorPrincipal(VBox contenedorPrincipal) {
        this.contenedorPrincipal = contenedorPrincipal;
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
