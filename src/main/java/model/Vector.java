package model;

public record Vector(double x, double y) {

    public static final Vector ZERO = new Vector(0, 0);

    public Vector plus(Vector other) {
        return new Vector(x + other.x, y + other.y);
    }

    public Vector minus(Vector other) {
        return new Vector(x - other.x, y - other.y);
    }

    public Vector times(double k) {
        return new Vector(x * k, y * k);
    }

    public double dot(Vector other) {
        return x * other.x + y * other.y;
    }

    public double length() {
        return Math.sqrt(x * x + y * y);
    }

    public double squaredLength() {
        return x * x + y * y;
    }

    public Vector normalized() {
        double l = length();
        if (l == 0) {
            return ZERO;
        }
        return new Vector(x / l, y / l);
    }

    public static Vector fromAngle(double angle, double length) {
        return new Vector(Math.cos(angle) * length, Math.sin(angle) * length);
    }
}
