package org.summerreport.cube.writer;

import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFDataFormat;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class Writer {
    static byte[] writeReport(Report report) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        writeReport(report, baos);
        return baos.toByteArray();
    }

    public static void writeReport(Report report, OutputStream baos) throws IOException {
        XSSFWorkbook wb = new XSSFWorkbook();
        XSSFDataFormat dataFormat = wb.createDataFormat();

        WorkbookContext context = new WorkbookContext(wb, dataFormat, new StyleStore(wb, dataFormat));

        for (Sheet s : report.getSheets()) {
            XSSFSheet sheet = wb.createSheet(s.getName());
            XSSFSheetBuilder sheetBuilder = new XSSFSheetBuilder(sheet, 0, 0, context);

            s.getContent().render(sheetBuilder);

            s.getPrintSetting().forEach(printSetting -> {
                printSetting.getLeftHeader().forEach(leftHeader -> sheet.getHeader().setLeft(leftHeader));
                printSetting.getCenterHeader().forEach(centerHeader -> sheet.getHeader().setCenter(centerHeader));
                printSetting.getRightHeader().forEach(rightHeader -> sheet.getHeader().setRight(rightHeader));

                printSetting.getAutobreaks().forEach(sheet::setAutobreaks);
                printSetting.getFitToPage().forEach(sheet::setFitToPage);
                printSetting.getFitWidth().forEach(fitWidth -> sheet.getPrintSetup().setFitWidth(fitWidth));
                printSetting.getFitHeight().forEach(fitHeight -> sheet.getPrintSetup().setFitHeight(fitHeight));
                printSetting.getLandscape().forEach(landscape -> sheet.getPrintSetup().setLandscape(landscape));
                printSetting.getPaperSize().forEach(paperSize -> sheet.getPrintSetup().setPaperSize(paperSize));

                printSetting.getRepeatingRowSetting().forEach(repeatingRowSetting -> {
                    sheet.setRepeatingRows(CellRangeAddress.valueOf(String.format("%d:%d", repeatingRowSetting.getStartRowIndex(), repeatingRowSetting.getStartRowIndex() + repeatingRowSetting.getNoOfRows() - 1)));
                });
            });
        }

        FormulaEvaluator evaluator = wb.getCreationHelper().createFormulaEvaluator();
        evaluator.evaluateAll();

        wb.write(baos);
    }
}
