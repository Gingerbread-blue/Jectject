////package se233;
////
////import javafx.application.Application;
////import javafx.beans.value.ChangeListener;
////import javafx.beans.value.ObservableValue;
////import javafx.scene.Scene;
////import javafx.scene.control.*;
////import javafx.scene.input.DragEvent;
////import javafx.scene.input.TransferMode;
////import javafx.scene.layout.*;
////import javafx.stage.Stage;
////import se233.model.*;
////import se233.pipeline.ConversionTask;
////
////import java.io.File;
////import java.util.List;
////import java.util.concurrent.ExecutorService;
////import java.util.concurrent.Executors;
////
////public class MainApp extends Application {
////
////    private ListView<FileItem> fileList;
////    private ChoiceBox<String> formatChoice;
////    private ChoiceBox<Integer> bitrateChoice;
////    private ChoiceBox<Integer> sampleRateChoice;
////    private ChoiceBox<Integer> channelChoice;
////
////    private final ExecutorService executor = Executors.newFixedThreadPool(4);
////
////    @Override
////    public void start(Stage stage) {
////        BorderPane root = new BorderPane();
////
////        //Dropzone
////        VBox dropZone = new VBox(10);
////        dropZone.setStyle("-fx-border-color: gray; -fx-border-style: dashed; -fx-padding: 40;");
////        Label dropLabel = new Label("Drag and Drop Audio Files Here");
////        fileList = new ListView<>();
////
////        //Custom cell: filename + progress bar
////        fileList.setCellFactory(param -> new ListCell<FileItem>() {
////            @Override
////            protected void updateItem(FileItem item, boolean empty) {
////                super.updateItem(item, empty);
////                if (empty || item == null) {
////                    setGraphic(null);
////                } else {
////                    HBox box = new HBox(10, new Label(new File(item.getFilePath()).getName()), item.getProgressBar());
////                    setGraphic(box);
////                }
////            }
////        });
////
////        dropZone.getChildren().addAll(dropLabel, fileList);
////        root.setCenter(dropZone);
////
////        // Config panel
////        VBox configPanel = new VBox(15);
////        configPanel.setStyle("-fx-padding: 30;");
////
////        formatChoice = new ChoiceBox<String>();
////        formatChoice.getItems().addAll("mp3", "wav", "m4a", "flac");
////        formatChoice.setValue("mp3");
////
////        bitrateChoice = new ChoiceBox<Integer>();
////        sampleRateChoice = new ChoiceBox<Integer>();
////        sampleRateChoice.getItems().addAll(22050, 44100, 48000);
////        channelChoice = new ChoiceBox<Integer>();
////        channelChoice.getItems().addAll(1, 2);
////
////        updateOptionsByFormat("mp3");
////
////        formatChoice.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<String>() {
////            @Override
////            public void changed(ObservableValue<? extends String> obs, String oldVal, String newVal) {
////                updateOptionsByFormat(newVal);
////            }
////        });
////
////        Button convertButton = new Button("Convert");
////
////        configPanel.getChildren().addAll(
////                new Label("Output Format:"), formatChoice,
////                new Label("Bitrate (kbps):"), bitrateChoice,
////                new Label("Sample Rate (Hz):"), sampleRateChoice,
////                new Label("Channels:"), channelChoice,
////                convertButton
////        );
////
////        root.setRight(configPanel);
////
////        // Drag and drop events
////        fileList.setOnDragOver(event -> {
////            if (event.getGestureSource() != fileList && event.getDragboard().hasFiles()) {
////                event.acceptTransferModes(TransferMode.COPY);
////            }
////            event.consume();
////        });
////
////        fileList.setOnDragDropped((DragEvent event) -> {
////            List<File> files = event.getDragboard().getFiles();
////            for (File f : files) {
////                if (isSupportedFormat(f)) {
////                    fileList.getItems().add(new FileItem(f.getAbsolutePath()));
////                } else {
////                    Alert alert = new Alert(Alert.AlertType.WARNING, "Unsupported file: " + f.getName());
////                    alert.showAndWait();
////                }
////            }
////            event.setDropCompleted(true);
////            event.consume();
////        });
////
////        // Convert button
////        convertButton.setOnAction(e -> startConversion());
////
////        Scene scene = new Scene(root, 700, 500);
////        stage.setTitle("Audio Converter");
////        stage.setScene(scene);
////        stage.show();
////    }
////
////    private void startConversion() {
////        File outputDir = new File(System.getProperty("user.home") + "/AudioConverterOutput");
////        if (!outputDir.exists()) outputDir.mkdirs();
////
////        for (FileItem item : fileList.getItems()) {
////            ConversionConfig config = new ConversionConfig(
////                    formatChoice.getValue(),
////                    bitrateChoice.isDisabled() ? - 1 : bitrateChoice.getValue(),
////                    sampleRateChoice.getValue(),
////                    channelChoice.getValue()
////            );
////            AudioFile af = new AudioFile(item.getFilePath());
////            executor.submit(new ConversionTask(af, config, outputDir, item.getProgressBar()));
////        }
////    }
////
////    private void updateOptionsByFormat(String format) {
////        bitrateChoice.getItems().clear();
////
////        switch (format) {
////            case "mp3":
////                bitrateChoice.getItems().addAll(64000, 128000, 192000, 256000, 320000);
////                bitrateChoice.setDisable(false);
////                bitrateChoice.setValue(128000);
////                break;
////
////            case "wav":
////                bitrateChoice.setDisable(true);
////                break;
////
////            case "m4a":
////                bitrateChoice.getItems().addAll(96000, 128000, 192000, 256000);
////                bitrateChoice.setDisable(false);
////                bitrateChoice.setValue(128000);
////                break;
////
////            case "flac":
////                bitrateChoice.setDisable(true);
////                break;
////        }
////    }
////
////    private boolean isSupportedFormat(File f) {
////        String name = f.getName().toLowerCase();
////        return name.endsWith(".mp3") || name.endsWith(".wav") || name.endsWith(".m4a") || name.endsWith(".flac");
////    }
////
////    public static void main(String[] args) {
////        launch();
////    }
////}
//
//package se233;
//
//import javafx.application.Application;
//import javafx.beans.value.ChangeListener;
//import javafx.beans.value.ObservableValue;
//import javafx.scene.Scene;
//import javafx.scene.control.*;
//import javafx.scene.input.DragEvent;
//import javafx.scene.input.TransferMode;
//import javafx.scene.layout.*;
//import javafx.stage.Stage;
//import se233.model.*;
//import se233.pipeline.ConversionTask;
//
//import java.io.File;
//import java.util.List;
//import java.util.concurrent.ExecutorService;
//import java.util.concurrent.Executors;
//
//public class MainApp extends Application {
//
//    private ListView<FileItem> fileList;
//    private ChoiceBox<String> formatChoice;
//    private ChoiceBox<Integer> sampleRateChoice;
//    private ChoiceBox<Integer> channelChoice;
//    private Slider qualitySlider;
//    private Label qualityLabel;
//
//    private final ExecutorService executor = Executors.newFixedThreadPool(4);
//
//    @Override
//    public void start(Stage stage) {
//        BorderPane root = new BorderPane();
//
//        // Drop zone
//        VBox dropZone = new VBox(10);
//        dropZone.setStyle("-fx-border-color: gray; -fx-border-style: dashed; -fx-padding: 40;");
//        Label dropLabel = new Label("Drag and Drop Audio Files Here");
//        fileList = new ListView<>();
//
//        // Custom cell
//        fileList.setCellFactory(param -> new ListCell<FileItem>() {
//            @Override
//            protected void updateItem(FileItem item, boolean empty) {
//                super.updateItem(item, empty);
//                if (empty || item == null) {
//                    setGraphic(null);
//                } else {
//                    HBox box = new HBox(10, new Label(new File(item.getFilePath()).getName()), item.getProgressBar());
//                    setGraphic(box);
//                }
//            }
//        });
//
//        dropZone.getChildren().addAll(dropLabel, fileList);
//        root.setCenter(dropZone);
//
//        // Config panel
//        VBox configPanel = new VBox(15);
//        configPanel.setStyle("-fx-padding: 20;");
//
//        // Format choice
//        formatChoice = new ChoiceBox<>();
//        formatChoice.getItems().addAll("mp3", "wav", "m4a", "flac");
//        formatChoice.setValue("mp3");
//
//        // Quality slider
//        qualitySlider = new Slider(64000, 320000, 128000);
//        qualitySlider.setShowTickLabels(true);
//        qualitySlider.setShowTickMarks(true);
//        qualitySlider.setMajorTickUnit(64000);
//        qualitySlider.setMinorTickCount(0);
//        qualitySlider.setBlockIncrement(64000);
//
//        qualityLabel = new Label("128 kbps (Standard)");
//
//        qualitySlider.valueProperty().addListener((obs, oldVal, newVal) -> {
//            int bitrate = (newVal.intValue() / 1000) * 1000;
//            if (bitrate <= 64000) {
//                qualityLabel.setText("64 kbps (Economy)");
//            } else if (bitrate <= 128000) {
//                qualityLabel.setText("128 kbps (Standard)");
//            } else if (bitrate <= 192000) {
//                qualityLabel.setText("192 kbps (Good)");
//            } else {
//                qualityLabel.setText("320 kbps (Best)");
//            }
//        });
//
//        // Advanced settings
//        sampleRateChoice = new ChoiceBox<>();
//        sampleRateChoice.getItems().addAll(22050, 44100, 48000);
//        sampleRateChoice.setValue(44100);
//
//        channelChoice = new ChoiceBox<>();
//        channelChoice.getItems().addAll(1, 2);
//        channelChoice.setValue(2);
//
//        Button convertButton = new Button("Convert");
//
//        configPanel.getChildren().addAll(
//                new Label("Output Format:"), formatChoice,
//                new Label("Quality:"), qualitySlider, qualityLabel,
//                new Label("Sample Rate (Hz):"), sampleRateChoice,
//                new Label("Channels:"), channelChoice,
//                convertButton
//        );
//
//        root.setRight(configPanel);
//
//        // Drag and drop
//        fileList.setOnDragOver(event -> {
//            if (event.getGestureSource() != fileList && event.getDragboard().hasFiles()) {
//                event.acceptTransferModes(TransferMode.COPY);
//            }
//            event.consume();
//        });
//
//        fileList.setOnDragDropped((DragEvent event) -> {
//            List<File> files = event.getDragboard().getFiles();
//            for (File f : files) {
//                if (isSupportedFormat(f)) {
//                    fileList.getItems().add(new FileItem(f.getAbsolutePath()));
//                } else {
//                    Alert alert = new Alert(Alert.AlertType.WARNING, "Unsupported file: " + f.getName());
//                    alert.showAndWait();
//                }
//            }
//            event.setDropCompleted(true);
//            event.consume();
//        });
//
//        // Convert action
//        convertButton.setOnAction(e -> startConversion());
//
//        Scene scene = new Scene(root, 900, 500);
//        stage.setTitle("SE233 Audio Converter");
//        stage.setScene(scene);
//        stage.show();
//    }
//
//    private void startConversion() {
//        File outputDir = new File(System.getProperty("user.home") + "/AudioConverterOutput");
//        if (!outputDir.exists()) outputDir.mkdirs();
//
//        for (FileItem item : fileList.getItems()) {
//            ConversionConfig config = new ConversionConfig(
//                    formatChoice.getValue(),
//                    (int) qualitySlider.getValue(), // ใช้ค่า bitrate จาก slider
//                    sampleRateChoice.getValue(),
//                    channelChoice.getValue()
//            );
//            AudioFile af = new AudioFile(item.getFilePath());
//            executor.submit(new ConversionTask(af, config, outputDir, item.getProgressBar()));
//        }
//    }
//
//    private boolean isSupportedFormat(File f) {
//        String name = f.getName().toLowerCase();
//        return name.endsWith(".mp3") || name.endsWith(".wav") || name.endsWith(".m4a") || name.endsWith(".flac");
//    }
//
//    public static void main(String[] args) {
//        launch();
//    }
//}

