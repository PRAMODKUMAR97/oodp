public abstract class DocumentProcessor {
    protected abstract void openDocument();
    protected abstract void processContent();
    protected abstract void saveDocument();
    protected abstract void closeDocument();

    public final void processDocument() {
        openDocument();
        processContent();
        saveDocument();
        closeDocument();
    }
}
