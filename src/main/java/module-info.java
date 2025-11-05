module studentmanagementsystem {
    requires javafx.controls;
    requires javafx.fxml;

    // Open the model package to JavaFX for reflection
    opens model to javafx.base;

    // Open the gui package to JavaFX for FXML injection
    opens gui to javafx.fxml;

    // Export packages
    exports gui;
    exports model;
    exports manage;
    exports data;
}