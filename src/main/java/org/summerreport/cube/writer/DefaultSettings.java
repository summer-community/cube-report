package org.summerreport.cube.writer;

import io.vavr.collection.List;
import org.apache.poi.ss.usermodel.BorderStyle;

import java.util.function.Supplier;

public class DefaultSettings {
    private final int fontSize;
    private final boolean bold;
    private final boolean wrapText;
    private final BorderStyle borderStyle;

    public DefaultSettings(int fontSize) {
        this.fontSize = fontSize;
        this.bold = false;
        this.wrapText = false;
        this.borderStyle = BorderStyle.NONE;
    }

    public DefaultSettings(int fontSize, boolean bold, boolean wrapText, BorderStyle borderStyle) {
        this.fontSize = fontSize;
        this.bold = bold;
        this.wrapText = wrapText;
        this.borderStyle = borderStyle;
    }

    public int getFontSize() {
        return fontSize;
    }

    public boolean isBold() {
        return bold;
    }

    public boolean isWrapText() {
        return wrapText;
    }

    public BorderStyle getBorderStyle() {
        return borderStyle;
    }

    public DefaultSettings withBold(boolean bold) {
        return new DefaultSettings(fontSize, bold, wrapText, borderStyle);
    }

    public DefaultSettings withWrapText(boolean wrapText) {
        return new DefaultSettings(fontSize, bold, wrapText, borderStyle);
    }

    public DefaultSettings withBorderStyle(BorderStyle borderStyle) {
        return new DefaultSettings(fontSize, bold, wrapText, borderStyle);
    }

    public Text text(CellValue value) {
        return new Text(value, fontSize).withBold(bold).withWrapText(wrapText).withBorderStyle(borderStyle);
    }

    public <A> DataTable<A> dataTable(List<DataTable.Column<A>> columns, Supplier<List<A>> valueGenerator) {
        return new DataTable<>(columns, valueGenerator, fontSize).withBorderStyle(borderStyle);
    }
}
