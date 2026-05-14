import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;

public class AdminController implements Initializable {

    @FXML
    private TableView<Persona> Tabla;
    @FXML
    private TableColumn<Persona, String> ColCedula;
    @FXML
    private TableColumn<Persona, String> ColNombre;
    @FXML
    private TableColumn<Persona, Double> ColSaldo;
    @FXML
    private TextField TxtCedula;
    @FXML
    private TextField TxtNombre;
    @FXML
    private TextField TxtSaldo;
    @FXML
    private Button Agregar;
    @FXML
    private DatePicker FechaCC;
    @FXML
    private Label MostrarF;
    @FXML
    private RadioButton M, F;
    @FXML
    private TextField TxtDireccionH;
    @FXML
    private DatePicker FechaN;
    @FXML
    private TextField TxtContraseña;
    @FXML
    private TextField TxtUsuario;

    private ObservableList<Persona> personas;
    @FXML
    private TableColumn<?, ?> ColUltimoM;
    @FXML
    private TableColumn<?, ?> ColIntereses;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        M.setSelected(true);
        ToggleGroup grupo = new ToggleGroup();
        M.setToggleGroup(grupo);
        F.setToggleGroup(grupo);

        ColCedula.setCellValueFactory(new PropertyValueFactory<>("cedula"));
        ColNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        ColSaldo.setCellValueFactory(new PropertyValueFactory<>("saldo"));
        ColUltimoM.setCellValueFactory(new PropertyValueFactory<>("ultimoMovimiento"));

        personas = FXCollections.observableArrayList();
        Tabla.setItems(personas);
        cargarDatos(); 

        // Fecha
        FechaCC.setValue(LocalDate.now());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String fechaFormateada = FechaCC.getValue().format(formatter);
        MostrarF.setText("Fecha de Creación de la Cuenta: " + fechaFormateada);

        // Eventos
        Agregar.setOnAction(event -> agregarPersona());

    }
    
   public void actualizarSaldo(String cedula, Double nuevoSaldo) {
        for (Persona persona : personas) {
            if (persona.getCedula().equals(cedula)) {
                persona.setSaldo(nuevoSaldo);
                 Tabla.refresh();
                break;
            }
        }
    }

    public void guardarDatos() {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter("C:\\Users\\Eiluark\\Documents\\NetBeansProjects\\ProyectoFinal_ArchivosText\\personas.txt"))) {
        for (Persona persona : personas) {
            writer.write(persona.getCedula() + "," +
                         persona.getNombre() + "," +
                         persona.getUsuario() + "," +
                         persona.getContraseña() + "," +
                         persona.getDireccionH() + "," +
                         persona.getSaldo() + "," +
                         persona.getFechaH());
            writer.newLine();
        }
    } catch (IOException e) {
        Mensaje1("Error al guardar datos en el archivo.");
    }
}

  
    public void cargarDatos() {
    String rutaArchivo = "C:\\Users\\Eiluark\\Documents\\NetBeansProjects\\ProyectoFinal_ArchivosText\\personas.txt";
    File archivo = new File(rutaArchivo);
    if (archivo.exists()) {
        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos.length == 8) {  
                    String cedula = datos[0];
                    String nombre = datos[1];
                    String usuario = datos[2];
                    String contraseña = datos[3];
                    String direccionH = datos[4];
                    Double saldo = Double.parseDouble(datos[5]);
                    LocalDate fechaN = LocalDate.parse(datos[6]);
                    String ultimoMovimiento = datos[7];  

                  
                    Persona persona = new Persona(cedula, nombre, usuario, contraseña, direccionH, saldo, fechaN);
                    persona.setUltimoMovimiento(ultimoMovimiento);  
                    
                    personas.add(persona);
                }
            }
           
            Tabla.setItems(FXCollections.observableArrayList(personas));
        } catch (IOException e) {
            e.printStackTrace();
            Mensaje1("Error al cargar datos desde el archivo.");
        }
    } else {
        Mensaje1("El archivo de datos no existe.");
    }
}


    private void agregarPersona() {
        if (TxtCedula.getText().isEmpty() ||
            TxtNombre.getText().isEmpty() ||
            TxtUsuario.getText().isEmpty()||
            TxtContraseña.getText().isEmpty()||
            TxtDireccionH.getText().isEmpty()||
            TxtSaldo.getText().isEmpty()) {

            Mensaje1("Todos los campos deben estar llenos.");
            return;
        }

        String cedula = TxtCedula.getText();
        String nombre = TxtNombre.getText();
        String usuario = TxtUsuario.getText();
        String contraseña = TxtContraseña.getText();
        String direccionH = TxtDireccionH.getText();
        LocalDate fechaN = FechaN.getValue();
        Double saldo;

        try {
        saldo = Double.parseDouble(TxtSaldo.getText().trim());
    } catch (NumberFormatException e) {
        Mensaje1("Saldo no es un número decimal válido.");
        return;
    }

  
    if (saldo < 5.0) {
        Mensaje1("Saldo inicial insuficiente. Debe ser al menos 5.0.");
        return;
    }

        for (Persona persona : personas) {
            if (persona.getCedula().equals(cedula)) {
                Mensaje1("Cédula ya existente.");
                return;
            }
            if (persona.getUsuario().equals(usuario)) {
                Mensaje1("Usuario ya existente.");
                return;
            }
        }

        if (fechaN.isAfter(LocalDate.now())) {
            Mensaje1("Fecha inválida.");
            return;
        }
        
    LocalDate fechaLimite = LocalDate.now().minusYears(14);

   
    if (fechaN.isAfter(fechaLimite)) {
        Mensaje1("La persona debe tener al menos 14 años.");
        return;
    }
        

        Persona nuevaPersona = new Persona(cedula, nombre, usuario, contraseña, direccionH, saldo, fechaN);
        personas.add(nuevaPersona);

        TxtCedula.clear();
        TxtNombre.clear();
        TxtSaldo.clear();
        TxtUsuario.clear();
        TxtContraseña.clear();
        TxtDireccionH.clear();
        FechaN.setValue(LocalDate.now());

        guardarDatos();
         
    Tabla.setItems(FXCollections.observableArrayList(personas));
    Tabla.refresh(); 
    }

    @FXML
    private void restriccionLetras(KeyEvent event) {
        if (event.getTarget() == TxtCedula) {
            if (!Character.isDigit(event.getCharacter().charAt(0)) && event.getCharacter().charAt(0) != '.') {
                event.consume();
            }
            if (event.getCharacter().charAt(0) == '.' && TxtCedula.getText().contains("")) {
                event.consume();
            }
        } else if (event.getTarget() == TxtSaldo) {
            if (!Character.isDigit(event.getCharacter().charAt(0)) && event.getCharacter().charAt(0) != '.') {
                event.consume();
            }
            if (event.getCharacter().charAt(0) == '.' && TxtSaldo.getText().contains(".")) {
                event.consume();
            }
        }
    }

    @FXML
    private void restriccionNumeros(KeyEvent event) {
        if (event.getTarget() == TxtNombre) {
            char c = event.getCharacter().charAt(0);
            
           
            if (!Character.isLetter(c) && c != ' ') {
                event.consume();
            }
        }
    }

    private void Mensaje1(String x) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Mensaje del Sistema");
        alerta.setHeaderText(null);
        alerta.setContentText(x);
        alerta.showAndWait();
    }
}