package utils;
public class ExtentReportImpl implements ReportStrategy {
    @Override
    public void log(String message) { System.out.println("[Extent Log] " + message); }
    @Override
    public void pass(String message) { System.out.println("[Extent PASS] " + message); }
    @Override
    public void fail(String message) { System.out.println("[Extent FAIL] " + message); }
}