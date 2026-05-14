import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class DepositoController implements Initializable {

    @FXML
    private TextField TxtMonto;
    @FXML
    private TextField TxtNumeroN;
    @FXML
    private Button RealizarD;
    @FXML
    private Label saldoLabel;
    @FXML
    private Label MostrarF;
    @FXML
    private DatePicker FechaED;

    private Persona usuario;
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        FechaED.setValue(LocalDate.now());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String fechaFormateada = FechaED.getValue().format(formatter);
        MostrarF.setText("Fecha de ejecución del Depósito: " + fechaFormateada);

        RealizarD.setOnAction(event -> realizarDeposito());
    }

      public void setUsuario(Persona usuario, AdminController adminController) {
        this.usuario = usuario;
     
        actualizarSaldo(); 
    
    
}   

    private void realizarDeposito() {
         try {
            double monto = Double.parseDouble(TxtMonto.getText());
            String numeroProceso = TxtNumeroN.getText();

            if (monto > 0 && !numeroProceso.isEmpty()) {
                Double nuevoSaldo = usuario.getSaldo() + monto;
                usuario.setSaldo(nuevoSaldo); 
                actualizarSaldo();

                guardarDatos();

              
                Alert alerta = new Alert(Alert.AlertType.INFORMATION);
                alerta.setTitle("Depósito Realizado");
                alerta.setHeaderText(null);
                alerta.setContentText("Depósito realizado con éxito. Nuevo saldo: $" + nuevoSaldo);
                alerta.showAndWait();
            }
        } catch (NumberFormatException e) {
            Mensaje1("Monto inválido.");
        }
    }

    private void guardarDatos() {
    String archivoRuta = "C:\\Users\\Eiluark\\Documents\\NetBeansProjects\\ProyectoFinal_ArchivosText\\personas.txt";
    List<Persona> usuarios = new ArrayList<>();

   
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
                double saldo = Double.parseDouble(datos[5]);
                LocalDate fechaN = LocalDate.parse(datos[6]);

                String ultimoMovimiento = (datos.length == 8) ? datos[7] : "No hay movimiento";

                Persona persona = new Persona(cedula, nombre, usuario, contrasena, direccion, saldo, fechaN);
                persona.setUltimoMovimiento(ultimoMovimiento);
                usuarios.add(persona);
            }
        }
    } catch (IOException e) {
        Mensaje1("Error al leer el archivo de datos.");
        return;
    }

  
    for (Persona persona : usuarios) {
        if (persona.getCedula().equals(usuario.getCedula())) {
            persona.setSaldo(usuario.getSaldo());
            persona.setUltimoMovimiento("Deposito - " + TxtMonto.getText() + " - " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            break;
        }
    }

   
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivoRuta))) {
        for (Persona persona : usuarios) {
            writer.write(persona.getCedula() + "," +
                         persona.getNombre() + "," +
                         persona.getUsuario() + "," +
                         persona.getContraseña() + "," +
                         persona.getDireccionH() + "," +
                         persona.getSaldo() + "," +
                         persona.getFechaH() + "," +
                         persona.getUltimoMovimiento());
            writer.newLine();
        }
    } catch (IOException e) {
        Mensaje1("Error al guardar los datos en el archivo.");
    }
}

    
    private void actualizarSaldo() {
        saldoLabel.setText("Saldo Actual: $" + usuario.getSaldo());
    }  

    private void Mensaje1(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Mensaje del Sistema");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}   