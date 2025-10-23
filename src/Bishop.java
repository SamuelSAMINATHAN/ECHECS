public class Bishop extends Piece {

    public Bishop(Position position, int color) {
        super(position, color);
    }

    /**
     * Le Fou se déplace en diagonale sur n'importe quel nombre de cases.
     * Le mouvement est valide si le changement de ligne est égal au changement de colonne.
     */
    @Override
    public boolean isValidMove(Position newPosition, Cell[][] board) {
        int oldRow = getMatrixRow();
        int oldCol = getMatrixCol();
        int newRow = rowToMatrix(newPosition.getRow());
        int newCol = columnToMatrix(newPosition.getColumn());

        int deltaRow = Math.abs(newRow - oldRow);
        int deltaCol = Math.abs(newCol - oldCol);

        // 1. Vérification de la géométrie du mouvement (doit être diagonale)
        if (deltaRow == deltaCol && deltaRow > 0) {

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
     * Renvoie le caractère identifiant du Fou.
     * Table 1 du TP: Fou -> B[cite: 218].
     */
    @Override
    public String toString() {
        return (color == 0) ? "B" : "b"; // B pour Blanc, b pour Noir
    }
}