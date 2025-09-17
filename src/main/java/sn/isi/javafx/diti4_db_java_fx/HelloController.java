package sn.isi.javafx.diti4_db_java_fx;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import sn.isi.javafx.diti4_db_java_fx.metier.PersonneService;
import sn.isi.javafx.diti4_db_java_fx.model.Personne;

import java.net.URL;
import java.util.ResourceBundle;

public class HelloController implements Initializable {
    private PersonneService personneService;

    @FXML
    private TextField c_age;

    @FXML
    private ComboBox<String> c_genre;

    @FXML
    private TextField c_id;

    @FXML
    private TextField c_nom;

    @FXML
    private TextField c_prenom;

    @FXML
    private TextField c_search;

    @FXML
    private TableColumn<Personne, Integer> t_age;

    @FXML
    private TableColumn<Personne, String> t_genre;

    @FXML
    private TableColumn<Personne, Integer> t_id;

    @FXML
    private TableColumn<Personne, String> t_nom;

    @FXML
    private TableColumn<Personne, String> t_prenom;

    @FXML
    private TableView<Personne> table_personne;


    @FXML
    void addPersonne(ActionEvent event) {
        try {
            Personne personne = new Personne();
            personne.setAge(Integer.parseInt(c_age.getText()));
            personne.setNom(c_nom.getText());
            personne.setPrenom(c_prenom.getText());
            personne.setGenre(c_genre.getValue());

            personneService.addPersonne(personne);
            refreshTable();
            clearFields();
        } catch (Exception e) {
            showError("Erreur d'ajout", e.getMessage());
        }
    }

    @FXML
    void updatePersonne(ActionEvent event) {
        try {
            Personne personne = new Personne();
            personne.setId(Integer.parseInt(c_id.getText()));
            personne.setAge(Integer.parseInt(c_age.getText()));
            personne.setNom(c_nom.getText());
            personne.setPrenom(c_prenom.getText());
            personne.setGenre(c_genre.getValue());

            personneService.updatePersonne(personne);
            refreshTable();
            clearFields();
        } catch (Exception e) {
            showError("Erreur de mise à jour", e.getMessage());
        }
    }

    @FXML
    void deletePersonne(ActionEvent event) {
        try {
            int id = Integer.parseInt(c_id.getText());
            personneService.deletePersone(id);
            refreshTable();
            clearFields();
        } catch (Exception e) {
            showError("Erreur de suppression", e.getMessage());
        }
    }

    @FXML
    void search(KeyEvent event) {
        try {
            String data = c_search.getText();
            ObservableList<Personne> personnes = personneService.getSearch(data);
            defineColonne();
            table_personne.setItems(personnes);
        } catch (Exception e) {
            showError("Erreur de recherche", e.getMessage());
        }
    }

    @FXML
    void chargementChamps(MouseEvent event) {
        Personne p = table_personne.getSelectionModel().getSelectedItem();
        if (p != null) {
            c_id.setText(String.valueOf(p.getId()));
            c_age.setText(String.valueOf(p.getAge()));
            c_nom.setText(p.getNom());
            c_prenom.setText(p.getPrenom());
            c_genre.setValue(p.getGenre());
        }
    }

    @FXML
    void clearChamps(ActionEvent event) {
        clearFields();
    }

    private void clearFields() {
        c_id.clear();
        c_age.clear();
        c_nom.clear();
        c_prenom.clear();
        c_genre.setValue(null);
    }

    private void refreshTable() {
        try {
            ObservableList<Personne> personnes = personneService.getAll();
            defineColonne();
            table_personne.setItems(personnes);

        } catch (Exception e) {
            showError("Erreur de rafraîchissement de la table", e.getMessage());
        }
    }

    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ObservableList<String> genres = FXCollections.observableArrayList(
                "HOMME",
                "FEMME"
        );
        c_genre.setItems(genres);
        this.personneService = new PersonneService();
        refreshTable();
    }
    private void defineColonne(){

        t_id.setCellValueFactory(new PropertyValueFactory<>("id"));
        t_nom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        t_prenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));
        t_age.setCellValueFactory(new PropertyValueFactory<>("age"));
        t_genre.setCellValueFactory(new PropertyValueFactory<>("genre"));
    }
}
