package cstjean.prog4;

import java.util.Dictionary;
import java.util.Hashtable;

/**
 * Classe qui gère l'enregistrement de modèle de figurine.
 */
public class SingletonFigurineCache {
    /**
     * L'instance global de la cache.
     */
    private static SingletonFigurineCache instance = null;
    /**
     * Structure de donnée qui garde des modèles de figurine.
     */
    private final Dictionary<String, Figurine> cache;

    private SingletonFigurineCache() {
        cache = new Hashtable<>();
        // TODO : deux type de figurine
    }

    /**
     * Retourne l'instance de la cache.
     *
     * @return l'instance global de la cache.
     */
    public static SingletonFigurineCache getInstance() {
        if (instance == null) {
            instance = new SingletonFigurineCache();
        }
        return instance;
    }

    /**
     * Donne un instance de la figurine associée au nom.
     *
     * @param nom Le nom de la figurine recherchée.
     * @return La figurine trouvée.
     */
    public Figurine getFigurine(String nom) {
        return cache.get(nom).clone();
    }

    /**
     * Ajoute une figurine à la cache de figurine gloabal.
     *
     * @param nom Le nom de la figurine.
     * @param figurine La figurine à ajouter dans la cache.
     */
    public void addFigurine(String nom, Figurine figurine) {
        System.out.println("Ajout de " + nom + " à la cache[" + cache.size() + "]");
        cache.put(nom, figurine);
    }
}
