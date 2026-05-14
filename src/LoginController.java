import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author Eiluark
 */
public class LoginController implements Initializable {

    @FXML
    private Button Entrar;
    @FXML
    private PasswordField Contraseña;
    @FXML
    private TextField Usuario;

  
    private List<Persona> usuarios;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        usuarios = cargarUsuarios();
        
        
        Entrar.setOnAction(event -> entrarusuario(event));
    }

    
    
    private List<Persona> cargarUsuarios() {
    List<Persona> listaUsuarios = new ArrayList<>();
    String archivoRuta = "C:\\Users\\Eiluark\\Documents\\NetBeansProjects\\ProyectoFinal_ArchivosText\\personas.txt";
    
    try (BufferedReader reader = new BufferedReader(new FileReader(archivoRuta))) {
        String linea;
        while ((linea = reader.readLine()) != null) {
            String[] datos = linea.split(",");
            if (datos.length >= 7) { 
                String cedula = datos[0];
                String nombre = datos[1];
                String usuario = datos[2];
                String contrasena = datos[3];
                String direccion = datos[4];
                Double saldo = Double.parseDouble(datos[5]);
                LocalDate fechaN = LocalDate.parse(datos[6]);

                Persona persona = new Persona(cedula, nombre, usuario, contrasena, direccion, saldo, fechaN);

                if (datos.length > 7) {
                    persona.setUltimoMovimiento(datos[7]);  
                }

                listaUsuarios.add(persona);
            }
        }
    } catch (IOException e) {
        System.out.println("Error al cargar los usuarios desde el archivo: " + e.getMessage());
    }

    return listaUsuarios;
}


   
    private void entrarusuario(ActionEvent event) {
        String usuarioIngresado = Usuario.getText();
        String contrasenaIngresada = Contraseña.getText();

      
        if ("Admin".equals(usuarioIngresado) && "Admin".equals(contrasenaIngresada)) {
            abrirVentanaAdmin();
        } else {
            
            boolean encontrado = false;
            for (Persona persona : usuarios) {
                if (persona.getUsuario().equals(usuarioIngresado) && persona.getContraseña().equals(contrasenaIngresada)) {
                    
                    abrirVentanaUsuario(persona);
                    encontrado = true;
                    break;
                }
            }
            
            if (!encontrado) {
                Usuario.clear();
                Contraseña.clear();
                Mensaje1("Usuario o contraseña incorrectos.");
            }
        }
    }

  
    private void abrirVentanaAdmin() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Admin.fxml"));
            Parent root = loader.load();

            AdminController controlador = loader.getController();

            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.showAndWait();

        } catch (IOException ex) {
            Logger.getLogger(LoginController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

   
    private void abrirVentanaUsuario(Persona persona) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Usuario.fxml"));
            Parent root = loader.load();

           
            UsuarioController controlador = loader.getController();
            
            controlador.setUsuario(persona);  
            
            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.showAndWait();
            
        } catch (IOException ex) {
            Logger.getLogger(LoginController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

   
    private void Mensaje1(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Error");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
