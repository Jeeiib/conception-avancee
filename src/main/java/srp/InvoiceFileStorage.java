package srp;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Enregistre une facture dans un fichier. Seule raison de changer : la façon de stocker. */
public class InvoiceFileStorage {

    public void saveToFile(Invoice invoice, String path) {
        try {
            Files.writeString(Path.of(path), invoice.summary() + System.lineSeparator());
        } catch (IOException e) {
            throw new UncheckedIOException("Impossible d'enregistrer la facture dans " + path, e);
        }
    }
}
