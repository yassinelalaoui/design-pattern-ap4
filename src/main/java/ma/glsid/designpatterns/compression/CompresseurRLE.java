package ma.glsid.designpatterns.compression;

import java.util.ArrayList;
import java.util.List;

/** Encodage RLE : couples successifs (valeur, nombre de répétitions). */
public final class CompresseurRLE extends CompresseurImage {
    @Override protected int[] compresserDonnees(int[] data) {
        List<Integer> sortie = new ArrayList<>();
        for (int i = 0; i < data.length;) {
            int valeur = data[i], compte = 1;
            while (i + compte < data.length && data[i + compte] == valeur) compte++;
            sortie.add(valeur);
            sortie.add(compte);
            i += compte;
        }
        return sortie.stream().mapToInt(Integer::intValue).toArray();
    }
}
