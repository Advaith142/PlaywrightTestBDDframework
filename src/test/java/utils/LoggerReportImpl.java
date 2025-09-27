package utils;

public class LoggerReportImpl implements ReportStrategy {
    @Override
    public void log(String message) { System.out.println("[Logger Log] " + message); }
    @Override
    public void pass(String message) { System.out.println("[Logger PASS] " + message); }
    @Override
    public void fail(String message) { System.out.println("[Logger FAIL] " + message); }
}