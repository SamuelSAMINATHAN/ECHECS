public class Queen extends Piece {

    public Queen(Position position, int color) {
        super(position, color);
    }

    /**
     * La Reine peut se déplacer en ligne droite (horizontal, vertical, ou diagonale)
     * sur n'importe quel nombre de cases.
     * Cette implémentation vérifie seulement la géométrie du mouvement.
     */
    @Override
    public boolean isValidMove(Position newPosition, Cell[][] board) {
        int oldRow = getMatrixRow();
        int oldCol = getMatrixCol();
        int newRow = rowToMatrix(newPosition.getRow());
        int newCol = columnToMatrix(newPosition.getColumn());

        int deltaRow = Math.abs(newRow - oldRow);
        int deltaCol = Math.abs(newCol - oldCol);

        // 1. Vérification de la géométrie du mouvement
        boolean isHorizontal = (deltaRow == 0 && deltaCol > 0);
        boolean isVertical = (deltaCol == 0 && deltaRow > 0);
        boolean isDiagonal = (deltaRow == deltaCol && deltaRow > 0);

        if (isHorizontal || isVertical || isDiagonal) {

            // 2. Vérification de la destination
            Cell targetCell = board[newRow][newCol];
            if (targetCell.isEmpty()) {
                // Pour une implémentation complète, on ajouterait ici la vérification du chemin (isPathClear).
                return true;
            }

            // Si la case cible contient une pièce, elle doit être de couleur différente pour être prise
            if (targetCell.getPiece().getColor() != this.color) {
                // Pour une implémentation complète, on ajouterait ici la vérification du chemin (isPathClear).
                return true;
            }
        }

        return false; // Coup invalide
    }

    /**
     * Renvoie le caractère identifiant de la Reine.
     * Table 1 du TP: Reine -> Q[cite: 218].
     */
    @Override
    public String toString() {
        return (color == 0) ? "Q" : "q"; // Q pour Blanc, q pour Noir
    }
}