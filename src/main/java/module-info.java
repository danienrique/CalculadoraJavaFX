module alonso.daniel.lacalculadorafx {
    requires javafx.controls;
    requires javafx.fxml;

    opens alonso.daniel.lacalculadorafx to javafx.fxml;
    exports alonso.daniel.lacalculadorafx;
}
