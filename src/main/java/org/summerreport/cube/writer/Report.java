package org.summerreport.cube.writer;

import io.vavr.collection.List;

public class Report {
    private final List<Sheet> sheets;

    public Report(List<Sheet> sheets) {
        this.sheets = sheets;
    }

    public List<Sheet> getSheets() {
        return sheets;
    }
}
