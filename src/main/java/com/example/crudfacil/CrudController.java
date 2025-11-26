package com.example.crudfacil;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;

public class CrudController {

    private final ObservableList<Persona> personas = FXCollections.observableArrayList();

    // Campos y lista que se usarán desde el MainApp
    private TextField campoNombre;
    private TextField campoEdad;
    private ListView<Persona> listaPersonas;

    public CrudController(TextField campoNombre, TextField campoEdad, ListView<Persona> listaPersonas) {
        this.campoNombre = campoNombre;
        this.campoEdad = campoEdad;
        this.listaPersonas = listaPersonas;
        this.listaPersonas.setItems(personas);
    }

    // Método para agregar persona
    public void agregarPersona() {
        String nombre = campoNombre.getText().trim();
        String edadTexto = campoEdad.getText().trim();

        if (nombre.isEmpty() || edadTexto.isEmpty()) {
            mostrarAlerta("Por favor ingresa nombre y edad.");
            return;
        }

        try {
            int edad = Integer.parseInt(edadTexto);
            personas.add(new Persona(nombre, edad));
            campoNombre.clear();
            campoEdad.clear();
        } catch (NumberFormatException e) {
            mostrarAlerta("La edad debe ser un número válido.");
        }
    }

    // Método para eliminar persona
    public void eliminarPersona() {
        Persona seleccionada = listaPersonas.getSelectionModel().getSelectedItem();
        if (seleccionada != null) {
            personas.remove(seleccionada);
        } else {
            mostrarAlerta("Selecciona una persona para eliminar.");
        }
    }

    // Método para mostrar alertas
    private void mostrarAlerta(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Aviso");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
