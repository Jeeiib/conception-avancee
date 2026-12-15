package isp;

/** Une vieille imprimante : elle imprime, et c'est tout ce qu'elle promet. */
public class OldPrinter implements Printable {
    @Override
    public String print(String content) {
        return "printing: " + content;
    }
}
