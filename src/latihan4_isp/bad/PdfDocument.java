package latihan4_isp.bad;

public class PdfDocument implements Document {

    private String fileName;

    public PdfDocument(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void read() {
        System.out.println("[PDF] Reading document: " + fileName);
    }

    @Override
    public void edit(String content) {
        throw new UnsupportedOperationException("PDF documents cannot be edited");
    }

    @Override
    public void print() {
        System.out.println("[PDF] Printing document: " + fileName);
    }

    @Override
    public void calculate(String formula) {
        throw new UnsupportedOperationException("PDF cannot perform calculations");
    }

    @Override
    public void resize(int width, int height) {
        throw new UnsupportedOperationException("PDF cannot be resized");
    }
}
