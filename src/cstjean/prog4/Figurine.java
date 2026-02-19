package cstjean.prog4;

import java.util.concurrent.TimeUnit;

/**
 * Détails et génération d'un modèle 3D d'une figurine POP!
 *
 * @author Gabriel T. St-Hilaire
 */
class Figurine implements Cloneable {
    /**
     * Saut de ligne multiplateforme
     */
    static final String SAUT_LIGNE = System.lineSeparator();

    /**
     * Composants nécessaires pour construire un modèle 3D
     */
    private String tete;
    private String corps;
    private String chapeau;
    private String habit;

    /**
     * Le modèle 3D généré à partir des composants
     */
    private String modele3D = "Le modèle doit être généré avant d'être utilisé ...";

    /**
     * TODO Pas très SOLID comme approche mais c'est pour simplifier l'exercice ... Devrait être encapsulé dans une classe.
     */
    void genererPlan() {
        try {
            System.out.println("--- Début de la génération du modèle 3D ... ---");

            StringBuilder planBuilder = new StringBuilder();

            System.out.println("Génération de la tête ...");
            TimeUnit.SECONDS.sleep(1);
            planBuilder.append(tete);
            planBuilder.append(SAUT_LIGNE);

            System.out.println("Génération du corps ...");
            TimeUnit.SECONDS.sleep(1);
            planBuilder.append(corps);
            planBuilder.append(SAUT_LIGNE);

            System.out.println("Génération du chapeau ...");
            TimeUnit.SECONDS.sleep(1);
            planBuilder.append(chapeau);
            planBuilder.append(SAUT_LIGNE);

            System.out.println("Génération de l'habit ...");
            TimeUnit.SECONDS.sleep(1);
            planBuilder.append(habit);
            planBuilder.append(SAUT_LIGNE);

            modele3D = planBuilder.toString();

            System.out.println("--- Modèle 3D généré ! ---");

        } catch (InterruptedException e) {
            // Pas géré pour l'exercice
            e.printStackTrace();
        }
    }

    void setTete(String tete) {
        this.tete = tete;
    }

    void setCorps(String corps) {
        this.corps = corps;
    }

    void setChapeau(String chapeau) {
        this.chapeau = chapeau;
    }

    void setHabit(String habit) {
        this.habit = habit;
    }

    @Override
    public Figurine clone() {
        Figurine clone = null;

        try {
            clone = (Figurine) super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }

        return clone;
    }
}
