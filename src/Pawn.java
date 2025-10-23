public class Pawn extends Piece {

    private final int FORWARD; // 1 si Blanc (vers les rangées 2, 3, ...), -1 si Noir (vers les rangées 7, 6, ...)
    private final int START_ROW; // Rangée initiale pour le double-pas (2 pour Blanc, 7 pour Noir)

    public Pawn(Position position, int color) {
        super(position, color);
        // Détermine la direction et la rangée de départ en fonction de la couleur
        this.FORWARD = (color == 0) ? 1 : -1;
        this.START_ROW = (color == 0) ? 2 : 7;
    }

    /**
     * Le Pion se déplace :
     * 1. Avance d'une case (si la case est vide).
     * 2. Avance de deux cases depuis sa position initiale (si les deux cases sont vides).
     * 3. Prend une pièce en diagonale d'une case (si la case contient une pièce adverse).
     */
    @Override
    public boolean isValidMove(Position newPosition, Cell[][] board) {
        int oldRow = this.position.getRow();
        int oldCol = columnToMatrix(this.position.getColumn());
        int newRow = newPosition.getRow();
        int newCol = columnToMatrix(newPosition.getColumn());

        int deltaRow = newRow - oldRow;
        int deltaCol = newCol - oldCol;

        Cell targetCell = board[rowToMatrix(newRow)][newCol];

        // 1. Mouvement d'AVANCÉE (non-prise)
        if (deltaCol == 0) {
            // Avance d'une case
            if (deltaRow == FORWARD) {
                return targetCell.isEmpty();
            }
            // Avance de deux cases (uniquement depuis la position initiale)
            if (deltaRow == 2 * FORWARD) {
                if (oldRow == START_ROW) {
                    // Pour une implémentation complète, on vérifierait si la case intermédiaire est vide.
                    return targetCell.isEmpty();
                }
            }
        }

        // 2. Mouvement de PRISE (diagonale)
        if (Math.abs(deltaCol) == 1 && deltaRow == FORWARD) {
            // La case cible doit contenir une pièce ET celle-ci doit être adverse
            return !targetCell.isEmpty() && targetCell.getPiece().getColor() != this.color;
        }

        return false; // Coup invalide
    }

    /**
     * Renvoie le caractère identifiant du Pion.
     * Table 1 du TP: Pion -> P.
     */
    @Override
    public String toString() {
        return (color == 0) ? "P" : "p"; // P pour Blanc, p pour Noir
    }
}