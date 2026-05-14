package ru.example.slideshow;

import javafx.scene.image.Image;
import java.io.File;

public class ImageFile {
    private File file;
    private Image thumbnail;
    private String name;
    private long size;

    public ImageFile(File file) {
        this.file = file;
        this.name = file.getName();
        this.size = file.length();
        loadThumbnail();
    }

    private void loadThumbnail() {
        try {
            this.thumbnail = new Image(file.toURI().toString(), 800, 600, true, true);
        } catch (Exception e) {
            this.thumbnail = null;
        }
    }

    public String getInfo() {
        String ext = name.substring(name.lastIndexOf(".") + 1).toUpperCase();
        double kb = size / 1024.0;
        return "Файл: " + name + "\nТип: " + ext + "\nРазмер: " + String.format("%.1f", kb) + " KB";
    }

    public File getFile() { return file; }
    public Image getThumbnail() { return thumbnail; }
    public String getName() { return name; }
}