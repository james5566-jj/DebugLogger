package com.jd.logger.core;

import com.jd.logger.annotations.DebugLog;
import com.jd.logger.model.LogEntry;
import java.lang.reflect.Method;

/**
 * Handles method logging using reflection.
 */
public class DebugLoggerAspect {

    public static Object execute(Object target, String methodName, Object... args) {
        Object result = null;
        try {
            Method method = findMethod(target, methodName, args);
            DebugLog annotation = method.getAnnotation(DebugLog.class);

            if (annotation != null) {
                long start = System.currentTimeMillis();
                try {
                    result = method.invoke(target, args);
                    long end = System.currentTimeMillis();
                    logEntry(annotation.action(), target, methodName, end - start, "SUCCESS", "Method executed successfully");
                } catch (Exception e) {
                    logEntry(annotation.action(), target, methodName, 0, "FAILED", e.getMessage());
                }
            } else {
                result = method.invoke(target, args);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    private static Method findMethod(Object target, String methodName, Object... args) throws NoSuchMethodException {
        for (Method m : target.getClass().getDeclaredMethods()) {
            if (m.getName().equals(methodName) && m.getParameterCount() == args.length) {
                m.setAccessible(true);
                return m;
            }
        }
        throw new NoSuchMethodException("Method not found: " + methodName);
    }

    private static void logEntry(String action, Object target, String methodName, long execTime, String status, String message) {
        LogEntry log = new LogEntry();
        log.put(LogFieldEnum.TIMESTAMP, ActionLogFormatter.getTimestamp());
        log.put(LogFieldEnum.ACTION_ID, action);
        log.put(LogFieldEnum.CLASS_NAME, target.getClass().getSimpleName());
        log.put(LogFieldEnum.METHOD_NAME, methodName);
        log.put(LogFieldEnum.EXECUTION_TIME_MS, execTime);
        log.put(LogFieldEnum.STATUS, status);
        log.put(LogFieldEnum.MESSAGE, message);

        String json = ActionLogFormatter.formatToJson(log.getLogMap());
        ActionLoggerTracker.writeLog(json);
    }
}
