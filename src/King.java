public class King extends Piece {

    public King(Position position, int color) {
        super(position, color);
    }

    /**
     * Le Roi se déplace d'exactement une case dans n'importe quelle direction.
     * (Le roque est une exception non implémentée ici comme demandé par le TP [cite: 98, 99]).
     */
    @Override
    public boolean isValidMove(Position newPosition, Cell[][] board) {
        int oldRow = getMatrixRow();
        int oldCol = getMatrixCol();
        int newRow = rowToMatrix(newPosition.getRow());
        int newCol = columnToMatrix(newPosition.getColumn());

        int deltaRow = Math.abs(newRow - oldRow);
        int deltaCol = Math.abs(newCol - oldCol);

        // 1. Déplacement de 1 case max
        if (deltaRow <= 1 && deltaCol <= 1) {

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
     * Renvoie le caractère identifiant du Roi.
     * Table 1 du TP: Roi -> K[cite: 218].
     */
    @Override
    public String toString() {
        return (color == 0) ? "K" : "k"; // K pour Blanc, k pour Noir
    }
}