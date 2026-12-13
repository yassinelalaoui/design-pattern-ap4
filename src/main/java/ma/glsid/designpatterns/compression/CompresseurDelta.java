package ma.glsid.designpatterns.compression;

/** Variante pédagogique : premier pixel absolu, puis différences successives. */
public final class CompresseurDelta extends CompresseurImage {
    @Override protected int[] compresserDonnees(int[] data) {
        int[] resultat = new int[data.length];
        if (data.length == 0) return resultat;
        resultat[0] = data[0];
        for (int i = 1; i < data.length; i++) resultat[i] = data[i] - data[i - 1];
        return resultat;
    }
}
