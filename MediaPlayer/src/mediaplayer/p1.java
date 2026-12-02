
package mediaplayer;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;

public class p1 extends Application {

    @Override
    public void start(Stage stage) {

        File file = new File(
            "C:/Users/yogad/OneDrive/Desktop/38-Michael-Riepen-Happy-Birthday(chosic.com).mp3"
        );

        Label label = new Label("Loading audio file...");

        if (file.exists()) {

            Media media = new Media(file.toURI().toString());

            MediaPlayer mediaPlayer = new MediaPlayer(media);

            mediaPlayer.setOnReady(() -> {
                label.setText("Audio file loaded successfully!");
            });

            mediaPlayer.setOnError(() -> {
                label.setText("Error loading audio file!");
                System.out.println(mediaPlayer.getError());
            });

        } else {
            label.setText("Audio file not found!");
        }

        VBox root = new VBox(20, label);
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 400, 200);

        stage.setTitle("Audio File Loading");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
