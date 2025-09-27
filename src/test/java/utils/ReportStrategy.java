package utils;

public interface ReportStrategy {
    void log(String message);
    void pass(String message);
    void fail(String message);
}