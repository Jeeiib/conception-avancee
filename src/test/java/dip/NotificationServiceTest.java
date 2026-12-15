package dip;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("Notification : le service passe par le moyen d'envoi qu'on lui injecte")
class NotificationServiceTest {

    // Casse attrapée : un service qui garderait un moyen d'envoi codé en dur, ou renverrait le message brut.
    @Test
    @DisplayName("injecté avec l'e-mail, il notifie par e-mail")
    void notifie_par_email() {
        assertEquals("email: bonjour", new NotificationService(new EmailSender()).notifyUser("bonjour"));
    }

    @Test
    @DisplayName("injecté avec le SMS, il notifie par SMS")
    void notifie_par_sms() {
        assertEquals("sms: bonjour", new NotificationService(new SmsSender()).notifyUser("bonjour"));
    }

    // Casse attrapée : un service créé sans moyen d'envoi, qui planterait plus tard au premier message.
    @Test
    @DisplayName("sans moyen d'envoi, il refuse dès la construction")
    void refuse_sans_moyen_d_envoi() {
        NullPointerException erreur = assertThrows(NullPointerException.class, () -> new NotificationService(null));
        assertEquals("Un moyen d'envoi est obligatoire", erreur.getMessage());
    }
}
