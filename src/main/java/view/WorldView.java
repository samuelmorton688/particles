package view;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import model.Particle;
import model.Rgb;
import model.World;

public class WorldView extends Canvas {

    private static final Color BACKGROUND = Color.rgb(15, 15, 25);

    private final World world;

    public WorldView(World world) {
        super(world.getWidth(), world.getHeight());
        this.world = world;
    }

    public void draw() {
        GraphicsContext gc = getGraphicsContext2D();
        gc.setFill(BACKGROUND);
        gc.fillRect(0, 0, getWidth(), getHeight());

        for (Particle p : world.getParticles()) {
            gc.setFill(toColor(p.getColor()));
            double r = p.getRadius();
            gc.fillOval(p.getPosition().x() - r, p.getPosition().y() - r, 2 * r, 2 * r);
        }
    }

    private static Color toColor(Rgb rgb) {
        return Color.rgb(rgb.red(), rgb.green(), rgb.blue());
    }
}
