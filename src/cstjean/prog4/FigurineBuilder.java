package cstjean.prog4;

/**
 * Classe builder pour les figurines.
 */
public class FigurineBuilder implements FigurineBuildable {
    /**
     * L'instance de figurine que se fait builder.
     */
    private Figurine figurine;

    /**
     * Constructeur par défaut de la classe FigurineBuilder.
     */
    public FigurineBuilder() {
        figurine = new Figurine();
    }

    @Override
    public void reset() {
        figurine = new Figurine();
    }

    @Override
    public void setTete(String tete) {
        System.out.println("Création de la tête de la figurine");
        figurine.setTete(tete);
    }

    @Override
    public void setCorps(String corps) {
        System.out.println("Création du corps de la figurine");
        figurine.setCorps(corps);
    }

    @Override
    public void setChapeau(String chapeau) {
        System.out.println("Création du chapeau de la figurine");
        figurine.setChapeau(chapeau);
    }

    @Override
    public void setHabit(String habit) {
        System.out.println("Création de l'habit de la figurine");
        figurine.setHabit(habit);
    }

    @Override
    public Figurine getFigurine() {
        return figurine;
    }
}
