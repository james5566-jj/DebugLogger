package com.jd.logger.core;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

/**
 * Converts log maps into JSON-like strings.
 */
public class ActionLogFormatter {

    public static String formatToJson(Map<String, Object> logMap) {
        StringBuilder sb = new StringBuilder("{");
        boolean first = true;
        for (Map.Entry<String, Object> entry : logMap.entrySet()) {
            if (!first) sb.append(", ");
            sb.append("\"").append(entry.getKey()).append("\": \"").append(entry.getValue()).append("\"");
            first = false;
        }
        sb.append("}");
        return sb.toString();
    }

    public static String getTimestamp() {
        return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS").format(new Date());
    }
}
