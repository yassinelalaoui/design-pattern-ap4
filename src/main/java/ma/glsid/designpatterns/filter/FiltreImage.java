package ma.glsid.designpatterns.filter;

/** Contrat Strategy : les traitements de filtrage sont interchangeables. */
public interface FiltreImage {
    int[] filter(int[] data);
}
