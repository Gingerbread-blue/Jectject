module se233.adproproject {
    requires javafx.controls;
    //requires javafx.fxml;
    requires ffmpeg;


    opens se233 to javafx.fxml;
    exports se233;
}