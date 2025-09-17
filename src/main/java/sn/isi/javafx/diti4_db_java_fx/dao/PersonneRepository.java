package sn.isi.javafx.diti4_db_java_fx.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import sn.isi.javafx.diti4_db_java_fx.model.JPAUtil;
import sn.isi.javafx.diti4_db_java_fx.model.Personne;

import java.sql.Connection;
import java.sql.SQLException;

public class PersonneRepository {
    private Connection db;
    private EntityManager entityManager;

    public PersonneRepository() {
//        db = new DB().getConnection();
        entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();
    }

    public ObservableList<Personne> getAll() throws SQLException {
        ObservableList<Personne> list = FXCollections.observableArrayList();

        try {
//            entityManager
            if (!entityManager.isOpen()) {
                entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();
            }
            entityManager.getTransaction().begin();

            String jpql = "SELECT p FROM Personne p";
            TypedQuery<Personne> query = entityManager.createQuery(jpql, Personne.class);
            list.addAll(query.getResultList());

        } catch (Exception e) {
            System.out.println(e.getMessage());
            ;
        } finally {
            entityManager.close();
        }

        return list;
    }

    public void add(Personne personne) throws SQLException {
        try {
            if (!entityManager.isOpen()) {
                entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();
            }
            entityManager.getTransaction().begin();

            entityManager.persist(personne);
            entityManager.getTransaction().commit();

        } catch (Exception e) {
//           entityManager
            System.out.println(e.getMessage());
        } finally {
            entityManager.close();
        }
    }

    public void update(Personne personne) throws SQLException {
        try {
            if (!entityManager.isOpen()) {
                entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();
            }
            entityManager.getTransaction().begin();

            Personne p = entityManager.find(Personne.class, personne.getId());
            p.setNom(personne.getNom());
            p.setGenre(personne.getGenre());
            p.setAge(personne.getAge());
            p.setPrenom(personne.getPrenom());
            entityManager.getTransaction().commit();

        } catch (Exception e) {
//           entityManager
            System.out.println(e.getMessage());
        } finally {
            entityManager.close();
        }
    }


    public void delete(int id) throws SQLException {
        try {
            if (!entityManager.isOpen()) {
                entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();
            }
            entityManager.getTransaction().begin();

            Personne p = entityManager.find(Personne.class, id);
            entityManager.remove(p);
            entityManager.getTransaction().commit();

        } catch (Exception e) {
//           entityManager
            System.out.println(e.getMessage());
        } finally {
            entityManager.close();
        }


    }


    public ObservableList<Personne> getSearch(String data) throws SQLException {
        ObservableList<Personne> list = FXCollections.observableArrayList();

        try {
            if (!entityManager.isOpen()) {
                entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();
            }
            entityManager.getTransaction().begin();

            String jpql = "SELECT p FROM Personne p WHERE p.nom LIKE :data ";
            TypedQuery<Personne> query = entityManager.createQuery(jpql, Personne.class);

            query.setParameter("data", "%" + data + "%");

            list.addAll(query.getResultList());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            entityManager.close();
        }

        return list;
    }

}
