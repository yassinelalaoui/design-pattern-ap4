package ma.glsid.designpatterns.compression;

/** Template Method : le squelette est fixe, les étapes concrètes sont déléguées. */
public abstract class CompresseurImage {
    public final int[] compresser(int[] data) {
        verifier(data);
        int[] prepare = preparer(data.clone());
        int[] compresse = compresserDonnees(prepare);
        return finaliser(compresse);
    }
    protected int[] preparer(int[] data) { return data; }
    protected abstract int[] compresserDonnees(int[] data);
    protected int[] finaliser(int[] data) { return data; }
    private void verifier(int[] data) {
        if (data == null) throw new IllegalArgumentException("Les données de l’image sont nulles.");
    }
}
