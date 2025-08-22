package org.summerreport.cube.writer;

import io.vavr.control.Option;
import org.apache.poi.ss.usermodel.BorderStyle;

public interface SheetBuilder {
    void writeValue(int rowIndex, int colIndex, int rowSpan, int colSpan,
        CellValue value,
        int fontSize, boolean bold, boolean wrapText, Option<String> dataFormat, BorderStyle borderStyle);
    void setRowHeight(double value);
    void setColumnWidth(int colIndex, double value);

    SheetBuilder shiftRows(int y);
    SheetBuilder shiftColumns(int x);
}
