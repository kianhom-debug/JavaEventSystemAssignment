public class Report {
    private int reportId;
    private String reportType;

    public Report(int reportId, String reportType) {
        this.reportId = reportId;
        this.reportType = reportType;
    }

    public void generateReport() {
        System.out.println("Generating " + reportType + " report...");
    }

    public void displayReport() {
        System.out.println("Report ID: " + reportId);
        System.out.println("Report Type: " + reportType);
    }
}