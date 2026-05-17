module lk.ijse.javafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens lk.ijse.javafx to javafx.fxml;
    exports lk.ijse.javafx;
}
