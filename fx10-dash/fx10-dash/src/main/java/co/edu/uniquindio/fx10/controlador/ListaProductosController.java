package co.edu.uniquindio.fx10.controlador;

import co.edu.uniquindio.fx10.modelo.Producto;
import co.edu.uniquindio.fx10.repositorio.ProductoRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class ListaProductosController {

    @FXML private TableView<Producto> tablaProductos;
    @FXML private TableColumn<Producto, String> colCodigo;
    @FXML private TableColumn<Producto, String> colNombre;
    @FXML private TableColumn<Producto, String> colDescripcion;
    @FXML private TableColumn<Producto, Double> colPrecio;
    @FXML private TableColumn<Producto, Integer> colStock;
    @FXML private Button btnVolver;

    private ProductoRepository productoRepository;
    private ObservableList<Producto> listaProductos;

    // Esta referencia la inyecta DashboardController después de cargar la vista
    private VBox contenedorPrincipal;

    /** Método que DashboardController llama tras cargar este controlador */
    public void setContenedorPrincipal(VBox contenedor) {
        this.contenedorPrincipal = contenedor;
    }

    @FXML
    public void initialize() {
        productoRepository = ProductoRepository.getInstancia();

        // Configurar celdas
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));

        // Formatear precio
        colPrecio.setCellFactory(col -> new TableCell<Producto, Double>() {
            @Override
            protected void updateItem(Double precio, boolean empty) {
                super.updateItem(precio, empty);
                setText((empty || precio == null) ? null : String.format("$%.2f", precio));
            }
        });

        // Carga inicial
        cargarProductos();
    }

    /** Llena la tabla con los productos del repositorio */
    private void cargarProductos() {
        listaProductos = FXCollections.observableArrayList(
                productoRepository.getProductos()
        );
        tablaProductos.setItems(listaProductos);
    }

    /** Evento del botón “Volver”: regresa al Dashboard original */
    @FXML
    private void onVolverDashboard() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/co/edu/uniquindio/fx10/vista/Dashboard.fxml")
            );
            Parent dashboardRoot = loader.load();

            // Inyectar de nuevo el mismo contenedor para futuras navegaciones
            DashboardController dashCtrl = loader.getController();
            dashCtrl.setContenedorPrincipal(contenedorPrincipal);

            // Reemplazar el contenido del VBox del Dashboard
            contenedorPrincipal.getChildren().setAll(dashboardRoot);

        } catch (IOException e) {
            new Alert(
                    Alert.AlertType.ERROR,
                    "No se pudo volver al Dashboard"
            ).showAndWait();
            e.printStackTrace();
        }
    }
}
