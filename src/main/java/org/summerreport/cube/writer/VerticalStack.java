package org.summerreport.cube.writer;

import io.vavr.collection.List;

public class VerticalStack implements SheetContent {
    private final List<SheetContent> content;

    @Override
    public Rect render(SheetBuilder sheetBuilder) {
        Rect occupied = new Rect(0, 0);
        SheetBuilder currSheetBuilder = sheetBuilder;

        for (SheetContent c: content) {
            Rect childOccupied = c.render(currSheetBuilder);

            currSheetBuilder = currSheetBuilder.shiftRows(childOccupied.getHeight());
            occupied = new Rect(Math.max(occupied.getWidth(), childOccupied.getWidth()), occupied.getHeight() + childOccupied.getHeight());
        }

        return occupied;
    }

    public VerticalStack(List<SheetContent> content) {
        this.content = content;
    }

    public List<SheetContent> getContent() {
        return content;
    }
}
