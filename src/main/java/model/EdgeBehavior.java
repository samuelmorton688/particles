package model;

@FunctionalInterface
public interface EdgeBehavior {

    void apply(Particle particle, double width, double height);

    static EdgeBehavior bounce() {
        return (p, width, height) -> {
            double r = p.getRadius();
            double x = p.getPosition().x();
            double y = p.getPosition().y();
            double vx = p.getVelocity().x();
            double vy = p.getVelocity().y();

            if (x - r < 0) {
                x = r;
                vx = Math.abs(vx);
            } else if (x + r > width) {
                x = width - r;
                vx = -Math.abs(vx);
            }
            if (y - r < 0) {
                y = r;
                vy = Math.abs(vy);
            } else if (y + r > height) {
                y = height - r;
                vy = -Math.abs(vy);
            }
            p.setPosition(new Vector(x, y));
            p.setVelocity(new Vector(vx, vy));
        };
    }

    static EdgeBehavior wrapAround() {
        return (p, width, height) -> {
            double x = p.getPosition().x();
            double y = p.getPosition().y();
            // modulo that also works with negative x
            x = ((x % width) + width) % width;
            y = ((y % height) + height) % height;
            p.setPosition(new Vector(x, y));
        };
    }
}
