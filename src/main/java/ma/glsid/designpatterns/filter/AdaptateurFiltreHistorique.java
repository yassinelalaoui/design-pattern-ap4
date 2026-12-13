package ma.glsid.designpatterns.filter;

/** Adapter entre le contrat actuel filter(data) et l’API historique à deux paramètres. */
public final class AdaptateurFiltreHistorique implements FiltreImage {
    private final ImplNonStandard ancienFiltre;
    private final String nomFiltre;

    public AdaptateurFiltreHistorique() { this(new ImplNonStandard(), "negatif"); }
    public AdaptateurFiltreHistorique(ImplNonStandard ancienFiltre, String nomFiltre) {
        this.ancienFiltre = ancienFiltre;
        this.nomFiltre = nomFiltre;
    }
    @Override public int[] filter(int[] data) { return ancienFiltre.appliquerFiltre(nomFiltre, data); }
}
