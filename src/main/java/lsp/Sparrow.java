package lsp;

public class Sparrow extends Bird implements Flyable {
    @Override
    public String fly() {
        return "flap";
    }
}
