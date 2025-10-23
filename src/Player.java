/**
 * Classe représentant un joueur d'échecs.
 */
public class Player {
    private String name;
    private int color; // 0 pour Blanc, 1 pour Noir

    /**
     * Constructeur.
     * @param name Le nom du joueur.
     * @param color La couleur des pièces du joueur (0=Blanc, 1=Noir).
     */
    public Player(String name, int color) {
        this.name = name;
        this.color = color;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getColor() {
        return color;
    }

    /**
     * Redéfinition de toString() pour afficher le joueur.
     */
    @Override
    public String toString() {
        String couleur = (color == 0) ? "Blanc" : "Noir";
        return "Joueur: " + name + " (" + couleur + ")";
    }
}