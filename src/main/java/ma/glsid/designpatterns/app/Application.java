package ma.glsid.designpatterns.app;

import ma.glsid.designpatterns.compression.CompresseurImage;
import ma.glsid.designpatterns.filter.FiltreImage;
import ma.glsid.designpatterns.framework.FrameworkImage;
import java.util.Arrays;
import java.util.Scanner;

/** Saisie interactive et chargement des classes concrètes par leur nom. */
public final class Application {
    private Application() { }

    public static void main(String[] args) {
        try (Scanner clavier = new Scanner(System.in)) {
            System.out.print("Pixels (entiers séparés par des espaces) : ");
            int[] pixels = Arrays.stream(clavier.nextLine().trim().split("\\s+"))
                    .filter(s -> !s.isBlank()).mapToInt(Integer::parseInt).toArray();
            System.out.print("Classe du filtre : ");
            FiltreImage premier = creer(clavier.nextLine(), FiltreImage.class);
            System.out.print("Classe du compresseur : ");
            CompresseurImage compression = creer(clavier.nextLine(), CompresseurImage.class);

            FrameworkImage framework = new FrameworkImage(premier, compression);
            int[] filtre1 = framework.filter(pixels);
            System.out.println("Après le premier filtre : " + Arrays.toString(filtre1));

            System.out.print("Autre classe de filtre (Entrée pour garder le filtre courant) : ");
            String remplacement = clavier.nextLine().trim();
            if (!remplacement.isEmpty()) {
                framework.setFiltre(creer(remplacement, FiltreImage.class));
                System.out.println("Après remplacement dynamique : " + Arrays.toString(framework.filter(pixels)));
            }
            System.out.println("Après compression : " + Arrays.toString(framework.compresser(filtre1)));
        } catch (ReflectiveOperationException | IllegalArgumentException e) {
            System.err.println("Impossible d’exécuter le traitement : " + e.getMessage());
        }
    }

    private static <T> T creer(String nomClasse, Class<T> type) throws ReflectiveOperationException {
        Class<?> classe = Class.forName(nomClasse.trim());
        Object instance = classe.getDeclaredConstructor().newInstance();
        if (!type.isInstance(instance)) {
            throw new IllegalArgumentException(nomClasse + " n’implémente pas " + type.getSimpleName());
        }
        return type.cast(instance);
    }
}
