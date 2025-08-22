package org.summerreport.cube.writer;

/**
 * For example, if repeat cell address range is 2:5,
 * then startRowIndex is 2 and noOfRows is 4
 */
public class RepeatingRowSetting {
    private int startRowIndex;
    private int noOfRows;

    public RepeatingRowSetting(int startRowIndex, int noOfRows) {
        this.startRowIndex = startRowIndex;
        this.noOfRows = noOfRows;
    }

    public int getStartRowIndex() {
        return startRowIndex;
    }

    public int getNoOfRows() {
        return noOfRows;
    }
}
