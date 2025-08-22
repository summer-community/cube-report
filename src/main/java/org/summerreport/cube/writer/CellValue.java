package org.summerreport.cube.writer;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;

public interface CellValue {
    class Text implements CellValue {
        private final String value;

        public Text(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }

    static Text text(String value) {
        return new Text(value);
    }

    class Numeric implements CellValue {
        private final double value;

        public Numeric(double value) {
            this.value = value;
        }

        public double getValue() {
            return value;
        }
    }

    static Numeric numeric(double value) {
        return new Numeric(value);
    }

    class Date implements CellValue {
        private final LocalDate value;

        public Date(LocalDate value) {
            this.value = value;
        }

        public LocalDate getValue() {
            return value;
        }
    }

    static Date date(LocalDate value) {
        return new Date(value);
    }

    class DateTime implements CellValue {
        private final LocalDateTime value;

        public DateTime(LocalDateTime value) {
            this.value = value;
        }

        public LocalDateTime getValue() {
            return value;
        }
    }

    static DateTime dateTime(LocalDateTime value) {
        return new DateTime(value);
    }

    static DateTime dateTime(Instant value) {
        return dateTime(LocalDateTime.ofInstant(value, ZoneId.systemDefault()));
    }

    class Blank implements CellValue {}

    static final Blank blank = new Blank();

    class Formula implements CellValue {
        private final String formula;

        public Formula(String formula) {
            this.formula = formula;
        }

        public String getFormula() {
            return formula;
        }
    }

    static Formula formula(String formula) {
        return new Formula(formula);
    }
}
