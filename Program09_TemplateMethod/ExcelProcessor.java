public class ExcelProcessor extends DocumentProcessor {
    protected void openDocument() {
        System.out.println("Opening Excel document...");
    }

    protected void processContent() {
        System.out.println("Processing Excel document content...");
    }

    protected void saveDocument() {
        System.out.println("Saving Excel document...");
    }

    protected void closeDocument() {
        System.out.println("Closing Excel document...");
    }
}
