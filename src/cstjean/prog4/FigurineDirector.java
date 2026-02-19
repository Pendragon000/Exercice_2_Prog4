package cstjean.prog4;

/**
 * Classe directeur qui permet de créer des figurines selon des recettes.
 */
public class FigurineDirector {
    /**
     * Methode qui créer la figurine modèle 01.
     *
     * @param builder Le builder utilisé pour créer la figurine.
     * @return Un instance de la figurine modèle 01
     */
    public static Figurine BuildFigurine01(FigurineBuilder builder) {
        System.out.println("Création de la figurine modèle 01");
        builder.reset();
        builder.setChapeau("Antenne");
        builder.setTete("Tête Robot");
        builder.setCorps("Corps Robot");
        builder.setHabit("Habit Metal");
        System.out.println("Création de la figurine modèle 01 terminer");
        return builder.getFigurine();
    }

    /**
     * Methode qui créer la figurine de modèle 02.
     *
     * @param builder Le builder utilisé pour créer la figurine.
     * @return Un instance de la figurine modèle 02
     */
    public static Figurine BuildFigurine02(FigurineBuilder builder) {
        System.out.println("Création de la figurine modèle 02");
        builder.reset();
        builder.setChapeau("Tuque");
        builder.setTete("Tête humaine");
        builder.setCorps("Corps humain");
        builder.setHabit("Habit en or");
        System.out.println("Création de la figurine modèle 02 terminer");
        return builder.getFigurine();
    }
}
