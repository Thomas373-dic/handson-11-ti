package latihan4_isp.bad;

public class ImageDocument implements Document {

    private String fileName;

    public ImageDocument(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void read() {
        System.out.println("[IMAGE] Reading image: " + fileName);
    }

    @Override
    public void edit(String content) {
        throw new UnsupportedOperationException("Image cannot be edited");
    }

    @Override
    public void print() {
        throw new UnsupportedOperationException("Image documents cannot be printed");
    }

    @Override
    public void calculate(String formula) {
        throw new UnsupportedOperationException("Image cannot perform calculations");
    }

    @Override
    public void resize(int width, int height) {
        System.out.println("[IMAGE] Resizing image: " + fileName +
                " to " + width + "x" + height);
    }
}