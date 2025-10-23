public class Knight extends Piece {

    public Knight(Position position, int color) {
        super(position, color);
    }

    /**
     * Le Cavalier se déplace en "L" (2 cases dans une direction + 1 case perpendiculaire).
     */
    @Override
    public boolean isValidMove(Position newPosition, Cell[][] board) {
        int oldRow = getMatrixRow();
        int oldCol = getMatrixCol();
        int newRow = rowToMatrix(newPosition.getRow());
        int newCol = columnToMatrix(newPosition.getColumn());

        int deltaRow = Math.abs(newRow - oldRow);
        int deltaCol = Math.abs(newCol - oldCol);

        // 1. Vérification de la géométrie du mouvement (doit être un L)
        // C'est valide si (deltaRow=1 et deltaCol=2) OU (deltaRow=2 et deltaCol=1)
        if ((deltaRow == 1 && deltaCol == 2) || (deltaRow == 2 && deltaCol == 1)) {

            // Le Cavalier saute les pièces, donc pas besoin de vérifier le chemin.

            // 2. Vérification de la destination
            Cell targetCell = board[newRow][newCol];
            if (targetCell.isEmpty()) {
                return true;
            }

            // Si la case cible contient une pièce, elle doit être de couleur différente pour être prise
            if (targetCell.getPiece().getColor() != this.color) {
                return true;
            }
        }

        return false; // Coup invalide
    }

    /**
     * Renvoie le caractère identifiant du Cavalier.
     * Table 1 du TP: Cavalier -> N.
     */
    @Override
    public String toString() {
        return (color == 0) ? "N" : "n"; // N pour Blanc, n pour Noir
    }
}