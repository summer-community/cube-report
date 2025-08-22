package org.summerreport.cube.writer;

import org.apache.poi.xssf.usermodel.XSSFDataFormat;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WorkbookContext {
    private final XSSFWorkbook wb;
    private final XSSFDataFormat xssfDataFormat;
    private final StyleStore styleStore;

    public WorkbookContext(XSSFWorkbook wb, XSSFDataFormat xssfDataFormat, StyleStore styleStore) {
        this.wb = wb;
        this.xssfDataFormat = xssfDataFormat;
        this.styleStore = styleStore;
    }

    public XSSFWorkbook getWb() {
        return wb;
    }

    public XSSFDataFormat getXssfDataFormat() {
        return xssfDataFormat;
    }

    public StyleStore getStyleStore() {
        return styleStore;
    }
}
