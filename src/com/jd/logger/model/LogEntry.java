package com.jd.logger.model;

import java.util.LinkedHashMap;
import java.util.Map;
import com.jd.logger.core.LogFieldEnum;

/**
 * Represents a structured log record.
 */
public class LogEntry {
    private final Map<String, Object> logMap = new LinkedHashMap<>();

    public void put(LogFieldEnum field, Object value) {
        logMap.put(field.name(), value);
    }

    public Map<String, Object> getLogMap() {
        return logMap;
    }
}
