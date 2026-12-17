package cl.duoc.dogmaxxingtrainer.controller;

import cl.duoc.dogmaxxingtrainer.model.*;
import cl.duoc.dogmaxxingtrainer.repository.DogRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;

public class DogController {
    @FXML
    private VBox vboxPrincipal;
    @FXML
    private Label labelTitulo;
    @FXML
    private GridPane gridPaneDatos;
    @FXML
    private Label labelChip;
    @FXML
    private TextField textFieldChip;
    @FXML
    private Label labelIdJugador;
    @FXML
    private TextField textFieldIdJugador;
    @FXML
    private Label labelNombre;
    @FXML
    private TextField textFieldNombre;
    @FXML
    private Label labelRaza;
    @FXML
    private TextField textFieldRaza;
    @FXML
    private Label labelEdadMeses;
    @FXML
    private TextField textFieldEdadMeses;
    @FXML
    private Label labelPesoKg;
    @FXML
    private TextField textFieldPesoKg;
    @FXML
    private Label labelAlturaCm;
    @FXML
    private TextField textFieldAlturaCm;
    @FXML
    private Label labelTipo;
    @FXML
    private TextField textFieldTipo;
    @FXML
    private Label labelNivel;
    @FXML
    private TextField textFieldNivel;
    @FXML
    private Label labelEnergia;
    @FXML
    private TextField textFieldEnergia;
    @FXML
    private Label labelSalud;
    @FXML
    private TextField textFieldSalud;
    @FXML
    private Label labelFelicidad;
    @FXML
    private TextField textFieldFelicidad;
    @FXML
    private Label labelEstado;
    @FXML
    private TextField textFieldEstado;
    @FXML
    private Label labelMonedasCalculadas;
    @FXML
    private TextField textFieldMonedasCalculadas;
    @FXML
    private Label labelAtributo1;
    @FXML
    private TextField textFieldAtributo1;
    @FXML
    private Label labelAtributo2;
    @FXML
    private TextField textFieldAtributo2;
    @FXML
    private HBox hboxAcciones;
    @FXML
    private Button buttonAgregarPerro;
    @FXML
    private Button buttonBuscarPerro;
    @FXML
    private Button buttonModificarPerro;
    @FXML
    private Button buttonEliminarPerro;
    @FXML
    private Button buttonLimpiar;
    @FXML
    private Label labelTotalPerros;
    @FXML
    private Label labelTotalMonedas;
    @FXML
    private TableView<Dog> tableViewPerros;
    @FXML
    private TableColumn<Dog, Integer> tableColumnChip;
    @FXML
    private TableColumn<Dog, Integer> tableColumnIdJugador;
    @FXML
    private TableColumn<Dog, String> tableColumnNombre;
    @FXML
    private TableColumn<Dog, String> tableColumnRaza;
    @FXML
    private TableColumn<Dog, Integer> tableColumnEdadMeses;
    @FXML
    private TableColumn<Dog, Double> tableColumnPesoKg;
    @FXML
    private TableColumn<Dog, Double> tableColumnAlturaCm;
    @FXML
    private TableColumn<Dog, String> tableColumnTipo;
    @FXML
    private TableColumn<Dog, Integer> tableColumnNivel;
    @FXML
    private TableColumn<Dog, Integer> tableColumnEnergia;
    @FXML
    private TableColumn<Dog, Integer> tableColumnSalud;
    @FXML
    private TableColumn<Dog, Integer> tableColumnFelicidad;
    @FXML
    private TableColumn<Dog, Integer> tableColumnEstado;
    @FXML
    private TableColumn<Dog, Integer> tableColumnMonedasCalculadas;

    @FXML
    protected void agregarPerro() {
        try {
            Dog p = leerFormulario(0);
            boolean resp = new DogRepository().agregarPerro(p);
            if(resp){
                mostrarMensaje("Perro registrado");
                limpiar();
                cargarTabla();
            }else{
                mostrarMensaje("Perro no registrado");
            }
        }catch(Exception ex){
            mostrarMensaje(ex.getMessage());
        }
    }

