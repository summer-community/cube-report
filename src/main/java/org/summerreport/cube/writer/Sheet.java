package org.summerreport.cube.writer;

import io.vavr.control.Option;

public class Sheet {
    private final String name;
    private final SheetContent content;
    private Option<PrintSetting> printSetting;

    public Sheet(String name, SheetContent content) {
        this.name = name;
        this.content = content;
        this.printSetting = Option.none();
    }

    public Sheet(String name, SheetContent content, Option<PrintSetting> printSetting) {
        this.name = name;
        this.content = content;
        this.printSetting = printSetting;
    }

    public String getName() {
        return name;
    }

    public SheetContent getContent() {
        return content;
    }

    public Option<PrintSetting> getPrintSetting() {
        return printSetting;
    }

    public Sheet withPrintSetting(PrintSetting printSetting) {
        return new Sheet(name, content, Option.of(printSetting));
    }
}
