public class PDFProcessor extends DocumentProcessor {
    protected void openDocument() {
        System.out.println("Opening PDF document...");
    }

    protected void processContent() {
        System.out.println("Processing PDF document content...");
    }

    protected void saveDocument() {
        System.out.println("Saving PDF document...");
    }

    protected void closeDocument() {
        System.out.println("Closing PDF document...");
    }
}
