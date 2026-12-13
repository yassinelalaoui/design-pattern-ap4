package ma.glsid.designpatterns.framework;

import ma.glsid.designpatterns.compression.CompresseurImage;
import ma.glsid.designpatterns.filter.FiltreImage;
import java.util.Objects;

/** Le contexte expose les opérations stables et délègue les variantes aux stratégies. */
public final class FrameworkImage {
    private FiltreImage filtre;
    private CompresseurImage compresseur;

    public FrameworkImage(FiltreImage filtre, CompresseurImage compresseur) {
        this.filtre = Objects.requireNonNull(filtre);
        this.compresseur = Objects.requireNonNull(compresseur);
    }
    public int[] filter(int[] data) { return filtre.filter(data); }
    public int[] compresser(int[] data) { return compresseur.compresser(data); }
    public void setFiltre(FiltreImage filtre) { this.filtre = Objects.requireNonNull(filtre); }
    public void setCompresseur(CompresseurImage compresseur) { this.compresseur = Objects.requireNonNull(compresseur); }
}
