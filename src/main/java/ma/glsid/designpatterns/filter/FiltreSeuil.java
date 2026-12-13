package ma.glsid.designpatterns.filter;

public final class FiltreSeuil implements FiltreImage {
    private final int seuil;
    public FiltreSeuil() { this(128); }
    public FiltreSeuil(int seuil) { this.seuil = seuil; }
    @Override public int[] filter(int[] data) {
        int[] result = data.clone();
        for (int i = 0; i < result.length; i++) result[i] = result[i] >= seuil ? 255 : 0;
        return result;
    }
}
