package sn.isi.javafx.diti4_db_java_fx.metier;


import javafx.collections.ObservableList;
import sn.isi.javafx.diti4_db_java_fx.dao.PersonneRepository;
import sn.isi.javafx.diti4_db_java_fx.model.Personne;

import java.sql.SQLException;
import java.util.List;

public class PersonneService {
    public final PersonneRepository personneRepository;

    public PersonneService() {
        this.personneRepository = new PersonneRepository() ;
    }

    public void addPersonne(Personne personne){
        try {
            personneRepository.add(personne);
        } catch (SQLException e) {
            throw new RuntimeException("Erreur d'ajout d'une personne");
        }
    }
    public void updatePersonne(Personne personne){
        try {
            personneRepository.update(personne);
        } catch (SQLException e) {
            throw new RuntimeException("Erreur de mise a jour d'une personne");
        }
    }
    public ObservableList<Personne> getAll(){
        try {
           return personneRepository.getAll();
        } catch (SQLException e) {
            throw new RuntimeException("Erreur de récuperation");
        }
    }

    public void deletePersone(int id){
        try {
            personneRepository.delete(id);
        } catch (SQLException e) {
            throw new RuntimeException("Erreur de suppression");
        }
    }
    public ObservableList<Personne> getSearch(String data){
        try {
            return personneRepository.getSearch(data);
        } catch (SQLException e) {
            throw new RuntimeException("Erreur de récuperation");
        }
    }

}