    @FXML
    protected void modificarPerro() {
        try {
            int chip = leerChip();
            Dog p = leerFormulario(chip);
            boolean resp = new DogRepository().modificarPerro(p);
            if(resp){
                mostrarMensaje("Perro modificado");
                limpiar();
                cargarTabla();
            }else{
                mostrarMensaje("Perro no existe");
            }
        }catch(Exception ex){
            mostrarMensaje(ex.getMessage());
        }
    }

    @FXML
    protected void buscarPerro() {
        try {
            int chip = leerChip();
            Dog p = new DogRepository().obtenerPerro(chip);
            if(p==null){
                limpiar();
                mostrarMensaje("Perro no existe");
            }else{
                cargarFormulario(p);
            }
        }catch(Exception ex){
            mostrarMensaje(ex.getMessage());
        }
    }

    @FXML
    protected void entrenarPerro() {
        try {
            int chip = leerChip();
            DogRepository repo = new DogRepository();
            Dog p = repo.obtenerPerro(chip);
            if(p == null){
                throw new IllegalArgumentException("Perro no existe");
            }
            if(p instanceof Entrenable perro){
                perro.entrenar();
                if(repo.modificarPerro(p)){
                    cargarTabla();
                    cargarFormulario(p);
                    mostrarMensaje("Entrenamiento guardado");
                }else{
                    mostrarMensaje("No se pudo guardar el entrenamiento");
                }
            }
        }catch(Exception ex){
            mostrarMensaje(ex.getMessage());
        }
    }

    @FXML
    protected void eliminarPerro() {
        try {
            int chip = leerChip();
            Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
            alerta.setTitle("Confirmar eliminación");
            alerta.setHeaderText("¿Eliminar al perro con chip " + chip + "?");
            alerta.setContentText("Esta acción no se puede deshacer.");
            ButtonType respuesta = alerta.showAndWait().orElse(ButtonType.CANCEL);
            if(respuesta != ButtonType.OK){
                return;
            }
            boolean resp = new DogRepository().eliminarPerro(chip);
            if(resp){
                mostrarMensaje("Perro eliminado");
                limpiar();
                cargarTabla();
            }else{
                mostrarMensaje("Perro no existe");
            }
        }catch(Exception ex){
            mostrarMensaje(ex.getMessage());
        }
    }

    // Auxiliares
    private int leerChip() {
        try {
            int chip = Integer.parseInt(textFieldChip.getText().trim());
            if(chip > 0){
                return chip;
            }
        }catch(NumberFormatException ex){
            throw new IllegalArgumentException("Ingrese un chip numérico");
        }
        throw new IllegalArgumentException("El chip debe ser positivo");
    }

    private Dog leerFormulario(int chip) {
        try {
            int idJugador = Integer.parseInt(textFieldIdJugador.getText().trim());
            String nombre = textFieldNombre.getText().trim();
            String raza = textFieldRaza.getText().trim();
            int edadMeses = Integer.parseInt(textFieldEdadMeses.getText().trim());
            double pesoKg = Double.parseDouble(textFieldPesoKg.getText().trim().replace(',', '.'));
            double alturaCm = Double.parseDouble(textFieldAlturaCm.getText().trim().replace(',', '.'));
            int nivel = Integer.parseInt(textFieldNivel.getText().trim());
            int energia = Integer.parseInt(textFieldEnergia.getText().trim());
            int salud = Integer.parseInt(textFieldSalud.getText().trim());
            int felicidad = Integer.parseInt(textFieldFelicidad.getText().trim());
            int estado = Integer.parseInt(textFieldEstado.getText().trim());
            int atributo1 = Integer.parseInt(textFieldAtributo1.getText().trim());
            int atributo2 = Integer.parseInt(textFieldAtributo2.getText().trim());

            if(nombre.isBlank() || raza.isBlank() || nombre.length()>60 || raza.length()>80){
                throw new IllegalArgumentException("Ingrese nombre (hasta 60 caracteres) y raza (hasta 80)");
            }
            if(idJugador<1 || edadMeses<0 || nivel<1){
                throw new IllegalArgumentException("Revise el jugador, la edad y el nivel");
            }
            if(!Double.isFinite(pesoKg) || !Double.isFinite(alturaCm) || pesoKg<=0 || alturaCm<=0
                    || pesoKg>9999.99 || alturaCm>999.99 || Math.round(pesoKg*100)/100.0!=pesoKg
                    || Math.round(alturaCm*100)/100.0!=alturaCm){
                throw new IllegalArgumentException("Ingrese peso y altura positivos con hasta dos decimales");
            }
            if(energia<0 || energia>100 || salud<0 || salud>100 || felicidad<0 || felicidad>100){
                throw new IllegalArgumentException("Energía, salud y felicidad deben estar entre 0 y 100");
            }
            if(estado<1 || estado>3 || atributo1<1 || atributo1>100 || atributo2<1 || atributo2>100){
                throw new IllegalArgumentException("Estado de 1 a 3 y habilidades de 1 a 100");
            }
            Jugador jugador = new Jugador();
            jugador.setIdJugador(idJugador);
            if(alturaCm<=30){
                return new SmallDog(chip, jugador, nombre, raza, edadMeses, pesoKg, alturaCm,
                        nivel, energia, salud, felicidad, estado, atributo1, atributo2);
            }
            if(alturaCm<=50){
                return new MediumDog(chip, jugador, nombre, raza, edadMeses, pesoKg, alturaCm,
                        nivel, energia, salud, felicidad, estado, atributo1, atributo2);
            }
            return new LargeDog(chip, jugador, nombre, raza, edadMeses, pesoKg, alturaCm,
                    nivel, energia, salud, felicidad, estado, atributo1, atributo2);
        }catch(NumberFormatException ex){
            throw new IllegalArgumentException("Complete los campos numéricos y las dos habilidades");
        }
    }

