/**
 * Classe représentant une Cellule (case) de l'échiquier.
 */
public class Cell {
    private final Position position; // Position de la cellule, déclarée comme final. [cite: 221]
    private boolean isEmpty;          // true si la cellule est vide, false sinon. [cite: 222]
    private Piece piece;              // L'attribut qui spécifie quelle pièce se trouve sur cette cellule. [cite: 223]

    /**
     * Constructeur.
     * @param position La position de la case sur l'échiquier.
     */
    public Cell(Position position) {
        this.position = position;
        this.piece = null; // Initialement vide
        this.isEmpty = true;
    }

    // Getters
    public Position getPosition() {
        return position;
    }

    public boolean isEmpty() {
        return isEmpty;
    }

    public Piece getPiece() {
        return piece;
    }

    // Setter pour placer ou retirer une pièce
    public void setPiece(Piece piece) {
        this.piece = piece;
        // Met à jour le booléen isEmpty : la case est vide si la pièce est null
        this.isEmpty = (piece == null);
    }

    /**
     * Redéfinition de toString() pour l'affichage du plateau.
     * Affiche le caractère de la pièce ou un indicateur de case vide.
     */
    @Override
    public String toString() {
        // Utilise la méthode toString() de la pièce (qui retourne le caractère K, Q, etc.)
        return isEmpty ? " . " : " " + piece.toString() + " ";
    }
}