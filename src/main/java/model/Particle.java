package model;

public class Particle {

    private Vector position;
    private Vector velocity;
    private final double radius;
    private final Rgb color;

    public Particle(Vector position, Vector velocity, double radius, Rgb color) {
        if (radius <= 0) {
            throw new IllegalArgumentException("radius must be positive");
        }
        this.position = position;
        this.velocity = velocity;
        this.radius = radius;
        this.color = color;
    }

    public void move(double dt) {
        position = position.plus(velocity.times(dt));
    }

    public boolean touches(Particle other) {
        double distance = position.minus(other.position).length();
        return distance < radius + other.radius;
    }

    public void collideWith(Particle other) {
        Vector delta = other.position.minus(position);
        double distance = delta.length();
        if (distance == 0) {
            return;
        }
        Vector normal = delta.times(1 / distance);

        // separate them otherwise they stay stuck
        double overlap = radius + other.radius - distance;
        if (overlap > 0) {
            position = position.minus(normal.times(overlap / 2));
            other.position = other.position.plus(normal.times(overlap / 2));
        }

        // if they already move away, do nothing
        double approachSpeed = velocity.minus(other.velocity).dot(normal);
        if (approachSpeed <= 0) {
            return;
        }

        // same mass so they just exchange their speed along the normal
        velocity = velocity.minus(normal.times(approachSpeed));
        other.velocity = other.velocity.plus(normal.times(approachSpeed));
    }

    public Vector getPosition() {
        return position;
    }

    public void setPosition(Vector position) {
        this.position = position;
    }

    public Vector getVelocity() {
        return velocity;
    }

    public void setVelocity(Vector velocity) {
        this.velocity = velocity;
    }

    public double getRadius() {
        return radius;
    }

    public Rgb getColor() {
        return color;
    }
}
