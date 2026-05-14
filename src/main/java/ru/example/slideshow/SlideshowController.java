package ru.example.slideshow;

import javafx.animation.FadeTransition;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SlideshowController {

    @FXML private StackPane imageContainer;
    @FXML private ImageView imageView;
    @FXML private Label counterLabel;
    @FXML private Label infoLabel;
    @FXML private ComboBox<String> filterCombo;
    @FXML private Button prevButton;
    @FXML private Button nextButton;
    @FXML private Button firstButton;
    @FXML private Button lastButton;
    @FXML private Button autoPlayButton;

    private List<ImageFile> allImages = new ArrayList<>();
    private List<ImageFile> currentImages = new ArrayList<>();
    private Iterator<ImageFile> iterator;
    private boolean autoPlay = false;
    private javafx.animation.Animation autoPlayTimer;

    @FXML
    public void initialize() {
        loadImagesFromFolder();

        filterCombo.getItems().addAll("Все", "JPG", "PNG");
        filterCombo.setValue("Все");
        filterCombo.setOnAction(e -> applyFilter());

        applyFilter();

        prevButton.setOnAction(e -> previousImage());
        nextButton.setOnAction(e -> nextImage());
        firstButton.setOnAction(e -> firstImage());
        lastButton.setOnAction(e -> lastImage());
        autoPlayButton.setOnAction(e -> toggleAutoPlay());

        // Привязка размеров картинки к контейнеру
        imageView.fitWidthProperty().bind(imageContainer.widthProperty());
        imageView.fitHeightProperty().bind(imageContainer.heightProperty());
    }

    private void loadImagesFromFolder() {
        File folder = new File("photos");
        if (!folder.exists()) {
            folder.mkdir();
            return;
        }

        File[] files = folder.listFiles();
        if (files != null) {
            allImages = Arrays.stream(files)
                    .filter(f -> f.isFile() && isImageFile(f))
                    .map(ImageFile::new)
                    .collect(Collectors.toList());
        }
    }

    private boolean isImageFile(File file) {
        String name = file.getName().toLowerCase();
        return name.endsWith(".jpg") || name.endsWith(".jpeg") || name.endsWith(".png");
    }

    private void applyFilter() {
        String filter = filterCombo.getValue();

        if ("Все".equals(filter)) {
            currentImages = new ArrayList<>(allImages);
        } else {
            String ext = filter.equals("JPG") ? "jpg" : "png";
            currentImages = allImages.stream()
                    .filter(img -> img.getFile().getName().toLowerCase().endsWith(ext))
                    .collect(Collectors.toList());
        }

        if (iterator == null) {
            iterator = new Iterator<>(currentImages);
        } else {
            iterator.setItems(currentImages);
        }

        if (!currentImages.isEmpty()) {
            showCurrentImage();
        } else {
            imageView.setImage(null);
            counterLabel.setText("0 из 0");
            infoLabel.setText("Нет изображений");
        }
    }

    private void showCurrentImage() {
        if (currentImages.isEmpty()) return;

        ImageFile current = iterator.current();
        if (current != null && current.getThumbnail() != null) {
            applyFadeTransition(current.getThumbnail());
            updateCounter();
            infoLabel.setText(current.getInfo());
        }
    }

    private void applyFadeTransition(javafx.scene.image.Image newImage) {
        FadeTransition fadeOut = new FadeTransition(Duration.millis(200), imageView);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);
        fadeOut.setOnFinished(e -> {
            imageView.setImage(newImage);
            FadeTransition fadeIn = new FadeTransition(Duration.millis(200), imageView);
            fadeIn.setFromValue(0.0);
            fadeIn.setToValue(1.0);
            fadeIn.play();
        });
        fadeOut.play();
    }

    private void nextImage() {
        if (currentImages.isEmpty()) return;
        iterator.next();
        showCurrentImage();
    }

    private void previousImage() {
        if (currentImages.isEmpty()) return;
        iterator.previous();
        showCurrentImage();
    }

    private void firstImage() {
        if (currentImages.isEmpty()) return;
        iterator.first();
        showCurrentImage();
    }

    private void lastImage() {
        if (currentImages.isEmpty()) return;
        iterator.last();
        showCurrentImage();
    }

    private void updateCounter() {
        counterLabel.setText(iterator.getCurrentIndex() + " из " + iterator.getTotalCount());
    }

    private void toggleAutoPlay() {
        autoPlay = !autoPlay;
        autoPlayButton.setText(autoPlay ? "⏸" : "▶");

        if (autoPlay) {
            autoPlayTimer = new javafx.animation.Timeline(
                    new javafx.animation.KeyFrame(Duration.seconds(3), e -> nextImage())
            );
            autoPlayTimer.setCycleCount(javafx.animation.Animation.INDEFINITE);
            autoPlayTimer.play();
        } else {
            if (autoPlayTimer != null) {
                autoPlayTimer.stop();
            }
        }
    }
}