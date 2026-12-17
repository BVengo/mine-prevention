package dev.bvengo.mineprevention.client.ui;

/** Fixed-cell grid geometry, including partial rows and narrow viewports. */
public record GridMetrics(int width, int height, int cellSize) {
    public GridMetrics {
        if (width < 0 || height < 0 || cellSize <= 0) {
            throw new IllegalArgumentException("Grid dimensions must be non-negative and cell size positive");
        }
    }

    public int columns() {
        return Math.max(1, width / cellSize);
    }

    public int contentHeight(int itemCount) {
        return Math.ceilDiv(itemCount, columns()) * cellSize;
    }

    public int maxScroll(int itemCount) {
        return Math.max(0, contentHeight(itemCount) - height);
    }

    public int centringOffset() {
        return Math.max(0, (width - columns() * cellSize) / 2);
    }
}
