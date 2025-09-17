module sn.isi.javafx.diti4_db_java_fx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires jakarta.persistence;
    requires org.hibernate.orm.core;

    opens sn.isi.javafx.diti4_db_java_fx.model to org.hibernate.orm.core, javafx.base;

    opens sn.isi.javafx.diti4_db_java_fx to javafx.fxml;
    exports sn.isi.javafx.diti4_db_java_fx;
    exports sn.isi.javafx.diti4_db_java_fx.model;
}