//package se233.model;
//
//import java.io.File;
//
//public class AudioFile {
//    private final File file;
//
//    public AudioFile(String path) {
//        this.file = new File(path);
//    }
//
//    public String getPath() {
//        return file.getAbsolutePath();
//    }
//
//    public String getBaseName() {
//        String name = file.getName();
//        return name.contains(".") ? name.substring(0, name.lastIndexOf('.')) : name;
//    }
//}

package se233.model;

import java.io.File;

public class AudioFile {
    private final File file;

    public AudioFile(String path) {
        this.file = new File(path);
    }

    public String getPath() {
        return file.getAbsolutePath();
    }

    public String getBaseName() {
        String name = file.getName();
        int dot = name.lastIndexOf('.');
        return (dot == -1) ? name : name.substring(0, dot);
    }
}
