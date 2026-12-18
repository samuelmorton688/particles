package view;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.Pane;
import javafx.stage.Screen;
import javafx.stage.Stage;
import model.World;
import model.WorldFactory;

import java.util.Random;

public class ParticlesApp extends Application {

    // max time between 2 frames (if it lags)
    private static final double MAX_DT = 0.05;

    @Override
    public void start(Stage stage) {
        Rectangle2D screen = Screen.getPrimary().getBounds();
        World world = new WorldFactory(new Random()).create(screen.getWidth(), screen.getHeight());
        WorldView view = new WorldView(world);

        Scene scene = new Scene(new Pane(view));
        scene.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.SPACE) {
                world.togglePause();
            } else if (e.getCode() == KeyCode.ESCAPE) {
                Platform.exit();
            }
        });

        new AnimationTimer() {
            private long last = -1;

            @Override
            public void handle(long now) {
                if (last > 0) {
                    double dt = Math.min((now - last) / 1e9, MAX_DT);
                    world.step(dt);
                }
                last = now;
                view.draw();
            }
        }.start();

        stage.setScene(scene);
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        // otherwise escape only exits full screen
        stage.setFullScreenExitKeyCombination(KeyCombination.NO_MATCH);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
