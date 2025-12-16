package src.util;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDateTime;

public class LoggerUtil {

    public static void log(String msg) {
        try (PrintWriter pw = new PrintWriter(new FileWriter("activity.log", true))) {
            pw.println(LocalDateTime.now() + " : " + msg);
        } catch (Exception ignored) {
            // intentionally ignored
        }
    }
}

