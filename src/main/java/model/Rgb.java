package model;

import java.util.Random;

public record Rgb(int red, int green, int blue) {

    public Rgb {
        if (red < 0 || red > 255 || green < 0 || green > 255 || blue < 0 || blue > 255) {
            throw new IllegalArgumentException("color components must be between 0 and 255");
        }
    }

    public static Rgb random(Random random) {
        return new Rgb(80 + random.nextInt(176), 80 + random.nextInt(176), 80 + random.nextInt(176));
    }
}
