package org.summerreport.cube.writer;

import org.summerreport.cube.helper.DevUtils;
import io.vavr.control.Option;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class XSSFSheetBuilder implements SheetBuilder {
    private final XSSFSheet xssfSheet;
    private final int tx;
    private final int ty;
    private final WorkbookContext context;

    public XSSFSheetBuilder(XSSFSheet xssfSheet, int tx, int ty, WorkbookContext context) {
        this.xssfSheet = xssfSheet;
        this.tx = tx;
        this.ty = ty;
        this.context = context;
    }

    private XSSFRow getRow(int ri) {
        int physicalRowIndex = ty + ri;
        XSSFRow row = xssfSheet.getRow(physicalRowIndex);
        if (row == null) row = xssfSheet.createRow(physicalRowIndex);
        return row;
    }

    private XSSFCell getCell(XSSFRow row, int ci) {
        int physicalColumnIndex = tx + ci;
        XSSFCell cell = row.getCell(physicalColumnIndex);
        if (cell == null) cell = row.createCell(physicalColumnIndex);
        return cell;
    }

    @Override
    public void writeValue(int rowIndex, int colIndex, int rowSpan, int colSpan,
        CellValue value,
        int fontSize, boolean bold, boolean wrapText, Option<String> dataFormat, BorderStyle borderStyle) {
        XSSFRow row = getRow(rowIndex);
        XSSFCell cell = getCell(row, colIndex);

        if (value instanceof CellValue.Text) {
            String s = ((CellValue.Text) value).getValue();
            cell.setCellValue(s);
        } else if (value instanceof CellValue.Numeric) {
            double v = ((CellValue.Numeric) value).getValue();
            cell.setCellValue(v);
        } else if (value instanceof CellValue.Date) {
            LocalDate d = ((CellValue.Date) value).getValue();
            cell.setCellValue(d);
        } else if (value instanceof CellValue.DateTime) {
            LocalDateTime d = ((CellValue.DateTime) value).getValue();
            cell.setCellValue(d);
        } else if (value instanceof CellValue.Formula) {
            String formula = ((CellValue.Formula) value).getFormula();
            cell.setCellFormula(formula);
        } else if (value instanceof CellValue.Blank) {
            // do nothing
        } else {
            DevUtils.matchError(value);
        }

        StyleKey styleKey = new StyleKey(fontSize, bold, wrapText, dataFormat, borderStyle);
        for (int ri = rowIndex; ri < rowIndex + rowSpan; ri ++) {
            for (int ci = colIndex; ci < colIndex + colSpan; ci ++) {
                getCell(getRow(ri), ci).setCellStyle(context.getStyleStore().getOrCreate(styleKey));
            }
        }

        if (rowSpan > 1 || colSpan > 1) {
            xssfSheet.addMergedRegion(new CellRangeAddress(
                ty + rowIndex, ty + rowIndex + rowSpan - 1,
                tx + colIndex, tx + colIndex + colSpan - 1));
        }
    }

    @Override
    public void setRowHeight(double value) {
        getRow(0).setHeightInPoints((float)value);
    }

    @Override
    public void setColumnWidth(int colIndex, double value) {
        xssfSheet.setColumnWidth(tx + colIndex, (int)(value * 32));
    }

    @Override
    public SheetBuilder shiftRows(int y) {
        return new XSSFSheetBuilder(xssfSheet, tx, ty + y, context);
    }

    @Override
    public SheetBuilder shiftColumns(int x) {
        return new XSSFSheetBuilder(xssfSheet, tx + x, ty, context);
    }
}
