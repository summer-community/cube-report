package org.summerreport.cube.writer;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.summerreport.cube.helper.DevUtils;

import io.vavr.control.Option;

public class ReportUtils {
    public static CellValue toCellValue(Object v) {
        if (v == null) {
            return CellValue.blank;
        } else if (v instanceof String) {
            return CellValue.text((String) v);
        } else if (v instanceof Long) {
            return CellValue.numeric(((Long) v).doubleValue());
        } else if (v instanceof Integer) {
            return CellValue.numeric(((Integer) v).doubleValue());
        } else if (v instanceof Double) {
            return CellValue.numeric((Double) v);
        } else if (v instanceof BigDecimal) {
            return CellValue.numeric(((BigDecimal) v).doubleValue());
        } else if (v instanceof LocalDate) {
            return CellValue.date((LocalDate) v);
        } else if (v instanceof LocalDateTime) {
            return CellValue.dateTime((LocalDateTime) v);
        } else if (v instanceof Instant) {
            return CellValue.dateTime((Instant) v);
        } else if (v instanceof Option) {
            return toCellValue(((Option<?>) v).getOrNull());
        } else {
            return DevUtils.matchError(v);
        }
    }

    public static void writeReport(Report report, OutputStream baos) throws IOException {
        Writer.writeReport(report, baos);
    }

}
