package org.example.refuerzo_tema;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class HelloController {

    @FXML private TableView<Estudiante> tablaEstudiantes;
    @FXML private TableColumn<Estudiante, Integer> colId;
    @FXML private TableColumn<Estudiante, String>  colNombre;
    @FXML private TableColumn<Estudiante, Double>  colNota;

    @FXML private TextField txtNombre, txtNota;
    @FXML private Label lblMensaje;

    private ObservableList<Estudiante> lista = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colNota.setCellValueFactory(new PropertyValueFactory<>("nota"));

        cargarDatos();

        tablaEstudiantes.getSelectionModel().selectedItemProperty()
                .addListener((observable, filaAnterior, nuevo) -> {
                    if (nuevo != null) {
                        txtNombre.setText(nuevo.getNombre());
                        txtNota.setText(String.valueOf(nuevo.getNota()));
                    }
                });
    }

    private void cargarDatos() {
        lista.clear();
        String sql = "SELECT * FROM estudiantes ORDER BY id";

        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Estudiante(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getDouble("nota")
                ));
            }
            tablaEstudiantes.setItems(lista);

        } catch (SQLException e) {
            lblMensaje.setText("Error: " + e.getMessage());
        }
    }
}