package net.killermapper.roadstuff.sign;

/** Shapes: 0 square, 1 circle, 2 triangle, 3 diamond, 4 rectangle, 5 misc. */
public final class SignTypes {
    public static final String[] SHAPES = {"square", "circle", "triangle", "diamond", "rectangle", "misc"};
    private static final int[] COUNTS = {104, 113, 96, 116, 85, 76};

    private SignTypes() {
    }

    public static int count(int shape) {
        return COUNTS[shape];
    }

    public static boolean valid(int shape, int type) {
        return shape >= 0 && shape < COUNTS.length && type >= 0 && type < COUNTS[shape];
    }

    /** Low (half height) misc signs. */
    public static boolean isLow(int shape, int type) {
        return shape == 5 && type > 32 && type < 41;
    }
}
