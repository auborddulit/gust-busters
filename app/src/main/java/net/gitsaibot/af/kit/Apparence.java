package net.gitsaibot.af.kit;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;

import net.gitsaibot.af.R;

/**
 * Apparence de l'app selon le kit graphisme : thème (Système · Clair · Sombre), couleur d'accent et langue.
 * Rangée à part des réglages des widgets, pour que la sauvegarde et la restauration ne la touchent pas.
 */
public final class Apparence {
    public static final String SYSTEME = "systeme";
    public static final String CLAIR = "clair";
    public static final String SOMBRE = "sombre";

    /** Clés des accents du kit, dans l'ordre d'affichage. */
    public static final String[] ACCENTS = { "systeme", "grenat", "abricot", "genet", "sapin", "torrent", "gentiane" };

    private static final String FICHIER = "apparence";

    private Apparence() {}

    private static SharedPreferences prefs(Context c) {
        return c.getApplicationContext().getSharedPreferences(FICHIER, Context.MODE_PRIVATE);
    }

    public static String theme(Context c) {
        String t = prefs(c).getString("theme", SYSTEME);
        return CLAIR.equals(t) || SOMBRE.equals(t) ? t : SYSTEME;
    }

    public static void setTheme(Context c, String t) {
        prefs(c).edit().putString("theme", t).apply();
        appliquerTheme(c);
    }

    public static void appliquerTheme(Context c) {
        String t = theme(c);
        AppCompatDelegate.setDefaultNightMode(
                CLAIR.equals(t) ? AppCompatDelegate.MODE_NIGHT_NO
                        : SOMBRE.equals(t) ? AppCompatDelegate.MODE_NIGHT_YES
                        : AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
    }

    /** Accent choisi ; une valeur inconnue redevient Système. */
    public static String accent(Context c) {
        return accentActuel(prefs(c).getString("accent", SYSTEME));
    }

    /**
     * Valeur enregistrée → accent d'aujourd'hui. Un accent de l'ancienne palette du kit donne celui
     * qui le remplace (guide de style du kit, § 3) ; une valeur inconnue ou absente donne Système.
     */
    static String accentActuel(String a) {
        if (a == null) return SYSTEME;
        switch (a) {
            case "sarcelle": return "torrent";
            case "bleu": return "gentiane";
            case "prune": return "grenat";
            case "cuivre": return "abricot";
            case "ocre": return "genet";
            case "vert": return "sapin";
        }
        for (String k : ACCENTS) if (k.equals(a)) return a;
        return SYSTEME;
    }

    public static void setAccent(Context c, String a) {
        prefs(c).edit().putString("accent", a).apply();
    }

    /** Surcouche de couleur à poser sur le thème d'un écran, avant son affichage. */
    public static int surcouche(String accent) {
        switch (accent) {
            case "grenat": return R.style.Accent_Grenat;
            case "abricot": return R.style.Accent_Abricot;
            case "genet": return R.style.Accent_Genet;
            case "sapin": return R.style.Accent_Sapin;
            case "torrent": return R.style.Accent_Torrent;
            case "gentiane": return R.style.Accent_Gentiane;
            default: return R.style.Accent_Systeme;
        }
    }

    /** Couleur d'un accent fixe (pour les pastilles), dans le thème de [c]. Système : la couleur du téléphone. */
    public static int couleur(Context c, String accent) {
        switch (accent) {
            case "grenat": return c.getColor(io.github.auborddulit.kit.base.R.color.kit_grenat);
            case "abricot": return c.getColor(io.github.auborddulit.kit.base.R.color.kit_abricot);
            case "genet": return c.getColor(io.github.auborddulit.kit.base.R.color.kit_genet);
            case "sapin": return c.getColor(io.github.auborddulit.kit.base.R.color.kit_sapin);
            case "torrent": return c.getColor(io.github.auborddulit.kit.base.R.color.kit_torrent);
            case "gentiane": return c.getColor(io.github.auborddulit.kit.base.R.color.kit_gentiane);
            default: return c.getColor(io.github.auborddulit.kit.base.R.color.kit_torrent);
        }
    }

    /** Nom d'un accent, dans la langue de l'app. */
    public static int nom(String accent) {
        switch (accent) {
            case "grenat": return io.github.auborddulit.kit.base.R.string.kit_accent_grenat;
            case "abricot": return io.github.auborddulit.kit.base.R.string.kit_accent_abricot;
            case "genet": return io.github.auborddulit.kit.base.R.string.kit_accent_genet;
            case "sapin": return io.github.auborddulit.kit.base.R.string.kit_accent_sapin;
            case "torrent": return io.github.auborddulit.kit.base.R.string.kit_accent_torrent;
            case "gentiane": return io.github.auborddulit.kit.base.R.string.kit_accent_gentiane;
            default: return io.github.auborddulit.kit.base.R.string.kit_accent_systeme;
        }
    }

    /** Langue de l'app : "" = celle du téléphone, sinon "fr", "en" ou "de". */
    public static String langue() {
        String t = AppCompatDelegate.getApplicationLocales().toLanguageTags();
        if (t.isEmpty()) return "";
        return t.split(",")[0].split("-")[0];
    }

    public static void setLangue(String l) {
        AppCompatDelegate.setApplicationLocales(
                l.isEmpty() ? LocaleListCompat.getEmptyLocaleList() : LocaleListCompat.forLanguageTags(l));
    }
}
