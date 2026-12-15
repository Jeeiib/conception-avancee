package srp;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("Collaborateurs de la facture : le comportement d'avant le refactoring est conservé")
class InvoiceCollaboratorsTest {

    private final Invoice invoice = new Invoice("Alice", 42.5);

    // Casse attrapée : le fichier ne reçoit pas le résumé (rien d'écrit, mauvais contenu).
    @Test
    @DisplayName("l'enregistrement écrit le résumé de la facture dans le fichier")
    void enregistre_le_resume(@TempDir Path dossier) throws IOException {
        Path fichier = dossier.resolve("facture.txt");

        new InvoiceFileStorage().saveToFile(invoice, fichier.toString());

        assertEquals("Alice owes 42.5" + System.lineSeparator(), Files.readString(fichier));
    }

    // Casse attrapée : une erreur d'écriture avalée en silence.
    @Test
    @DisplayName("un chemin impossible à écrire remonte une erreur")
    void chemin_impossible(@TempDir Path dossier) {
        String cheminDansUnDossierAbsent = dossier.resolve("absent/facture.txt").toString();

        UncheckedIOException erreur = assertThrows(UncheckedIOException.class,
                () -> new InvoiceFileStorage().saveToFile(invoice, cheminDansUnDossierAbsent));
        assertEquals("Impossible d'enregistrer la facture dans " + cheminDansUnDossierAbsent, erreur.getMessage());
    }

    // Casse attrapée : destinataire oublié ou résumé absent du message envoyé.
    @Test
    @DisplayName("l'e-mail part au bon destinataire avec le résumé de la facture")
    void envoie_le_resume_au_destinataire() {
        ByteArrayOutputStream sortie = new ByteArrayOutputStream();

        new EmailService(new PrintStream(sortie, true, StandardCharsets.UTF_8)).send(invoice, "bob@example.com");

        assertEquals("Email to bob@example.com: Alice owes 42.5" + System.lineSeparator(),
                sortie.toString(StandardCharsets.UTF_8));
    }
}
