package helium314.keyboard.keyboard;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class GboardKeycapGeometryTest {
    @Test
    public void reproducesReferenceLetterKeycap() {
        assertEquals(93, GboardKeycapGeometry.width(107));
        assertEquals(118, GboardKeycapGeometry.height(141, false));
        assertEquals(19f, GboardKeycapGeometry.radius(107, 93, 118, false), 0.001f);
    }

    @Test
    public void spacebarFillsMoreOfItsRowAndModifiersHaveTighterCorners() {
        assertEquals(124, GboardKeycapGeometry.height(141, true));
        assertEquals(12f, GboardKeycapGeometry.radius(107, 120, 118, true), 0.001f);
    }

    @Test
    public void staysInsideCellAcrossGapAndHeightSettings() {
        for (int cell = 1; cell <= 200; cell++) {
            final int width = GboardKeycapGeometry.width(cell);
            assertTrue(width >= 1 && width <= cell);
            for (boolean spacebar : new boolean[] { false, true }) {
                final int height = GboardKeycapGeometry.height(cell, spacebar);
                for (int original = 1; original <= cell; original++) {
                    final int top = GboardKeycapGeometry.top(original, height);
                    assertTrue(top >= 0 && top + height <= cell);
                }
            }
        }
        assertEquals(4f, GboardKeycapGeometry.radius(107, 8, 100, false), 0.001f);
    }
}
