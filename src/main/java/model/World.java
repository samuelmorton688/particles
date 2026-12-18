package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class World {

    private final double width;
    private final double height;
    private final List<Particle> particles = new ArrayList<>();
    private final EdgeBehavior edgeBehavior;
    private boolean paused = false;

    public World(double width, double height, EdgeBehavior edgeBehavior) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("the world must have a positive size");
        }
        this.width = width;
        this.height = height;
        this.edgeBehavior = edgeBehavior;
    }

    public void add(Particle particle) {
        particles.add(particle);
    }

    public boolean isFree(Particle candidate) {
        return particles.stream().noneMatch(p -> p.touches(candidate));
    }

    public void step(double dt) {
        if (paused) {
            return;
        }
        particles.forEach(p -> p.move(dt));
        handleCollisions();
        // edges last because a collision can push a particle outside
        particles.forEach(p -> edgeBehavior.apply(p, width, height));
    }

    // O(n^2) but ok for 150 particles
    private void handleCollisions() {
        for (int i = 0; i < particles.size(); i++) {
            for (int j = i + 1; j < particles.size(); j++) {
                Particle a = particles.get(i);
                Particle b = particles.get(j);
                if (a.touches(b)) {
                    a.collideWith(b);
                }
            }
        }
    }

    public void togglePause() {
        paused = !paused;
    }

    public boolean isPaused() {
        return paused;
    }

    public double totalSquaredSpeed() {
        return particles.stream()
                .mapToDouble(p -> p.getVelocity().squaredLength())
                .sum();
    }

    public boolean contains(Particle p) {
        Vector pos = p.getPosition();
        double r = p.getRadius();
        return pos.x() - r >= 0 && pos.x() + r <= width
                && pos.y() - r >= 0 && pos.y() + r <= height;
    }

    public List<Particle> getParticles() {
        return Collections.unmodifiableList(particles);
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }
}