    private void actualizarTipo() {
        double altura;
        try {
            altura = Double.parseDouble(textFieldAlturaCm.getText().trim().replace(',', '.'));
        }catch(NumberFormatException ex){
            altura = 0;
        }
        if(altura<=0 || !Double.isFinite(altura)){
            textFieldTipo.clear();
            labelAtributo1.setText("Habilidad 1");
            labelAtributo2.setText("Habilidad 2");
        }else if(altura<=30){
            textFieldTipo.setText("pequeno");
            labelAtributo1.setText("Agilidad");
            labelAtributo2.setText("Sociabilidad");
        }else if(altura<=50){
            textFieldTipo.setText("mediano");
            labelAtributo1.setText("Resistencia");
            labelAtributo2.setText("Obediencia");
        }else{
            textFieldTipo.setText("grande");
            labelAtributo1.setText("Fuerza");
            labelAtributo2.setText("Protección");
        }
    }

    private void cargarFormulario(Dog p) {
        textFieldChip.setText(String.valueOf(p.getChip()));
        textFieldIdJugador.setText(String.valueOf(p.getIdJugador()));
        textFieldNombre.setText(String.valueOf(p.getNombre()));
        textFieldRaza.setText(String.valueOf(p.getRaza()));
        textFieldEdadMeses.setText(String.valueOf(p.getEdadMeses()));
        textFieldPesoKg.setText(String.valueOf(p.getPesoKg()));
        textFieldAlturaCm.setText(String.valueOf(p.getAlturaCm()));
        textFieldNivel.setText(String.valueOf(p.getNivel()));
        textFieldEnergia.setText(String.valueOf(p.getEnergia()));
        textFieldSalud.setText(String.valueOf(p.getSalud()));
        textFieldFelicidad.setText(String.valueOf(p.getFelicidad()));
        textFieldEstado.setText(String.valueOf(p.getEstado()));
        if(p instanceof SmallDog perro){
            textFieldAtributo1.setText(String.valueOf(perro.getAgilidad()));
            textFieldAtributo2.setText(String.valueOf(perro.getSociabilidad()));
        }else if(p instanceof MediumDog perro){
            textFieldAtributo1.setText(String.valueOf(perro.getResistencia()));
            textFieldAtributo2.setText(String.valueOf(perro.getObediencia()));
        }else if(p instanceof LargeDog perro){
            textFieldAtributo1.setText(String.valueOf(perro.getFuerza()));
            textFieldAtributo2.setText(String.valueOf(perro.getProteccion()));
        }
        textFieldMonedasCalculadas.setText(String.valueOf(p.calcularMonedas()));
    }

    public void mostrarMensaje(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setContentText(mensaje);
        alerta.show();
    }

