
package mediaplayer;

import java.io.File;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;

public class Main extends Application {

    private MediaPlayer player;
    private String currentSource;

    private Label statusLabel;
    private Label timeLabel;
    private Slider progressSlider;

    private Button playButton;
    private Button pauseButton;
    private Button stopButton;

    private boolean isSeeking = false;

    @Override
    public void start(Stage stage) {

        // Heading
        Label heading = new Label("JavaFX Media Player");

        // URL or file path input
        Label inputLabel = new Label("Enter Audio URL or File Path:");

        TextField urlField = new TextField();
        urlField.setPromptText("Enter audio URL or file path");
        urlField.setPrefWidth(350);

        // Buttons
        playButton = new Button("Play");
        pauseButton = new Button("Pause");
        stopButton = new Button("Stop");

        pauseButton.setDisable(true);
        stopButton.setDisable(true);

        // Status label
        statusLabel = new Label("Status: STOPPED");

        // Progress slider
        progressSlider = new Slider(0, 100, 0);
        progressSlider.setPrefWidth(350);
        progressSlider.setDisable(true);

        // Time label
        timeLabel = new Label("00:00 / 00:00");

        // Play button
        playButton.setOnAction(e -> {

            try {

                String source = urlField.getText().trim();

                if (source.isEmpty()) {
                    statusLabel.setText("Status: Enter an audio file!");
                    return;
                }

                // Load a new file if the source has changed
                if (player == null || !source.equals(currentSource)) {

                    loadMedia(source);
                    return;
                }

                // Resume or replay existing media
                if (player.getStatus() == MediaPlayer.Status.PAUSED
                        || player.getStatus() == MediaPlayer.Status.READY
                        || player.getStatus() == MediaPlayer.Status.STOPPED) {

                    player.play();
                }

                // Replay after finishing
                else if (player.getStatus() == MediaPlayer.Status.DISPOSED) {

                    statusLabel.setText("Status: STOPPED");
                }

            } catch (Exception ex) {

                statusLabel.setText("Status: ERROR");
                ex.printStackTrace();
            }
        });

        // Pause button
        pauseButton.setOnAction(e -> {

            if (player != null &&
                    player.getStatus() == MediaPlayer.Status.PLAYING) {

                player.pause();
            }
        });

        // Stop button
        stopButton.setOnAction(e -> {

            if (player != null) {

                player.stop();
                player.seek(Duration.ZERO);

                statusLabel.setText("Status: STOPPED");

                progressSlider.setValue(0);
                timeLabel.setText(
                        "00:00 / " + formatTime(player.getTotalDuration())
                );

                pauseButton.setDisable(true);
                stopButton.setDisable(true);
            }
        });

        // Seek slider when the mouse is released
        progressSlider.setOnMousePressed(e -> {
            isSeeking = true;
        });

        progressSlider.setOnMouseReleased(e -> {

            if (player != null) {

                double seconds = progressSlider.getValue();

                player.seek(Duration.seconds(seconds));
            }

            isSeeking = false;
        });

        // Button layout
        HBox buttonBox = new HBox(15,
                playButton,
                pauseButton,
                stopButton
        );

        buttonBox.setAlignment(Pos.CENTER);

        // Main layout
        VBox root = new VBox(15,
                heading,
                inputLabel,
                urlField,
                buttonBox,
                statusLabel,
                progressSlider,
                timeLabel
        );

        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-padding: 25;");

        // Scene
        Scene scene = new Scene(root, 500, 400);

        stage.setTitle("JavaFX Media Player");
        stage.setScene(scene);
        stage.show();
    }

    // Method to load media
    private void loadMedia(String source) {

        try {

            // Dispose previous player
            if (player != null) {
                player.stop();
                player.dispose();
                player = null;
            }

            Media media;

            // Check URL or local file
            if (source.startsWith("http://")
                    || source.startsWith("https://")) {

                media = new Media(source);

            } else {

                File file = new File(source.replace("\"", ""));

                if (!file.exists() || !file.isFile()) {

                    statusLabel.setText(
                            "Status: ERROR - Unable to load media file."
                    );

                    return;
                }

                media = new Media(file.toURI().toString());
            }

            // Create MediaPlayer
            MediaPlayer newPlayer = new MediaPlayer(media);

            player = newPlayer;
            currentSource = source;

            statusLabel.setText("Status: LOADING...");

            progressSlider.setDisable(true);
            progressSlider.setValue(0);

            pauseButton.setDisable(true);
            stopButton.setDisable(true);

            // When media is ready
            newPlayer.setOnReady(() -> {

                statusLabel.setText("Status: READY");

                Duration total = newPlayer.getTotalDuration();

                progressSlider.setMax(total.toSeconds());
                progressSlider.setValue(0);
                progressSlider.setDisable(false);

                timeLabel.setText(
                        "00:00 / " + formatTime(total)
                );

                // Start playback
                newPlayer.play();

            });

            // When audio starts playing
            newPlayer.setOnPlaying(() -> {

                statusLabel.setText("Status: PLAYING");

                pauseButton.setDisable(false);
                stopButton.setDisable(false);
            });

            // When audio is paused
            newPlayer.setOnPaused(() -> {

                statusLabel.setText("Status: PAUSED");
            });

            // When audio is stopped
            newPlayer.setOnStopped(() -> {

                statusLabel.setText("Status: STOPPED");
            });

            // When audio finishes
            newPlayer.setOnEndOfMedia(() -> {

                statusLabel.setText("Status: FINISHED");

                progressSlider.setValue(
                        progressSlider.getMax()
                );

                pauseButton.setDisable(true);
                stopButton.setDisable(true);
            });

            // Update progress slider and time
            newPlayer.currentTimeProperty().addListener(
                    (observable, oldTime, newTime) -> {

                if (!isSeeking) {

                    progressSlider.setValue(
                            newTime.toSeconds()
                    );
                }

                timeLabel.setText(
                        formatTime(newTime) + " / "
                        + formatTime(newPlayer.getTotalDuration())
                );
            });

            // Error handling
            newPlayer.setOnError(() -> {

                statusLabel.setText(
                        "Status: ERROR - Unable to load media file."
                );

                pauseButton.setDisable(true);
                stopButton.setDisable(true);

                System.out.println(newPlayer.getError());
            });

        } catch (Exception ex) {

            statusLabel.setText(
                    "Status: ERROR - Unable to load media file."
            );

            ex.printStackTrace();
        }
    }

    // Convert seconds into MM:SS format
    private String formatTime(Duration duration) {

        if (duration == null || duration.isUnknown()
                || duration.isIndefinite()) {

            return "00:00";
        }

        int totalSeconds = (int) duration.toSeconds();

        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;

        return String.format("%02d:%02d", minutes, seconds);
    }

    // Close player when application exits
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
