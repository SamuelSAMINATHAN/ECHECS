/**
 * Classe mère abstraite représentant une Pièce du jeu d'échecs.
 * Elle définit les attributs communs (position, couleur) et les méthodes abstraites.
 * Elle inclut des méthodes utilitaires pour la conversion des coordonnées.
 */
public abstract class Piece {
    // Attributs communs à toutes les pièces
    protected Position position;
    protected int color; // 0 pour Blanc, 1 pour Noir

    /**
     * Constructeur de la classe Piece.
     */
    public Piece(Position position, int color) {
        this.position = position;
        this.color = color;
    }

    // --- Méthodes de Conversion des Coordonnées ---

    /**
     * Convertit la colonne de l'échiquier ('a'-'h') en coordonnée de matrice (0-7).
     * Ex: 'a' -> 0, 'h' -> 7.
     */
    protected int columnToMatrix(char col) {
        return col - 'a';
    }

    /**
     * Convertit la rangée de l'échiquier (1-8) en coordonnée de matrice (7-0).
     * L'échiquier est représenté par une matrice où l'index 0 est la rangée 8.
     * Ex: 1 -> 7, 8 -> 0.
     */
    protected int rowToMatrix(int row) {
        return 8 - row;
    }

    /**
     * Retourne l'index de rangée (ligne) de la pièce dans la matrice (0-7).
     */
    protected int getMatrixRow() {
        return rowToMatrix(this.position.getRow());
    }

    /**
     * Retourne l'index de colonne de la pièce dans la matrice (0-7).
     */
    protected int getMatrixCol() {
        return columnToMatrix(this.position.getColumn());
    }

    // --- Getters et Setters ---

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position newPosition) {
        this.position = newPosition;
    }

    public int getColor() {
        return color;
    }

    // --- Méthodes Abstraites ---

    /**
     * Vérifie si le déplacement vers la nouvelle position est valide selon les règles de la pièce.
     * @param newPosition La position cible.
     * @param board L'état actuel de l'échiquier (nécessaire pour vérifier les obstacles ou les prises).
     * @return true si le coup est valide, false sinon.
     */
    public abstract boolean isValidMove(Position newPosition, Cell[][] board);

    /**
     * Renvoie le caractère identifiant unique de la pièce (en majuscule/minuscule pour la couleur).
     * @return Le caractère identifiant sous forme de chaîne.
     */
    @Override
    public abstract String toString();
}