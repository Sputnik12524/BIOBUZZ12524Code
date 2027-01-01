package org.firstinspires.ftc.teamcode.util;

/**
 * BIOBUZZ field geometry in inches, in the Pedro Visualizer coordinate system.
 * Origin: bottom-left inside corner viewed from the audience. +X right, +Y toward scoring.
 * Heading: 0 degrees along +X, positive counterclockwise.
 * Field size: <a href="https://github.com/Pedro-Pathing/Visualizer/blob/main/src/config/defaults.ts">...</a>
 * Targets: FIRST BIOBUZZ Competition Manual, figures 9-8 to 9-10 and 9-17.
 */
public final class FieldConstants {
    public static final double FIELD_SIZE_INCHES = 141.5;
    public static final double TILE_SIZE_INCHES = 24.0;

    private static final double CENTER = FIELD_SIZE_INCHES / 2.0;
    private static final double HIVE_OFFSET_X = 25.5 / 2.0;

    // Project half the HIVE length to the opening's mid-height at the raised stop.
    private static final double TILT = Math.toRadians(30.0);
    private static final double RISE_ABOVE_PIVOT = (53.5 + 65.6) / 2.0 - 43.95;
    private static final double OPENING_OFFSET_Y =
            (42.91 / 2.0 - RISE_ABOVE_PIVOT * Math.sin(TILT)) / Math.cos(TILT);

    /** Aim points at the middle of each CELL opening when that CELL is raised. */
    public enum Cell {
        RED_AUDIENCE(-HIVE_OFFSET_X, -OPENING_OFFSET_Y),
        RED_SCORING(-HIVE_OFFSET_X, OPENING_OFFSET_Y),
        BLUE_AUDIENCE(HIVE_OFFSET_X, -OPENING_OFFSET_Y),
        BLUE_SCORING(HIVE_OFFSET_X, OPENING_OFFSET_Y);

        public final double x;
        public final double y;

        Cell(double dx, double dy) {
            x = CENTER + dx;
            y = CENTER + dy;
        }
    }

    private FieldConstants() {
    }
}
