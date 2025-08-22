package org.summerreport.cube.helper;

public class DevUtils {
    public static <T> T notImplemented() {
        throw new RuntimeException("???");
    }

    public static <T> T matchError(Object unmatchedValue) {
        StringBuilder sb = new StringBuilder();
        sb.append("match error on ");
        if (unmatchedValue != null) {
            sb.append(unmatchedValue.toString()).append(" (of ").append(unmatchedValue.getClass().getTypeName()).append(")");
        } else {
            sb.append("null");
        }

        throw new RuntimeException(sb.toString());
    }

    public static void require(boolean requireTrue) {
        if (!requireTrue) throw new RuntimeException("requirement failed");
    }

    /** Singleton instance of Void type, null.
     *  This method is created for better type inference, where null literal would be infered as Object */
    public static final Void unit = null;
}
