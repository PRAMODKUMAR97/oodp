public class WordProcessor extends DocumentProcessor {
    protected void openDocument() {
        System.out.println("Opening Word document...");
    }

    protected void processContent() {
        System.out.println("Processing Word document content...");
    }

    protected void saveDocument() {
        System.out.println("Saving Word document...");
    }

    protected void closeDocument() {
        System.out.println("Closing Word document...");
    }
}
