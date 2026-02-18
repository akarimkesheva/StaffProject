module Staff {
    requires javafx.controls;
    requires java.sql;

    opens Staff to javafx.graphics;
}