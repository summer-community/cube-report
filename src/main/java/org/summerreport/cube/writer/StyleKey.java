package org.summerreport.cube.writer;

import io.vavr.control.Option;
import org.apache.poi.ss.usermodel.BorderStyle;

import java.util.Objects;

public class StyleKey {
    private final int fontSize;
    private final boolean bold;
    private final boolean wrapText;
    private final Option<String> dataFormat;
    private final BorderStyle borderStyle;

    public StyleKey(int fontSize, boolean bold, boolean wrapText, Option<String> dataFormat, BorderStyle borderStyle) {
        this.fontSize = fontSize;
        this.bold = bold;
        this.wrapText = wrapText;
        this.dataFormat = dataFormat;
        this.borderStyle = borderStyle;
    }

    public int getFontSize() {
        return fontSize;
    }

    public boolean isBold() {
        return bold;
    }

    public boolean isWrapText() {
        return wrapText;
    }

    public Option<String> getDataFormat() {
        return dataFormat;
    }

    public BorderStyle getBorderStyle() {
        return borderStyle;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        StyleKey styleKey = (StyleKey) o;
        return fontSize == styleKey.fontSize && bold == styleKey.bold && wrapText == styleKey.wrapText && dataFormat.equals(styleKey.dataFormat) && borderStyle == styleKey.borderStyle;
    }

    @Override
    public int hashCode() {
        return Objects.hash(fontSize, bold, wrapText, dataFormat, borderStyle);
    }
}
