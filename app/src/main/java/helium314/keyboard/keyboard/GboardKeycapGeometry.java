/*
 * SPDX-License-Identifier: GPL-3.0-only
 */

package helium314.keyboard.keyboard;

/** Drawn keycap proportions only. Never used for key placement or touch detection. */
final class GboardKeycapGeometry {
    private GboardKeycapGeometry() {}

    // Ratios taken from the reference portrait letter row (93 of 107 px; 118 of 141 px).
    static int width(int cellWidth) {
        return width(cellWidth, false);
    }

    static int width(int cellWidth, boolean spacebar) {
        // The reference spacebar fills more of its cell without moving its touch boundaries.
        return Math.max(1, Math.round(cellWidth * (spacebar ? 320f / 335f : 93f / 107f)));
    }

    static int height(int cellHeight, boolean spacebar) {
        return Math.max(1, Math.round(cellHeight * (spacebar ? 0.85f : 118f / 141f)));
    }

    // Portrait reference: 198 px caps on 208 px columns; target 109 px caps
    // on the 137 px rows in the test build. Keep the existing layout and touch geometry.
    static int numericWidth(int cellWidth) {
        return Math.max(1, Math.round(cellWidth * (198f / 208f)));
    }

    static int numericHeight(int cellHeight) {
        return Math.max(1, Math.round(cellHeight * (109f / 137f)));
    }

    static int top(int originalHeight, int keycapHeight) {
        // The layout's vertical gap is below the key drawing origin. Stay inside its row.
        return Math.max(0, (originalHeight - keycapHeight) / 2);
    }

    static float pillRadius(int width, int height) {
        return Math.min(width, height) / 2f;
    }

    static float radius(int letterPitch, int width, int height, boolean modifier) {
        final float target = letterPitch * (modifier ? 12f : 19f) / 107f;
        return Math.min(target, pillRadius(width, height));
    }
}
