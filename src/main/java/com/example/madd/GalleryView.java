package com.example.madd;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class GalleryView {
    private Stage stage;
    private FlowPane thumbnailPane;
    private TextField searchBox;

    private GridPane gridPane;

    private FlowPane albumPane;

    private List<Album> albums = new ArrayList<>();

    public GalleryView(Stage stage){
        this.stage = stage;

        albums.add(new Album("Tech", Arrays.asList("steering.jpg")));

        Label header = new Label("MaddGallery");
        header.getStyleClass().add("gallery-header");
        header.setAlignment(Pos.CENTER);

        searchBox = new TextField();
        searchBox.setPromptText("Search photos...");
        searchBox.setMaxWidth(300);
        searchBox.textProperty().addListener((obs, oldVal, newVal) -> filterThumbnails(newVal));

        thumbnailPane = new FlowPane();
        thumbnailPane.setPadding(new Insets(20));
        thumbnailPane.setHgap(15);
        thumbnailPane.setVgap(15);
        thumbnailPane.setAlignment(Pos.CENTER);
        thumbnailPane.getStyleClass().add("flow-pane");

        loadThumbnails();

        VBox topBox = new VBox(header, searchBox);
        topBox.setAlignment(Pos.CENTER);
        topBox.setSpacing(10);
        topBox.setPadding(new Insets(10, 0, 10, 0));

        root = new BorderPane();
        root.setTop(topBox);
        BorderPane.setAlignment(topBox, Pos.CENTER);
        BorderPane.setMargin(searchBox, new Insets(10, 0, 10, 0));

        ScrollPane scrollPane = new ScrollPane(thumbnailPane);
        scrollPane.setFitToWidth(true);
        root.setCenter(scrollPane);

        gridPane = new GridPane();
        addButtonsAndLabels();
    }
    private boolean isVideo(String media) {
        String lower = media.toLowerCase();
        return lower.endsWith(".mp4");
    }

    private void showAlbums(){
        albumPane = new FlowPane();
        albumPane.setPadding(new Insets(20));
        albumPane.setHgap(15);
        albumPane.setVgap(15);
        albumPane.setAlignment(Pos.CENTER);

        for (Album album: albums){
            Label albumLabel = new Label(album.getName());
            albumLabel.getStyleClass().add("album-label");

            Image coverImage = new Image(getClass().getResourceAsStream("/images/woman-with-robot-face-word-robot-left_935552-119.jpg"));
            ImageView coverView = new ImageView(coverImage);
            coverView.setFitHeight(150);
            coverView.setFitWidth(150);
            coverView.setPreserveRatio(true);

            VBox albumBox = new VBox(coverView, albumLabel);
            albumBox.setAlignment(Pos.CENTER);
            albumBox.setSpacing(5);
            albumBox.getStyleClass().add("album-box");

            albumBox.setOnMouseClicked(e -> {
                showAlbumMedia(album);
            });

            albumPane.getChildren().add(albumBox);
        }
        root.setCenter(albumPane);
        root.setTop(null);
    }

    private void showAlbumMedia(Album album){
        Button backToAlbumsBtn = new Button("Back to Albums");
        backToAlbumsBtn.setOnAction(e -> showAlbums());

        HBox topBox = new HBox(backToAlbumsBtn, searchBox);
        topBox.setSpacing(10);
        topBox.setAlignment(Pos.CENTER_LEFT);

        root.setTop(topBox);

        thumbnailBoxes.clear();
        thumbnailPane.getChildren().clear();

        for (String media : album.getMediaFiles()){
            try {
                VBox vBox;
                VBox box;
                if (isVideo(media)) {
                    Image videoThumbnail = new Image(getClass().getResourceAsStream("/images/woman-with-robot-face-word-robot-left_935552-119.jpg"));
                    ImageView thumbnail = getImageView(media, videoThumbnail);

                    Label label = new Label(media.contains(".") ? media.substring(0, media.lastIndexOf('.')) : media);
                    label.getStyleClass().add("photo-label");

                    box = new VBox(thumbnail, label);
                    box.setAlignment(Pos.CENTER);
                    box.setSpacing(5);
                } else {
                    Image image = new Image(getClass().getResourceAsStream("/images/" + media));
                    ImageView thumbnail = getImageView(media, image);

                    Label label = new Label(media.contains(".") ? media.substring(0, media.lastIndexOf('.')) : media);
                    label.getStyleClass().add("photo-label");

                    box = new VBox(thumbnail, label);
                    box.setAlignment(Pos.CENTER);
                    box.setSpacing(5);
                }
                thumbnailBoxes.add(box);
                thumbnailPane.getChildren().add(box);
            } catch (Exception e){
                System.out.println("Error loading media: " + media + " - " + e.getMessage());
            }
        }

        ScrollPane scrollPane = new ScrollPane(thumbnailPane);
        scrollPane.setFitToWidth(true);
        root.setCenter(scrollPane);
    }

    private static final String[] images = {
            "woman-with-robot-face-word-robot-left_935552-119.jpg",
            "steering.jpg",
            "QR_code.png",
            "Download-MediaMonkey-Gold-5.0.png",
            "women_clothing.jpg",
            "Dua_Lipa_-_Love_Again_cover_art.png",
            "FB_IMG_1754315448069.jpg",
            "SZA.jpg",
            "Tate_McRae_-_So_Close_to_What.png",
            "The_Kid_Laroi_-_Love_Again.png",
            "Trolls_Soundtrack_Album_Cover.png",
            "The_Rose_Song_cover.jpeg",
            "The_Kid_Laroi_and_Justin_Bieber_-_Stay.png",
            "Selena_Gomez_and_Benny_Blanco_-_Younger_and_Hotter_Than_Me.png",
            "losing you.jpg",
            "images-1.jpeg",
            "FocusOfficalCover.jpg",
            "FB_IMG_1755839302634.jpg",
            "FB_IMG_1755519987560.jpg"
    };

    private List<VBox> thumbnailBoxes = new ArrayList<>();


    private BorderPane root;

    public BorderPane getView(){
        return root;
    }

    private void loadThumbnails() {
        thumbnailBoxes.clear();
        thumbnailPane.getChildren().clear();

        for (String img : images) {
            InputStream is = getClass().getResourceAsStream("/images/" + img);
            if (is == null){
                System.out.println("Image resource not found: " + img);
            }else {
                System.out.println("Image resource found: " + img);
            }
            Image image = new Image(is);
            try {
                //Image image = new Image(getClass().getResourceAsStream("/images/" + img));
                ImageView thumbnail = getImageView(img, image);

                String name = null;
                switch (img){
                    case "woman-with-robot-face-word-robot-left_935552-119.jpg": name = "Robot Woman"; break;
                    case "steering.jpg": name = "Steering"; break;
                    case "QR_code.png": name = "QR Code"; break;
                    case "Download-MediaMonkey-Gold-5.0.png": name = "Media Monkey"; break;
                    case "women_clothing.jpg": name = "Women Clothes"; break;
                    case "Dua_Lipa_-_Love_Again_cover_art.png": name = "Love Again"; break;
                    case "FB_IMG_1754315448069.jpg": name = "Nicki Minaj Painting"; break;
                    case "SZA.jpg": name = "SZA - SOS"; break;
                    case "Tate_McRae_-_So_Close_to_What.png": name = "So Close To What"; break;
                    case "The_Kid_Laroi_-_Love_Again.png": name = "Love Again"; break;
                    case "Trolls_Soundtrack_Album_Cover.png": name = "They Don't Know"; break;
                    case "The_Rose_Song_cover.jpeg": name = "Rose Song"; break;
                    case "The_Kid_Laroi_and_Justin_Bieber_-_Stay.png": name = "Stay"; break;
                    case "Selena_Gomez_and_Benny_Blanco_-_Younger_and_Hotter_Than_Me.png": name = "Younger & Hotter Then Me"; break;
                    case "losing you.jpg": name = "Losing You"; break;
                    case "images-1.jpeg": name = "BLACKPINK - JUMP"; break;
                    case "FocusOfficalCover.jpg": name = "Ariana Grande - Focus"; break;
                    case "FB_IMG_1755839302634.jpg": name = "Sassy Sticker"; break;
                    case "FB_IMG_1755519987560.jpg": name = "Madd"; break;
                }
                Label label = new Label(name);
                label.getStyleClass().add("photo-label");

                VBox box = new VBox(thumbnail, label);
                box.setAlignment(Pos.CENTER);
                box.setSpacing(5);

                thumbnailBoxes.add(box);
                thumbnailPane.getChildren().add(box);
            } catch (Exception e) {
                System.out.println("Error loading image: " + img + " - " + e.getMessage());
            }
        }
    }

    private void addButtonsAndLabels(){
        int row = 0;
        int col = 0;

        for (int i = 0; i < 6; i++){
            VBox vBox = new VBox();

            Label label = new Label("Image " + (i + 1));
            Button button = new Button("View " + (i + 1));
            vBox.getChildren().addAll(label, button);

            gridPane.add(vBox, col, row);

            col++;
            if (col > 2) {
                col = 0;
                row++;
            }
        }
    }

    public GridPane getGridPane(){
        return gridPane;
    }

    private ImageView getImageView(String img, Image image) {
        ImageView thumbnail = new ImageView(image);
        thumbnail.setFitWidth(150);
        thumbnail.setFitHeight(150);
        thumbnail.setPreserveRatio(true);
        thumbnail.setSmooth(true);
        thumbnail.setCache(true);
        thumbnail.getStyleClass().add("image-view");

        thumbnail.setOnMouseClicked(event -> {
            Main mainApp = (Main) stage.getUserData();
            MediaViewer viewer = new MediaViewer(stage, img, this, mainApp.getGalleryScene());
            viewer.showFullScreen();
        });

        return thumbnail;
    }

    private void filterThumbnails(String filter) {
        String lowerFilter = filter.toLowerCase();

        thumbnailPane.getChildren().clear();

        List<VBox> filtered = thumbnailBoxes.stream()
                .filter(box -> {
                    Label label = (Label) box.getChildren().get(1);
                    return label.getText().toLowerCase().contains(lowerFilter);
                })
                .collect(Collectors.toList());

        thumbnailPane.getChildren().addAll(filtered);
    }
}
