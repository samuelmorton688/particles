package model;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class WorldTest {

    private static final double DT = 1.0 / 60; // one frame at 60 fps

    @Test
    void particlesStayInsideAfter1000Steps() {
        World world = new WorldFactory(new Random(42)).create(1280, 720);

        for (int i = 0; i < 1000; i++) {
            world.step(DT);
        }

        assertEquals(WorldFactory.PARTICLE_COUNT, world.getParticles().size());
        for (Particle p : world.getParticles()) {
            assertTrue(world.contains(p), "particle out of the screen: " + p.getPosition());
        }
    }

    @Test
    void headOnCollisionSwapsVelocities() {
        World world = new World(1000, 1000, EdgeBehavior.bounce());
        Particle a = new Particle(new Vector(400, 500), new Vector(100, 0), 8, new Rgb(255, 0, 0));
        Particle b = new Particle(new Vector(430, 500), new Vector(-40, 0), 8, new Rgb(0, 0, 255));
        world.add(a);
        world.add(b);

        // gap of 14px at 140px/s -> they hit after 0.1s
        for (int i = 0; i < 150; i++) {
            world.step(0.001);
        }

        assertEquals(-40, a.getVelocity().x(), 1e-9);
        assertEquals(0, a.getVelocity().y(), 1e-9);
        assertEquals(100, b.getVelocity().x(), 1e-9);
        assertEquals(0, b.getVelocity().y(), 1e-9);
    }

    @Test
    void sumOfSquaredSpeedsDoesNotChange() {
        World world = new WorldFactory(new Random(7)).create(1280, 720);
        double before = world.totalSquaredSpeed();

        for (int i = 0; i < 1000; i++) {
            world.step(DT);
            assertEquals(before, world.totalSquaredSpeed(), before * 1e-9);
        }
    }

    @Test
    void particlesStartOnFreeSpots() {
        World world = new WorldFactory(new Random(1)).create(1280, 720);
        var particles = world.getParticles();
        for (int i = 0; i < particles.size(); i++) {
            for (int j = i + 1; j < particles.size(); j++) {
                assertFalse(particles.get(i).touches(particles.get(j)));
            }
        }
    }

    @Test
    void particlesHaveTheRightSpeedAndRadius() {
        World world = new WorldFactory(new Random(3)).create(1280, 720);
        for (Particle p : world.getParticles()) {
            assertEquals(150, p.getVelocity().length(), 1e-9);
            assertEquals(8, p.getRadius());
        }
    }

    @Test
    void nothingMovesWhenPaused() {
        World world = new World(500, 500, EdgeBehavior.bounce());
        Particle p = new Particle(new Vector(100, 100), new Vector(150, 0), 8, new Rgb(255, 255, 255));
        world.add(p);

        world.togglePause();
        world.step(1);
        assertEquals(new Vector(100, 100), p.getPosition());

        world.togglePause();
        world.step(1);
        assertEquals(new Vector(250, 100), p.getPosition());
    }

    @Test
    void bounceOnRightSide() {
        World world = new World(200, 200, EdgeBehavior.bounce());
        Particle p = new Particle(new Vector(190, 100), new Vector(100, 0), 8, new Rgb(255, 255, 255));
        world.add(p);

        world.step(0.1);

        assertEquals(-100, p.getVelocity().x(), 1e-9);
        assertTrue(world.contains(p));
    }

    @Test
    void wrapAroundComesBackOnTheOtherSide() {
        World world = new World(200, 200, EdgeBehavior.wrapAround());
        Particle p = new Particle(new Vector(195, 100), new Vector(100, 0), 8, new Rgb(255, 255, 255));
        world.add(p);

        world.step(0.1); // x = 205 -> 5

        assertEquals(5, p.getPosition().x(), 1e-9);
        assertEquals(100, p.getVelocity().x(), 1e-9);
    }
}
