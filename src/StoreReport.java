// Task 5: fix static rule errors
public class StoreReport {
    String storeName;                    // Task 5: must stay an instance field
    static int reportsPrinted = 0;       // Task 5: must stay static

    // Task 5: constructor
    StoreReport(String storeName) {
        this.storeName = storeName;
    }

    // Task 5: instance method because it uses storeName
    void printHeader() {
        System.out.println("=== " + storeName + " ===");
        reportsPrinted++;
    }

    void printFooter() {
        System.out.println("Reports printed: " + reportsPrinted);
    }

    static int getReportsPrinted() {     // Task 5: must stay static
        return reportsPrinted;
    }

    public static void main(String[] args) {
        StoreReport r = new StoreReport("Campus Store");
        r.printHeader();
        r.printFooter();
    }
}
