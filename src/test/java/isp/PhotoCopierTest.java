package isp;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Photocopieur : même comportement qu'avant le refactoring")
class PhotoCopierTest {

    // Casse attrapée : scan() qui imprimerait, ou print() et scan() inversés.
    @Test
    @DisplayName("il imprime et scanne le contenu reçu")
    void imprime_et_scanne() {
        PhotoCopier copieur = new PhotoCopier();

        assertEquals("printing: doc", copieur.print("doc"));
        assertEquals("scanning: doc", copieur.scan("doc"));
    }
}
