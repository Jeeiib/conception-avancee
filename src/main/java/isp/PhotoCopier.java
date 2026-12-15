package isp;

/** Un photocopieur : il imprime et scanne, mais ne faxe pas. */
public class PhotoCopier implements Printable, Scannable {
    @Override
    public String print(String content) {
        return "printing: " + content;
    }

    @Override
    public String scan(String content) {
        return "scanning: " + content;
    }
}
