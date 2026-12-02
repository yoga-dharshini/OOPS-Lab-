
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

public class p4 extends Application {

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
        Label statusLabel = new Label("Status: STOPPED");

        // Play button action
        playButton.setOnAction(e -> {

            try {
                // Resume existing audio
                if (player != null) {

                    if (player.getStatus() == MediaPlayer.Status.READY
                            || player.getStatus() == MediaPlayer.Status.PAUSED
                            || player.getStatus() == MediaPlayer.Status.STOPPED) {

                        player.play();
                        statusLabel.setText("Status: PLAYING");

                        pauseButton.setDisable(false);
                        stopButton.setDisable(false);
                    }

                    return;
                }

                String url = urlField.getText().trim();

                if (url.isEmpty()) {
                    statusLabel.setText("Status: Enter an audio URL!");
                    return;
                }

                Media media;

                // Check internet URL or local file path
                if (url.startsWith("http://") || url.startsWith("https://")) {

                    media = new Media(url);

                } else {

                    File file = new File(url.replace("\"", ""));

                    if (!file.exists() || !file.isFile()) {
                        statusLabel.setText("Status: Audio file not found!");
                        return;
                    }

                    media = new Media(file.toURI().toString());
                }

                // Create MediaPlayer
                MediaPlayer newPlayer = new MediaPlayer(media);
                player = newPlayer;

                statusLabel.setText("Status: LOADING...");

                // When audio is ready
                newPlayer.setOnReady(() -> {

                    statusLabel.setText("Status: PLAYING");

                    newPlayer.play();

                    pauseButton.setDisable(false);
                    stopButton.setDisable(false);
                });

                // When audio finishes
                newPlayer.setOnEndOfMedia(() -> {

                    statusLabel.setText("Status: FINISHED");

                    pauseButton.setDisable(true);
                    stopButton.setDisable(true);
                });

                // Error handling
                newPlayer.setOnError(() -> {

                    statusLabel.setText("Status: ERROR");

                    System.out.println(newPlayer.getError());
                });

            } catch (Exception ex) {

                statusLabel.setText("Status: INVALID URL OR FILE");
                ex.printStackTrace();
            }
        });

        // Pause button action
        pauseButton.setOnAction(e -> {

            if (player != null) {

                player.pause();

                statusLabel.setText("Status: PAUSED");
            }
        });

        // Stop button action
        stopButton.setOnAction(e -> {

            if (player != null) {

                player.stop();

                statusLabel.setText("Status: STOPPED");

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
                statusLabel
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
