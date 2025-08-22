package org.summerreport.cube.writer;

import io.vavr.control.Option;

public class PrintSetting {
    private Option<String> leftHeader;
    private Option<String> centerHeader;
    private Option<String> rightHeader;
    private Option<Boolean> autobreaks;
    private Option<Boolean> fitToPage;
    private Option<Short> fitWidth;
    private Option<Short> fitHeight;
    private Option<Boolean> landscape;
    private Option<Short> paperSize;
    private Option<RepeatingRowSetting> repeatingRowSetting;

    public PrintSetting() {
        this.leftHeader = Option.none();
        this.centerHeader = Option.none();
        this.rightHeader = Option.none();
        this.autobreaks = Option.none();
        this.fitToPage = Option.none();
        this.fitWidth = Option.none();
        this.fitHeight = Option.none();
        this.landscape = Option.none();
        this.paperSize = Option.none();
        this.repeatingRowSetting = Option.none();
    }

    public PrintSetting(Option<String> leftHeader, Option<String> centerHeader, Option<String> rightHeader, Option<Boolean> autobreaks, Option<Boolean> fitToPage,
                        Option<Short> fitWidth, Option<Short> fitHeight, Option<Boolean> landscape, Option<Short> paperSize, Option<RepeatingRowSetting> repeatingRowSetting) {
        this.leftHeader = leftHeader;
        this.centerHeader = centerHeader;
        this.rightHeader = rightHeader;
        this.autobreaks = autobreaks;
        this.fitToPage = fitToPage;
        this.fitWidth = fitWidth;
        this.fitHeight = fitHeight;
        this.landscape = landscape;
        this.paperSize = paperSize;
        this.repeatingRowSetting = repeatingRowSetting;
    }

    public Option<String> getLeftHeader() {
        return leftHeader;
    }

    public Option<String> getCenterHeader() {
        return centerHeader;
    }

    public Option<String> getRightHeader() {
        return rightHeader;
    }

    public Option<Boolean> getAutobreaks() {
        return autobreaks;
    }

    public Option<Boolean> getFitToPage() {
        return fitToPage;
    }

    public Option<Short> getFitWidth() {
        return fitWidth;
    }

    public Option<Short> getFitHeight() {
        return fitHeight;
    }

    public Option<Boolean> getLandscape() {
        return landscape;
    }

    public Option<Short> getPaperSize() {
        return paperSize;
    }

    public Option<RepeatingRowSetting> getRepeatingRowSetting() {
        return repeatingRowSetting;
    }

    public PrintSetting withLeftHeader(String leftHeader) {
        return new PrintSetting(Option.of(leftHeader), centerHeader, rightHeader, autobreaks, fitToPage, fitWidth, fitHeight, landscape, paperSize, repeatingRowSetting);
    }

    public PrintSetting withCenterHeader(String centerHeader) {
        return new PrintSetting(leftHeader, Option.of(centerHeader), rightHeader, autobreaks, fitToPage, fitWidth, fitHeight, landscape, paperSize, repeatingRowSetting);
    }

    public PrintSetting withRightHeader(String rightHeader) {
        return new PrintSetting(leftHeader, centerHeader, Option.of(rightHeader), autobreaks, fitToPage, fitWidth, fitHeight, landscape, paperSize, repeatingRowSetting);
    }

    public PrintSetting withAutobreaks(boolean autobreaks) {
        return new PrintSetting(leftHeader, centerHeader, rightHeader, Option.of(autobreaks), fitToPage, fitWidth, fitHeight, landscape, paperSize, repeatingRowSetting);
    }

    public PrintSetting withFitToPage(boolean fitToPage) {
        return new PrintSetting(leftHeader, centerHeader, rightHeader, autobreaks, Option.of(fitToPage), fitWidth, fitHeight, landscape, paperSize, repeatingRowSetting);
    }

    public PrintSetting withFitWidth(short fitWidth) {
        return new PrintSetting(leftHeader, centerHeader, rightHeader, autobreaks, fitToPage, Option.of(fitWidth), fitHeight, landscape, paperSize, repeatingRowSetting);
    }

    public PrintSetting withFitHeight(short fitHeight) {
        return new PrintSetting(leftHeader, centerHeader, rightHeader, autobreaks, fitToPage, fitWidth, Option.of(fitHeight), landscape, paperSize, repeatingRowSetting);
    }

    public PrintSetting withLandscape(boolean landscape) {
        return new PrintSetting(leftHeader, centerHeader, rightHeader, autobreaks, fitToPage, fitWidth, fitHeight, Option.of(landscape), paperSize, repeatingRowSetting);
    }

    public PrintSetting withPaperSize(short paperSize) {
        return new PrintSetting(leftHeader, centerHeader, rightHeader, autobreaks, fitToPage, fitWidth, fitHeight, landscape, Option.of(paperSize), repeatingRowSetting);
    }

    public PrintSetting withRepeatingRowSetting(RepeatingRowSetting repeatingRowSetting) {
        return new PrintSetting(leftHeader, centerHeader, rightHeader, autobreaks, fitToPage, fitWidth, fitHeight, landscape, paperSize, Option.of(repeatingRowSetting));
    }
}
