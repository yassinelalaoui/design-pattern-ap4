package ma.glsid.designpatterns.filter;

public final class FiltreIdentite implements FiltreImage {
    @Override public int[] filter(int[] data) { return data.clone(); }
}
