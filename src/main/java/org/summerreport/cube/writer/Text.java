package org.summerreport.cube.writer;

import io.vavr.control.Option;
import org.apache.poi.ss.usermodel.BorderStyle;

public class Text implements SheetContent {
    private final CellValue value;
    private final int fontSize;
    private final boolean bold;
    private final boolean wrapText;
    private final int rowSpan;
    private final int colSpan;
    private final BorderStyle borderStyle;
    private final Option<String> dataFormat;

    @Override
    public Rect render(SheetBuilder sheetBuilder) {
        sheetBuilder.writeValue(0, 0, rowSpan, colSpan, value, fontSize, bold, wrapText, dataFormat, borderStyle);
        return new Rect(colSpan, rowSpan);
    }

    public Text(CellValue value, int fontSize) {
        this.value = value;
        this.fontSize = fontSize;
        this.bold = false;
        this.wrapText = false;
        this.rowSpan = 1;
        this.colSpan = 1;
        this.borderStyle = BorderStyle.NONE;
        this.dataFormat = Option.none();
    }

    public Text(CellValue value, int fontSize, boolean bold, boolean wrapText, int rowSpan, int colSpan, BorderStyle borderStyle, Option<String> dataFormat) {
        this.value = value;
        this.fontSize = fontSize;
        this.bold = bold;
        this.wrapText = wrapText;
        this.rowSpan = rowSpan;
        this.colSpan = colSpan;
        this.borderStyle = borderStyle;
        this.dataFormat = dataFormat;
    }

    public CellValue getValue() {
        return value;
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

    public int getRowSpan() {
        return rowSpan;
    }

    public int getColSpan() {
        return colSpan;
    }

    public BorderStyle getBorderStyle() {
        return borderStyle;
    }

    public Option<String> getDataFormat() {
        return dataFormat;
    }

    public Text withBold(boolean bold) {
        return new Text(value, fontSize, bold, wrapText, rowSpan, colSpan, borderStyle, dataFormat);
    }

    public Text withWrapText(boolean wrapText) {
        return new Text(value, fontSize, bold, wrapText, rowSpan, colSpan, borderStyle, dataFormat);
    }

    public Text withRowSpan(int rowSpan) {
        return new Text(value, fontSize, bold, wrapText, rowSpan, colSpan, borderStyle, dataFormat);
    }

    public Text withColSpan(int colSpan) {
        return new Text(value, fontSize, bold, wrapText, rowSpan, colSpan, borderStyle, dataFormat);
    }

    public Text withBorderStyle(BorderStyle borderStyle) {
        return new Text(value, fontSize, bold, wrapText, rowSpan, colSpan, borderStyle, dataFormat);
    }

    public Text withDataFormat(Option<String> dataFormat) {
        return new Text(value, fontSize, bold, wrapText, rowSpan, colSpan, borderStyle, dataFormat);
    }
}
