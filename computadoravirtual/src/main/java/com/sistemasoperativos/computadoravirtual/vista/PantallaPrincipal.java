/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.sistemasoperativos.computadoravirtual.vista;

import com.sistemasoperativos.computadoravirtual.controlador.Controlador;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.*;
import javafx.stage.FileChooser;

import java.io.File;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import javafx.event.EventType;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 * Clase principal para la interfaz gráfica de la computadora virtual.
 *
 * @author Andrew López Herrera
 */
public class PantallaPrincipal extends Application {

    TableView<Instruccion> tablaCodigo = new TableView<>();
    private Controlador ControladorAsignado;

    /**
     * Método principal para iniciar la aplicación JavaFX.
     *
     * @param primaryStage El escenario principal de la aplicación.
     */
    @Override
    public void start(Stage primaryStage) {
        // ===== Tabla Código =====
        TableColumn<Instruccion, String> colTexto = new TableColumn<>("Instrucción");
        TableColumn<Instruccion, String> colBinario = new TableColumn<>("Binario");
        colTexto.setCellValueFactory(new PropertyValueFactory<>("texto"));
        colBinario.setCellValueFactory(new PropertyValueFactory<>("binario"));
        tablaCodigo.getColumns().addAll(colTexto, colBinario);
        VBox seccionCodigo = crearCard("📜 Código Cargado", tablaCodigo);

        // ===== Tabla RAM =====
        TableView<RAMCelda> tablaRAM = new TableView<>();
        TableColumn<RAMCelda, String> colDireccion = new TableColumn<>("Direccion");
        TableColumn<RAMCelda, String> colContenido = new TableColumn<>("Contenido");
        colDireccion.setCellValueFactory(new PropertyValueFactory<>("direccion"));
        colContenido.setCellValueFactory(new PropertyValueFactory<>("contenido"));
        tablaRAM.getColumns().addAll(colDireccion, colContenido);
        VBox seccionRAM = crearCard("🧠 RAM", tablaRAM);

        // ===== Tabla Registros =====
        TableView<Registro> tablaRegistros = new TableView<>();
        TableColumn<Registro, String> colNombre = new TableColumn<>("Registro");
        TableColumn<Registro, String> colValor = new TableColumn<>("Valor");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colValor.setCellValueFactory(new PropertyValueFactory<>("valor"));
        tablaRegistros.getColumns().addAll(colNombre, colValor);
        VBox seccionRegistros = crearCard("⚙️ Registros", tablaRegistros);

        // ===== BCP =====
        Label lblID = new Label("1");
        Label lblEstado = new Label("Listo");
        Label lblPC = new Label("00000010");
        Label lblTamano = new Label("64");
        Label lblInicio = new Label("00000000");
        
        GridPane vistaBCP = new GridPane();
        vistaBCP.setHgap(15);
        vistaBCP.setVgap(10);

        vistaBCP.add(new Label("ID:"), 0, 0);
        vistaBCP.add(lblID, 1, 0);
        vistaBCP.add(new Label("Estado:"), 0, 1);
        vistaBCP.add(lblEstado, 1, 1);
        vistaBCP.add(new Label("PC:"), 0, 2);
        vistaBCP.add(lblPC, 1, 2);
        vistaBCP.add(new Label("Tamaño:"), 0, 3);
        vistaBCP.add(lblTamano, 1, 3);
        vistaBCP.add(new Label("Direccion inicio:"), 0, 4);
        vistaBCP.add(lblInicio, 1, 4);

        // ===== Botones de control =====
        Button btnCargar = new Button("📂 Cargar Código");
        Button btnEjecutar = new Button("▶ Ejecutar Instrucción");

        /**
         * Maneja el evento de cargar un archivo de código.
         * Abre un cuadro de diálogo para seleccionar el archivo, lee su contenido,
         * y carga el programa en la memoria. Luego actualiza las vistas de la memoria,
         * registros y BCP.
         */
        btnCargar.setOnAction(e -> {
            try{
                FileChooser fileChooser = new FileChooser();
                fileChooser.setTitle("Seleccionar archivo de código");
                File archivo = fileChooser.showOpenDialog(primaryStage);
                if (archivo != null) {
                    String contenido = Files.readString(archivo.toPath());
                    List<String> codigoBinario = ControladorAsignado.CargarPrograma(contenido);
                    String[] arregloEnsamblador = contenido.split("[\r?\n]+");
                    List<String> codigoEnsamblador = Arrays.asList(arregloEnsamblador);
                    tablaCodigo.getItems().clear();
                    for(int posicion = 0; posicion < codigoEnsamblador.size(); posicion++){
                        String instruccionTexto = codigoEnsamblador.get(posicion);
                        String instruccionBinaria = codigoBinario.get(posicion);
                        Instruccion fila = new Instruccion(instruccionTexto, instruccionBinaria);
                        tablaCodigo.getItems().add(fila);
                    }
                    ActualizarMemoria(tablaRAM);
                    ActualizarRegistros(tablaRegistros);
                    ActualizarBCP(lblID, lblEstado, lblPC, lblTamano, lblInicio);
                }
                
            }
            catch(Exception error){
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Error al cargar programa");
                alert.setHeaderText("Ocurrió un error");
                alert.setContentText(error.getMessage());
                alert.showAndWait();
            }
        });

        /**
         * Maneja el evento de ejecutar una instrucción.
         * Ejecuta una instrucción en la computadora virtual y actualiza las vistas
         * de la memoria, registros y BCP.
         */
        btnEjecutar.setOnAction(e -> {
            try{
                ControladorAsignado.EjecutarInstruccion();
                ActualizarMemoria(tablaRAM);
                ActualizarRegistros(tablaRegistros);
                ActualizarBCP(lblID, lblEstado, lblPC, lblTamano, lblInicio);
            }
            catch(Exception error){
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Error al ejeutar el programa");
                alert.setHeaderText("Ocurrió un error");
                alert.setContentText(error.getMessage());
                alert.showAndWait();
            }
        });

        HBox barraBotones = new HBox(btnCargar, btnEjecutar);
        barraBotones.setSpacing(15);
        barraBotones.setAlignment(Pos.CENTER);

        // ===== Layout General =====
        HBox filaSuperior = new HBox(seccionCodigo, seccionRAM);
        filaSuperior.setSpacing(20);
        filaSuperior.setAlignment(Pos.CENTER);

        HBox filaInferior = new HBox(seccionRegistros, vistaBCP);
        filaInferior.setSpacing(20);
        filaInferior.setAlignment(Pos.CENTER);

        VBox layoutPrincipal = new VBox(barraBotones, filaSuperior, filaInferior);
        layoutPrincipal.setSpacing(20);
        layoutPrincipal.setPadding(new Insets(20));
        layoutPrincipal.setAlignment(Pos.CENTER);

        Scene scene = new Scene(layoutPrincipal, 900, 600);

        primaryStage.setTitle("Simulador de Arquitectura");
        primaryStage.setScene(scene);
        primaryStage.centerOnScreen();
        primaryStage.show();
        
        try{
            ControladorAsignado = new Controlador();
        }
        catch(Exception e){
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Error al iniciar");
            alert.setHeaderText("Ocurrió un error");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }

    /**
     * Actualiza la vista de la memoria en la interfaz gráfica.
     *
     * @param tablaRAM La tabla que muestra la memoria RAM.
     * @throws Exception Si ocurre un error al acceder a la memoria.
     */
    private void ActualizarMemoria(TableView<RAMCelda> tablaRAM) throws Exception{
        tablaRAM.getItems().clear();
        Map<Integer, String> ram = ControladorAsignado.TraerMemoria();
        for(int posicion = 0; posicion < 100; posicion++){
            String dato = ram.get(posicion);
            RAMCelda celda = new RAMCelda(Integer.toString(posicion), dato);
            tablaRAM.getItems().add(celda);
        }
    }
    
    /**
     * Actualiza la vista de los registros en la interfaz gráfica.
     *
     * @param tablaRegistros La tabla que muestra los registros de la CPU.
     * @throws Exception Si ocurre un error al acceder a los registros.
     */
    private void ActualizarRegistros(TableView<Registro> tablaRegistros) throws Exception{
        tablaRegistros.getItems().clear();
        Map<String, String> registros = ControladorAsignado.TraerRegistros();
        Registro registro = new Registro("AC", registros.get("AC"));
        tablaRegistros.getItems().add(registro);
        registro = new Registro("PC", registros.get("PC"));
        tablaRegistros.getItems().add(registro);
        registro = new Registro("IR", registros.get("IR"));
        tablaRegistros.getItems().add(registro);
        registro = new Registro("AX", registros.get("AX"));
        tablaRegistros.getItems().add(registro);
        registro = new Registro("BX", registros.get("BX"));
        tablaRegistros.getItems().add(registro);
        registro = new Registro("CX", registros.get("CX"));
        tablaRegistros.getItems().add(registro);
        registro = new Registro("DX", registros.get("DX"));
        tablaRegistros.getItems().add(registro);
        
    }
    
    /**
     * Actualiza la vista del BCP en la interfaz gráfica.
     *
     * @param id Label para mostrar el ID del BCP.
     * @param estado Label para mostrar el estado del BCP.
     * @param pc Label para mostrar el valor del PC del BCP.
     * @param tamano Label para mostrar el tamaño del BCP.
     * @param direccionInicio Label para mostrar la dirección de inicio del BCP.
     * @throws Exception Si ocurre un error al acceder a los datos del BCP.
     */
    private void ActualizarBCP(Label id, Label estado, Label pc, Label tamano, Label direccionInicio) throws Exception{
        Map<String, String> datos = ControladorAsignado.TraerDatosBCP();
        id.setText(datos.get("ID"));
        estado.setText(datos.get("ESTADO"));
        pc.setText(datos.get("PC"));
        tamano.setText(datos.get("TAMANO"));
        direccionInicio.setText(datos.get("INICIO"));
    }

    /**
     * Crea una tarjeta estilizada con un título y contenido.
     *
     * @param titulo El título de la tarjeta.
     * @param contenido El contenido que se mostrará dentro de la tarjeta.
     * @return Un VBox que representa la tarjeta.
     */
    private VBox crearCard(String titulo, javafx.scene.Node contenido) {
        Label header = new Label(titulo);
        header.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        VBox card = new VBox(header, contenido);
        card.setSpacing(10);
        card.setPadding(new Insets(15));
        card.setStyle("-fx-background-color: white; -fx-background-radius: 12; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 8, 0, 2, 2);");
        VBox.setVgrow(contenido, Priority.ALWAYS);
        return card;
    }

    // ===== Clases auxiliares para las tablas =====
    /**
     * Clase que representa una instrucción en la CPU.
     */
    public static class Instruccion {
        private String texto;
        private String binario;
        public Instruccion(String texto, String binario) { this.texto = texto; this.binario = binario; }
        public String getTexto() { return texto; }
        public String getBinario() { return binario; }
    }

    /**
     * Clase que representa una celda de la RAM.
     */
    public static class RAMCelda {
        private String direccion;
        private String contenido;
        public RAMCelda(String direccion, String contenido) { this.direccion = direccion; this.contenido = contenido; }
        public String getDireccion() { return direccion; }
        public String getContenido() { return contenido; }
    }

    /**
     * Clase que representa un registro de la CPU.
     */
    public static class Registro {
        private String nombre;
        private String valor;
        public Registro(String nombre, String valor) { this.nombre = nombre; this.valor = valor; }
        public String getNombre() { return nombre; }
        public String getValor() { return valor; }
    }

    /**
     * Método principal para lanzar la aplicación JavaFX.
     *
     * @param args Argumentos de línea de comandos.
     */
    public static void main(String[] args) {
        launch(args);
    }
}
