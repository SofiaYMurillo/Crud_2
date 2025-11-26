package com.example.crudfacil;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {
        Label titulo = new Label("Lista de Personas");

        TextField campoNombre = new TextField();
        campoNombre.setPromptText("Nombre");

        TextField campoEdad = new TextField();
        campoEdad.setPromptText("Edad");

        ListView<Persona> listaPersonas = new ListView<>();

        Button btnAgregar = new Button("Agregar");
        Button btnEliminar = new Button("Eliminar");

        CrudController crud = new CrudController(campoNombre, campoEdad, listaPersonas);

        btnAgregar.setOnAction(e -> crud.agregarPersona());
        btnEliminar.setOnAction(e -> crud.eliminarPersona());

        VBox layout = new VBox(10, titulo, campoNombre, campoEdad, btnAgregar, listaPersonas, btnEliminar);
        layout.setStyle("-fx-padding: 15;");

        Scene scene = new Scene(layout, 350, 450);
        stage.setTitle("App CRUD Fácil");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
