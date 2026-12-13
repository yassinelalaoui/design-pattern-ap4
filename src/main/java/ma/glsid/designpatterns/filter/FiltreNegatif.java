package ma.glsid.designpatterns.filter;

public final class FiltreNegatif implements FiltreImage {
    @Override public int[] filter(int[] data) {
        int[] result = data.clone();
        for (int i = 0; i < result.length; i++) result[i] = 255 - borne(result[i]);
        return result;
    }
    private int borne(int pixel) { return Math.max(0, Math.min(255, pixel)); }
}
