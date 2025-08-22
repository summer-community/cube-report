package org.summerreport.cube.writer;

public class HorizontalSeparator implements SheetContent {
    private final double height;

    @Override
    public Rect render(SheetBuilder sheetBuilder) {
        sheetBuilder.setRowHeight(height);
        return new Rect(255, 1);
    }

    public HorizontalSeparator(double height) {
        this.height = height;
    }

    public double getHeight() {
        return height;
    }
}