package se233;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.DragEvent;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import se233.model.*;
import se233.pipeline.ConversionTask;

import java.io.File;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainApp extends Application {

    private ListView<FileItem> fileList;
    private ChoiceBox<String> formatChoice;
    private ChoiceBox<Integer> sampleRateChoice;
    private ChoiceBox<Integer> channelChoice;
    private Slider qualitySlider;
    private Label qualityLabel;

    private final ExecutorService executor = Executors.newFixedThreadPool(4);

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();

        // Drop zone
        VBox dropZone = new VBox(10);
        dropZone.setStyle("-fx-border-color: gray; -fx-border-style: dashed; -fx-padding: 40;");
        Label dropLabel = new Label("Drag and Drop Audio Files Here");
        fileList = new ListView<>();

        fileList.setCellFactory(param -> new ListCell<FileItem>() {
            @Override
            protected void updateItem(FileItem item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setGraphic(null);
                } else {
                    HBox box = new HBox(10, new Label(new File(item.getFilePath()).getName()), item.getProgressBar());
                    setGraphic(box);
                }
            }
        });

        dropZone.getChildren().addAll(dropLabel, fileList);
        root.setCenter(dropZone);

        // Config panel
        VBox configPanel = new VBox(15);
        configPanel.setStyle("-fx-padding: 30;");

        // Format
        formatChoice = new ChoiceBox<>();
        formatChoice.getItems().addAll("mp3", "wav", "m4a", "flac");
        formatChoice.setValue("mp3");

        // Quality slider
        qualitySlider = new Slider(64000, 320000, 128000);
        qualitySlider.setShowTickLabels(true);
        qualitySlider.setShowTickMarks(true);
        qualitySlider.setMajorTickUnit(64000);
        qualitySlider.setMinorTickCount(0);
        qualitySlider.setBlockIncrement(64000);

        qualityLabel = new Label("128 kbps (Standard)");
        qualitySlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            int bitrate = (newVal.intValue() / 1000) * 1000;
            if (bitrate <= 64000) {
                qualityLabel.setText("64 kbps (Economy)");
            } else if (bitrate <= 128000) {
                qualityLabel.setText("128 kbps (Standard)");
            } else if (bitrate <= 192000) {
                qualityLabel.setText("192 kbps (Good)");
            } else {
                qualityLabel.setText("320 kbps (Best)");
            }
        });

        // Sample Rate
        sampleRateChoice = new ChoiceBox<>();
        sampleRateChoice.getItems().addAll(22050, 44100, 48000);
        sampleRateChoice.setValue(44100);

        // Channels
        channelChoice = new ChoiceBox<>();
        channelChoice.getItems().addAll(1, 2);
        channelChoice.setValue(2);

        Button convertButton = new Button("Convert");

        configPanel.getChildren().addAll(
                new Label("Output Format:"), formatChoice,
                new Label("Quality:"), qualitySlider, qualityLabel,
                new Label("Sample Rate (Hz):"), sampleRateChoice,
                new Label("Channels:"), channelChoice,
                convertButton
        );

        root.setRight(configPanel);

        // Drag and drop
        fileList.setOnDragOver(event -> {
            if (event.getGestureSource() != fileList && event.getDragboard().hasFiles()) {
                event.acceptTransferModes(TransferMode.COPY);
            }
            event.consume();
        });

        fileList.setOnDragDropped((DragEvent event) -> {
            List<File> files = event.getDragboard().getFiles();
            for (File f : files) {
                if (isSupportedFormat(f)) {
                    fileList.getItems().add(new FileItem(f.getAbsolutePath()));
                } else {
                    Alert alert = new Alert(Alert.AlertType.WARNING, "Unsupported file: " + f.getName());
                    alert.showAndWait();
                }
            }
            event.setDropCompleted(true);
            event.consume();
        });

        // Convert
        convertButton.setOnAction(e -> startConversion());

        Scene scene = new Scene(root, 700, 500);
        stage.setTitle("Audio Converter");
        stage.setScene(scene);
        stage.show();
    }

    private void startConversion() {
        File outputDir = new File(System.getProperty("user.home") + "/AudioConverterOutput");
        if (!outputDir.exists()) outputDir.mkdirs();

        for (FileItem item : fileList.getItems()) {
            ConversionConfig config = new ConversionConfig(
                    formatChoice.getValue(),
                    (int) qualitySlider.getValue(),   // bitrate จาก slider
                    sampleRateChoice.getValue(),
                    channelChoice.getValue()
            );
            AudioFile af = new AudioFile(item.getFilePath());
            executor.submit(new ConversionTask(af, config, outputDir, item.getProgressBar()));
        }
    }

    private boolean isSupportedFormat(File f) {
        String name = f.getName().toLowerCase();
        return name.endsWith(".mp3") || name.endsWith(".wav") || name.endsWith(".m4a") || name.endsWith(".flac");
    }

    public static void main(String[] args) {
        launch();
    }
}

