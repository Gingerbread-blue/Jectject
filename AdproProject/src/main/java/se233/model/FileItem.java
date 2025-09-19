package se233.model;

import javafx.scene.control.ProgressBar;

public class FileItem {
    private final String filePath;
    private final ProgressBar progressBar;

    public FileItem(String filePath) {
        this.filePath = filePath;
        this.progressBar = new ProgressBar(0);
        this.progressBar.setPrefWidth(150);
    }

    public String getFilePath() {
        return filePath;
    }
    public ProgressBar getProgressBar() {
        return progressBar;
    }
}
