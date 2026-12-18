package model;

import java.util.Random;

public class WorldFactory {

    public static final int PARTICLE_COUNT = 150;
    public static final double RADIUS = 8;
    public static final double SPEED = 150;

    private static final int MAX_TRIES = 10_000;

    private final Random random;

    public WorldFactory(Random random) {
        this.random = random;
    }

    public World create(double width, double height) {
        World world = new World(width, height, EdgeBehavior.bounce());
        for (int i = 0; i < PARTICLE_COUNT; i++) {
            world.add(createFreeParticle(world));
        }
        return world;
    }

    private Particle createFreeParticle(World world) {
        for (int tries = 0; tries < MAX_TRIES; tries++) {
            Particle candidate = randomParticle(world.getWidth(), world.getHeight());
            if (world.isFree(candidate)) {
                return candidate;
            }
        }
        throw new IllegalStateException("not enough space to place all the particles");
    }

    private Particle randomParticle(double width, double height) {
        double x = RADIUS + random.nextDouble() * (width - 2 * RADIUS);
        double y = RADIUS + random.nextDouble() * (height - 2 * RADIUS);
        double angle = random.nextDouble() * 2 * Math.PI;
        return new Particle(new Vector(x, y), Vector.fromAngle(angle, SPEED), RADIUS, Rgb.random(random));
    }
}
