package dip;

/** L'abstraction dont dépend le service de notification : un moyen d'envoyer un message. */
public interface MessageSender {
    String send(String message);
}
