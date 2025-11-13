import com.jd.logger.core.DebugLoggerAspect;
import com.jd.logger.example.DemoService;

/**
 * Main runner class for demonstration.
 */
public class Main {
    public static void main(String[] args) {
        DemoService demo = new DemoService();
        DebugLoggerAspect.execute(demo, "processOrder");
        DebugLoggerAspect.execute(demo, "processPayment");
    }
}