    @FXML
    public void limpiar() {
        tableViewPerros.getSelectionModel().clearSelection();
        textFieldChip.clear();
        textFieldIdJugador.clear();
        textFieldNombre.clear();
        textFieldRaza.clear();
        textFieldEdadMeses.clear();
        textFieldPesoKg.clear();
        textFieldAlturaCm.clear();
        textFieldNivel.setText("1");
        textFieldEnergia.setText("100");
        textFieldSalud.setText("100");
        textFieldFelicidad.setText("100");
        textFieldEstado.setText("1");
        textFieldMonedasCalculadas.clear();
        textFieldAtributo1.clear();
        textFieldAtributo2.clear();
    }

    private void cargarTabla() {
        try {
            tableColumnChip.setCellValueFactory(new PropertyValueFactory<>("chip"));
            tableColumnIdJugador.setCellValueFactory(new PropertyValueFactory<>("idJugador"));
            tableColumnNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
            tableColumnRaza.setCellValueFactory(new PropertyValueFactory<>("raza"));
            tableColumnEdadMeses.setCellValueFactory(new PropertyValueFactory<>("edadMeses"));
            tableColumnPesoKg.setCellValueFactory(new PropertyValueFactory<>("pesoKg"));
            tableColumnAlturaCm.setCellValueFactory(new PropertyValueFactory<>("alturaCm"));
            tableColumnTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
            tableColumnNivel.setCellValueFactory(new PropertyValueFactory<>("nivel"));
            tableColumnEnergia.setCellValueFactory(new PropertyValueFactory<>("energia"));
            tableColumnSalud.setCellValueFactory(new PropertyValueFactory<>("salud"));
            tableColumnFelicidad.setCellValueFactory(new PropertyValueFactory<>("felicidad"));
            tableColumnEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
            tableColumnMonedasCalculadas.setCellValueFactory(new PropertyValueFactory<>("monedasCalculadas"));

            ObservableList<Dog> data = FXCollections.observableArrayList(new DogRepository().obtenerPerros());
            tableViewPerros.setItems(data);

            int cantidad = 0;
            int monedas = 0;
            for(Dog p : data){
                cantidad++;
                monedas += p.calcularMonedas();
            }
            labelTotalPerros.setText("Perros: " + cantidad);
            labelTotalMonedas.setText("Monedas: " + monedas);
        }catch(Exception ex){
            mostrarMensaje(ex.getMessage());
        }
    }

    @FXML private Button drako;
    @FXML private Button kimbu;
    @FXML private Button luna;
    @FXML private Button bjorn;
    @FXML private Button emma;
    @FXML private Button rocky;
    @FXML private Button celia;

    private void seleccionarMascota(String nombre) {
        for (Dog perro : tableViewPerros.getItems()) {
            if (nombre.equalsIgnoreCase(perro.getNombre())) {
                tableViewPerros.getSelectionModel().select(perro);
                tableViewPerros.scrollTo(perro);
                return;
            }
        }
        mostrarMensaje("No hay una ficha de " + nombre + " en la tabla.");
    }

    public void initialize() {
        Mascotas.decorar(drako, kimbu, luna, bjorn, emma, rocky, celia);
        drako.setOnAction(event -> seleccionarMascota(drako.getText()));
        kimbu.setOnAction(event -> seleccionarMascota(kimbu.getText()));
        luna.setOnAction(event -> seleccionarMascota(luna.getText()));
        bjorn.setOnAction(event -> seleccionarMascota(bjorn.getText()));
        emma.setOnAction(event -> seleccionarMascota(emma.getText()));
        rocky.setOnAction(event -> seleccionarMascota(rocky.getText()));
        celia.setOnAction(event -> seleccionarMascota(celia.getText()));
        textFieldAlturaCm.textProperty().addListener((obs, viejo, nuevo) -> actualizarTipo());
        textFieldAlturaCm.textProperty().addListener((obs, viejo, nuevo) -> textFieldMonedasCalculadas.clear());
        textFieldAtributo1.textProperty().addListener((obs, viejo, nuevo) -> textFieldMonedasCalculadas.clear());
        tableViewPerros.getSelectionModel().selectedItemProperty().addListener((obs, viejo, p) -> {
            if(p!=null){
                cargarFormulario(p);
            }
        });
        limpiar();
        cargarTabla();
    }
}
