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
    public void spacebarFillsMoreOfItsCell() {
        assertEquals(320, GboardKeycapGeometry.width(335, true));
        assertEquals(96, GboardKeycapGeometry.height(113, true));
    }

    @Test
    public void pillRadiusUsesTheSmallerDimension() {
        assertEquals(48f, GboardKeycapGeometry.pillRadius(112, 96), 0.001f);
        assertEquals(20f, GboardKeycapGeometry.pillRadius(40, 96), 0.001f);
    }

    @Test
    public void staysInsideCellAcrossGapAndHeightSettings() {
        for (int cell = 1; cell <= 200; cell++) {
            final int width = GboardKeycapGeometry.width(cell);
            assertTrue(width >= 1 && width <= cell);
            final int spaceWidth = GboardKeycapGeometry.width(cell, true);
            assertTrue(spaceWidth >= width && spaceWidth <= cell);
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

    @Test
    public void numericCapsMatchPortraitReference() {
        assertEquals(198, GboardKeycapGeometry.numericWidth(208));
        assertEquals(109, GboardKeycapGeometry.numericHeight(137));
        assertEquals(54.5f, GboardKeycapGeometry.pillRadius(198, 109), 0.0f);
        assertEquals(1, GboardKeycapGeometry.numericWidth(0));
        assertEquals(1, GboardKeycapGeometry.numericHeight(0));
    }
}
