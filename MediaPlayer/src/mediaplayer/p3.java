
package mediaplayer;

import java.io.File;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class p3 extends Application {

    private MediaPlayer player;

    @Override
    public void start(Stage stage) {

        // Label
        Label label = new Label("Enter Audio URL or File Path:");

        // Text field
        TextField urlField = new TextField();
        urlField.setPromptText("Enter audio URL or file path here");
        urlField.setPrefWidth(350);

        // Buttons
        Button playButton = new Button("Play");
        Button pauseButton = new Button("Pause");
        Button stopButton = new Button("Stop");

        pauseButton.setDisable(true);
        stopButton.setDisable(true);

        // Status label
        Label status = new Label("Enter audio URL and click Play");

        // Play button action
        playButton.setOnAction(e -> {

            try {
                // If audio is already loaded, resume it
                if (player != null) {
                    player.play();
                    status.setText("Playing audio...");
                    pauseButton.setDisable(false);
                    stopButton.setDisable(false);
                    return;
                }

                String url = urlField.getText().trim();

                if (url.isEmpty()) {
                    status.setText("Please enter an audio URL or file path!");
                    return;
                }

                Media media;

                // Check internet URL or local file path
                if (url.startsWith("http://") || url.startsWith("https://")) {

                    media = new Media(url);

                } else {

                    File file = new File(url.replace("\"", ""));

                    if (!file.exists() || !file.isFile()) {
                        status.setText("Audio file not found!");
                        return;
                    }

                    media = new Media(file.toURI().toString());
                }

                // Create MediaPlayer
                MediaPlayer newPlayer = new MediaPlayer(media);
                player = newPlayer;

                status.setText("Loading audio...");

                // When audio is ready
                newPlayer.setOnReady(() -> {
                    status.setText("Audio loaded! Playing...");
                    newPlayer.play();
                    pauseButton.setDisable(false);
                    stopButton.setDisable(false);
                });

                // When audio finishes
                newPlayer.setOnEndOfMedia(() -> {
                    status.setText("Audio finished!");
                    pauseButton.setDisable(true);
                    stopButton.setDisable(true);
                });

                // Error handling
                newPlayer.setOnError(() -> {
                    status.setText("Error loading audio!");
                    System.out.println(newPlayer.getError());
                });

            } catch (Exception ex) {

                status.setText("Invalid URL or audio file!");
                ex.printStackTrace();
            }
        });

        // Pause button action
        pauseButton.setOnAction(e -> {

            if (player != null) {
                player.pause();
                status.setText("Audio paused!");
            }
        });

        // Stop button action
        stopButton.setOnAction(e -> {

            if (player != null) {
                player.stop();
                status.setText("Audio stopped!");
                pauseButton.setDisable(true);
                stopButton.setDisable(true);
            }
        });

        // Layout
        VBox root = new VBox(15,
                label,
                urlField,
                playButton,
                pauseButton,
                stopButton,
                status
        );

        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-padding: 20;");

        // Scene
        Scene scene = new Scene(root, 450, 350);

        stage.setTitle("JavaFX Audio Player");
        stage.setScene(scene);
        stage.show();
    }

    // Close audio when application exits
    @Override
    public void stop() {
        if (player != null) {
            player.stop();
            player.dispose();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
