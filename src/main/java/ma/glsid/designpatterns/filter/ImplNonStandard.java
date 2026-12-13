package ma.glsid.designpatterns.filter;

/** Exemple d’ancienne API conservée telle quelle pour illustrer l’adaptation. */
public class ImplNonStandard {
    public int[] appliquerFiltre(String filterName, int[] data) {
        int[] result = data.clone();
        switch (filterName.toLowerCase()) {
            case "negatif" -> { for (int i = 0; i < result.length; i++) result[i] = 255 - Math.max(0, Math.min(255, result[i])); }
            case "seuil" -> { for (int i = 0; i < result.length; i++) result[i] = result[i] >= 128 ? 255 : 0; }
            case "identite" -> { /* copie défensive déjà créée */ }
            default -> throw new IllegalArgumentException("Filtre historique inconnu : " + filterName);
        }
        return result;
    }
}
