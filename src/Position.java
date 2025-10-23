/**
 * Classe représentant une position sur l'échiquier (ex: 'e', 1).
 */
public class Position {
    private char column; // 'a' à 'h'
    private int row;     // 1 à 8

    /**
     * Constructeur.
     * @param column La colonne (caractère 'a' à 'h').
     * @param row La rangée (entier 1 à 8).
     */
    public Position(char column, int row) {
        this.column = column;
        this.row = row;
    }

    // Getters
    public char getColumn() {
        return column;
    }

    public int getRow() {
        return row;
    }

    // Vous pouvez ajouter ici des méthodes utilitaires comme toMatrixCoords() si besoin.

    /**
     * public String toString() qui retourne la position sous forme de chaîne de caractères (ex: "e1").
     * [cite: 197]
     */
    @Override
    public String toString() {
        return "" + column + row;
    }

    // Utile pour la validation
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Position position = (Position) obj;
        return column == position.column && row == position.row;
    }

    @Override
    public int hashCode() {
        return 31 * column + row;
    }
}