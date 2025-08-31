package com.example.madd;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class MediaViewer {
    private Stage stage;
    private String mediaPath;
    private GalleryView gallery;
    private Scene galleryScene;

    public MediaViewer(Stage stage, String mediaPath, GalleryView gallery, Scene galleryScene) {
        this.stage = stage;
        this.mediaPath = mediaPath;
        this.gallery = gallery;
        this.galleryScene = galleryScene;
    }

    public void showFullScreen() {
        BorderPane layout = new BorderPane();

        Image image = new Image(getClass().getResourceAsStream("/images/" + mediaPath));
        ImageView imageView = new ImageView(image);
        imageView.getStyleClass().add("photo-border");
        imageView.setPreserveRatio(true);
        imageView.setFitWidth(stage.getWidth());
        imageView.setFitHeight(stage.getHeight());

        layout.setCenter(imageView);

        Button backBtn = new Button("Back to Gallery");
        backBtn.getStyleClass().add("button");
        backBtn.setOnAction(e -> {
            stage.setFullScreen(false);
            stage.setScene(galleryScene);
        });

        HBox controls = new HBox(backBtn);
        controls.getStyleClass().add("hbox");
        controls.setAlignment(Pos.CENTER);
        controls.setSpacing(10);

        layout.setBottom(controls);

        Scene scene = new Scene(layout, 900, 600);
        scene.getStylesheets().add(getClass().getClassLoader().getResource("styles.css").toExternalForm());

        stage.setScene(scene);
        stage.setFullScreen(true);
    }

}
