package com.jd.logger.core;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Manages log writing to console and file.
 */
public class ActionLoggerTracker {

    private static final String LOG_DIR = "logs";
    private static final String LOG_FILE = LOG_DIR + "/app.log";
    private static BufferedWriter writer;

    static {
        try {
            File dir = new File(LOG_DIR);
            if (!dir.exists()) dir.mkdirs();
            // Overwrite file for each new execution
            writer = new BufferedWriter(new FileWriter(LOG_FILE, false));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void writeLog(String jsonLog) {
        try {
            System.out.println(jsonLog);
            writer.write(jsonLog);
            writer.newLine();
            writer.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
