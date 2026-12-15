package ocp;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("Remises : mêmes montants qu'avant le refactoring")
class DiscountPolicyTest {

    // Valeurs reprises de l'ancien switch : STANDARD 0 %, PREMIUM 10 %, VIP 20 %.
    static Stream<Arguments> remises() {
        return Stream.of(
                Arguments.of(new StandardDiscount(), 200.0, 0.0),
                Arguments.of(new PremiumDiscount(), 200.0, 20.0),
                Arguments.of(new VipDiscount(), 200.0, 40.0));
    }

    // Casse attrapée : un taux faux, ou une règle qui renvoie le montant au lieu de la remise.
    @ParameterizedTest(name = "{0} sur {1} donne {2}")
    @MethodSource("remises")
    @DisplayName("le calculateur applique la règle du client")
    void applique_la_regle(DiscountPolicy regle, double montant, double remiseAttendue) {
        assertEquals(remiseAttendue, new DiscountCalculator().computeDiscount(regle, montant), 1e-9);
    }

    // Casse attrapée : une règle oubliée qui passerait en silence pour « pas de remise ».
    @Test
    @DisplayName("sans règle, le calculateur refuse au lieu de deviner")
    void refuse_sans_regle() {
        NullPointerException erreur = assertThrows(NullPointerException.class,
                () -> new DiscountCalculator().computeDiscount(null, 200.0));
        assertEquals("La règle de remise est obligatoire (StandardDiscount pour aucune remise)", erreur.getMessage());
    }
}
