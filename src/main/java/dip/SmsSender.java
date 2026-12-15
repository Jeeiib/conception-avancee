package dip;

public class SmsSender implements MessageSender {
    @Override
    public String send(String message) {
        return "sms: " + message;
    }
}
