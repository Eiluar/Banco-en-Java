import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;    
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.stage.Stage;


public class UsuarioController implements Initializable {

    @FXML
    private Button HacerDeposito;

    private Persona usuario;
    private AdminController adminController;
    @FXML
    private Label MostrarF;
    @FXML
    private DatePicker FechaED;
    @FXML
    private Label MostrarN;
    @FXML
    private Label MostrarS;
    @FXML
    private Button HacerRetiro;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
     
         FechaED.setValue(LocalDate.now());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String fechaFormateada = FechaED.getValue().format(formatter);
        MostrarF.setText("Fecha actual: " + fechaFormateada);
        
        HacerDeposito.setOnAction(event -> abrirVentanaDeposito());
        HacerRetiro.setOnAction(event -> abrirVentanaRetiro());
        
    }

   public void setUsuario(Persona usuario) {
        this.usuario = usuario;
        MostrarN.setText("Nombre del Usuario: " + usuario.getNombre()); 
       
        actualizarSaldo();
}

    private void abrirVentanaDeposito() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Deposito.fxml"));
            Parent root = loader.load();

            DepositoController depositoController = loader.getController();
            depositoController.setUsuario(usuario, adminController); 

            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.showAndWait();

            
            if (adminController != null) {
                adminController.cargarDatos(); 
            }

        } catch (IOException ex) {
             ex.printStackTrace();
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Error");
            alerta.setHeaderText("No se pudo abrir la ventana de Deposito.");
            alerta.setContentText("Detalles del error: " + ex.getMessage());
            alerta.showAndWait();
            }
    }
    private void abrirVentanaRetiro() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Retiro.fxml"));
            Parent root = loader.load();

            RetiroController retiroController = loader.getController();
            retiroController.setUsuario(usuario, adminController); 

            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.showAndWait();

           
            if (adminController != null) {
                adminController.cargarDatos(); 
            }

        } catch (IOException ex) {
            ex.printStackTrace();
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Error");
            alerta.setHeaderText("No se pudo abrir la ventana de retiro.");
            alerta.setContentText("Detalles del error: " + ex.getMessage());
            alerta.showAndWait();
            }
}

    
    private void actualizarSaldo() {
       
        MostrarS.setText("Saldo Actual: $" + usuario.getSaldo());
    } 
}