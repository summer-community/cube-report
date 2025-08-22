package org.summerreport.cube.writer;

import io.vavr.collection.List;

public class HorizontalStack implements SheetContent {
    private final List<SheetContent> content;

    @Override
    public Rect render(SheetBuilder sheetBuilder) {
        Rect occupied = new Rect(0, 0);
        SheetBuilder currSheetBuilder = sheetBuilder;

        for (SheetContent c: content) {
            Rect childOccupied = c.render(currSheetBuilder);

            currSheetBuilder = currSheetBuilder.shiftColumns(childOccupied.getWidth());
            occupied = new Rect(occupied.getWidth() + childOccupied.getWidth(), Math.max(occupied.getHeight(), childOccupied.getHeight()));
        }

        return occupied;
    }

    public HorizontalStack(List<SheetContent> content) {
        this.content = content;
    }

    public List<SheetContent> getContent() {
        return content;
    }
}
