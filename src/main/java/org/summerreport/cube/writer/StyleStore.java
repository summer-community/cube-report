package org.summerreport.cube.writer;

import org.apache.poi.ss.usermodel.BuiltinFormats;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFDataFormat;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.util.HashMap;

public class StyleStore {
    private final XSSFWorkbook wb;
    private final XSSFDataFormat xssfDataFormat;
    private final HashMap<StyleKey, XSSFCellStyle> store = new HashMap<>();

    public StyleStore(XSSFWorkbook wb, XSSFDataFormat xssfDataFormat) {
        this.wb = wb;
        this.xssfDataFormat = xssfDataFormat;
    }

    private XSSFCellStyle createStyle(StyleKey styleKey) {
        XSSFCellStyle cellStyle = wb.createCellStyle();

        styleKey.getDataFormat().forEach(fmt -> {
            // use built in format whenever possible
            int builtInFormat = BuiltinFormats.getBuiltinFormat(fmt);

            if (builtInFormat >= 0) {
                cellStyle.setDataFormat(builtInFormat);
            } else {
                cellStyle.setDataFormat(xssfDataFormat.getFormat(fmt));
            }
        });

        XSSFFont font = wb.createFont();
        font.setFontHeightInPoints((short)styleKey.getFontSize());
        font.setBold(styleKey.isBold());
        cellStyle.setFont(font);
        cellStyle.setWrapText(styleKey.isWrapText());
        cellStyle.setBorderTop(styleKey.getBorderStyle());
        cellStyle.setBorderRight(styleKey.getBorderStyle());
        cellStyle.setBorderBottom(styleKey.getBorderStyle());
        cellStyle.setBorderLeft(styleKey.getBorderStyle());

        return cellStyle;
    }

    public XSSFCellStyle getOrCreate(StyleKey styleKey) {
        if (store.containsKey(styleKey)) {
            return store.get(styleKey);
        } else {
            XSSFCellStyle style = createStyle(styleKey);
            store.put(styleKey, style);
            return style;
        }
    }
}
