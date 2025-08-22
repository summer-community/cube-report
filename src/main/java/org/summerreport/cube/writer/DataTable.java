package org.summerreport.cube.writer;

import io.vavr.collection.List;
import io.vavr.control.Option;
import org.apache.poi.ss.usermodel.BorderStyle;

import java.util.function.Function;
import java.util.function.Supplier;

public class DataTable<A> implements SheetContent {
    private final List<Column<A>> columns;
    private final Supplier<List<A>> valueGenerator;
    private final int fontSize;
    private final BorderStyle borderStyle;

    @Override
    public Rect render(SheetBuilder sheetBuilder) {
        int i = 0;
        for (Column<A> column : columns) {
            if (column.getColumnWidth().isDefined()) {
                Integer w = column.getColumnWidth().get();
                sheetBuilder.setColumnWidth(i, w);
            }
            i++;
        }

        List<A> data = valueGenerator.get();
        int ri = 0;
        for (A rowData : data) {
            int ci = 0;

            for (Column<A> column : columns) {
                CellValue cellValue = column.getValueSelector().apply(rowData);

                sheetBuilder.writeValue(ri, ci, 1, 1, cellValue, fontSize, false, false, column.dataFormat, borderStyle);

                ci++;
            }

            ri++;
        }

        return new Rect(columns.size(), data.size());
    }

    public DataTable(List<Column<A>> columns, Supplier<List<A>> valueGenerator, int fontSize) {
        this.columns = columns;
        this.valueGenerator = valueGenerator;
        this.fontSize = fontSize;
        this.borderStyle = BorderStyle.NONE;
    }

    public DataTable(List<Column<A>> columns, Supplier<List<A>> valueGenerator, int fontSize, BorderStyle borderStyle) {
        this.columns = columns;
        this.valueGenerator = valueGenerator;
        this.fontSize = fontSize;
        this.borderStyle = borderStyle;
    }

    public List<Column<A>> getColumns() {
        return columns;
    }

    public Supplier<List<A>> getValueGenerator() {
        return valueGenerator;
    }

    public int getFontSize() {
        return fontSize;
    }

    public BorderStyle getBorderStyle() {
        return borderStyle;
    }

    public DataTable<A> withBorderStyle(BorderStyle borderStyle) {
        return new DataTable<A>(columns, valueGenerator, fontSize, borderStyle);
    }

    public static class Column<A> {
        private final Function<A, CellValue> valueSelector;
        private final Option<String> dataFormat;
        private final Option<Integer> columnWidth;

        public Column(Function<A, CellValue> valueSelector) {
            this.valueSelector = valueSelector;
            this.dataFormat = Option.none();
            this.columnWidth = Option.none();
        }

        public Column(Function<A, CellValue> valueSelector, Option<String> dataFormat, Option<Integer> columnWidth) {
            this.valueSelector = valueSelector;
            this.dataFormat = dataFormat;
            this.columnWidth = columnWidth;
        }

        public Function<A, CellValue> getValueSelector() {
            return valueSelector;
        }

        public Option<String> getDataFormat() {
            return dataFormat;
        }

        public Option<Integer> getColumnWidth() {
            return columnWidth;
        }

        public Column<A> withDataFormat(Option<String> dataFormat) {
            return new Column<>(valueSelector, dataFormat, columnWidth);
        }

        public Column<A> withColumnWidth(Option<Integer> columnWidth) {
            return new Column<>(valueSelector, dataFormat, columnWidth);
        }
    }
}
