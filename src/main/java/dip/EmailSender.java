package dip;

public class EmailSender implements MessageSender {
    @Override
    public String send(String message) {
        return "email: " + message;
    }
}
