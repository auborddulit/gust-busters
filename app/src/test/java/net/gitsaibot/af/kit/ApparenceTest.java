package net.gitsaibot.af.kit;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class ApparenceTest {

    @Test
    public void unAncienAccentDonneCeluiQuiLeRemplace() {
        assertEquals("torrent", Apparence.accentActuel("sarcelle"));
        assertEquals("gentiane", Apparence.accentActuel("bleu"));
        assertEquals("grenat", Apparence.accentActuel("prune"));
        assertEquals("abricot", Apparence.accentActuel("cuivre"));
        assertEquals("genet", Apparence.accentActuel("ocre"));
        assertEquals("sapin", Apparence.accentActuel("vert"));
    }

    @Test
    public void lesAccentsActuelsSontGardes() {
        for (String a : Apparence.ACCENTS) assertEquals(a, Apparence.accentActuel(a));
        assertEquals(Apparence.SYSTEME, Apparence.accentActuel("inconnu"));
        assertEquals(Apparence.SYSTEME, Apparence.accentActuel(null));
    }
}
