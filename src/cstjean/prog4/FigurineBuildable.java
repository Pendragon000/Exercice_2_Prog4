package cstjean.prog4;

/**
 * Interface qui permet le building de figurine.
 */
public interface FigurineBuildable {
    /**
     * Reset l'instance qui est en construction.
     */
    public void reset();

    /**
     * Set la tête de la figurine.
     *
     * @param tete La tête de la figurine.
     */
    public void setTete(String tete);

    /**
     * Set le corps de la figurine.
     *
     * @param corps Le corps de la figurine.
     */
    public void setCorps(String corps);

    /**
     * Set le chapeau de la figurine.
     *
     * @param chapeau Le chapeau de la figurine.
     */
    public void setChapeau(String chapeau);

    /**
     * Set l'habit de la figurine.
     *
     * @param habit L'habit de la figurine.
     */
    public void setHabit(String habit);

    /**
     * Donne la figurine finie.
     *
     * @return La figurine builder.
     */
    public Figurine getFigurine();
}
