package dip;

import java.util.Objects;

/**
 * Politique de haut niveau : notifier un utilisateur. Elle ne connaît que l'abstraction
 * {@link MessageSender}, reçue par le constructeur. Le choix entre e-mail et SMS se fait
 * à l'assemblage, plus dans ce service : il n'y a plus de {@code new} ni de test sur une chaîne.
 */
public class NotificationService {
    private final MessageSender sender;

    public NotificationService(MessageSender sender) {
        this.sender = Objects.requireNonNull(sender, "Un moyen d'envoi est obligatoire");
    }

    public String notifyUser(String message) {
        return sender.send(message);
    }
}
