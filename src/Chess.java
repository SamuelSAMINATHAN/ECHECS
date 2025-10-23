import java.util.Scanner;

/**
 * Classe gérant une partie d'échecs entre deux joueurs.
 */
public class Chess {
    private Cell[][] board; // Le plateau 8x8
    private Player[] players; // Les deux joueurs
    private Player currentPlayer; // Le joueur dont c'est le tour
    private Scanner scanner = new Scanner(System.in);

    /**
     * Le constructeur de Chess.
     */
    public Chess() {
        // Le plateau sera initialisé dans initialiseBoard()
    }

    // --- Logique principale du jeu ---

    /**
     * Démarre et gère la boucle principale du jeu. (Voir Listing 1 du TP)
     */
    public void play() {
        System.out.println("--- JEU D'ÉCHECS DÉMARRÉ ---");

        while (true) {
            createPlayers();
            initialiseBoard();

            while (!isCheckMate()) {
                printBoard();

                String move;
                do {
                    move = askMove();
                    // Ajout d'une option de sortie pour faciliter les tests
                    if (move.equalsIgnoreCase("QUIT")) {
                        return;
                    }
                    if (!isValidMove(move)) {
                        System.out.println("Coup invalide. Veuillez réessayer.");
                    }
                } while (!isValidMove(move));

                updateBoard(move);
                switchPlayer();
            }
            // Sortie de la boucle si échec et mat
            System.out.println("Échec et mat ! Le joueur " + currentPlayer.getName() + " a perdu.");
            // On pourrait ajouter une option pour rejouer ici.
            break;
        }
    }

    // --- Méthodes privées d'initialisation ---

    /**
     * Demande aux joueurs de saisir leur nom et initialise les objets Player.
     */
    private void createPlayers() {
        players = new Player[2];
        System.out.print("Entrez le nom du Joueur BLANC: ");
        String nameWhite = scanner.nextLine();
        players[0] = new Player(nameWhite, 0); // 0 pour Blanc

        System.out.print("Entrez le nom du Joueur NOIR: ");
        String nameBlack = scanner.nextLine();
        players[1] = new Player(nameBlack, 1); // 1 pour Noir

        currentPlayer = players[0]; // Commence toujours par les Blancs
        System.out.println("Partie initialisée : " + players[0].getName() + " (Blanc) contre " + players[1].getName() + " (Noir).");
    }

    /**
     * Initialise l'échiquier (board) et place les 32 pièces à leur position initiale.
     */
    private void initialiseBoard() {
        board = new Cell[8][8];

        // 1. Création des 64 cellules et de leurs positions (a1 à h8)
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                // Conversion index (0-7) en coordonnées échecs (a-h, 1-8)
                char col = (char) ('a' + c);
                int row = 8 - r;
                board[r][c] = new Cell(new Position(col, row));
            }
        }

        // 2. Placement des pièces (logique simplifiée pour éviter un code trop long)
        // Ligne des Pions (rangées 2 et 7)
        for (int c = 0; c < 8; c++) {
            char col = (char) ('a' + c);

            // Pions Blancs (rangée 2, index matrice 6)
            Pawn pawnWhite = new Pawn(new Position(col, 2), 0);
            board[6][c].setPiece(pawnWhite);

            // Pions Noirs (rangée 7, index matrice 1)
            Pawn pawnBlack = new Pawn(new Position(col, 7), 1);
            board[1][c].setPiece(pawnBlack);
        }

        // Ligne des pièces majeures/mineures (rangées 1 et 8)
        String piecesOrder = "RNBQKBNR";
        for (int c = 0; c < 8; c++) {
            char col = (char) ('a' + c);
            char pieceType = piecesOrder.charAt(c);

            // Blancs (rangée 1, index matrice 7)
            Piece pieceWhite = createPiece(pieceType, new Position(col, 1), 0);
            board[7][c].setPiece(pieceWhite);

            // Noirs (rangée 8, index matrice 0)
            Piece pieceBlack = createPiece(pieceType, new Position(col, 8), 1);
            board[0][c].setPiece(pieceBlack);
        }

        System.out.println("Le plateau est initialisé.");
    }

    // Méthode utilitaire pour simplifier initialiseBoard()
    private Piece createPiece(char type, Position pos, int color) {
        switch (type) {
            case 'R': return new Rook(pos, color);
            case 'N': return new Knight(pos, color);
            case 'B': return new Bishop(pos, color);
            case 'Q': return new Queen(pos, color);
            case 'K': return new King(pos, color);
            default: return null;
        }
    }

    // --- Méthodes d'affichage et de contrôle ---

    /**
     * Affiche l'état actuel de l'échiquier.
     */
    private void printBoard() {
        System.out.println("\n-----------------------------------------");
        System.out.println("  a   b   c   d   e   f   g   h");
        System.out.println("-----------------------------------------");
        for (int r = 0; r < 8; r++) {
            System.out.print((8 - r) + " |"); // Numéro de ligne
            for (int c = 0; c < 8; c++) {
                System.out.print(board[r][c].toString() + "|");
            }
            System.out.println(" " + (8 - r));
            System.out.println("-----------------------------------------");
        }
        System.out.println("  a   b   c   d   e   f   g   h");
        System.out.println("Au tour de " + currentPlayer.getName() + " (" + ((currentPlayer.getColor() == 0) ? "Blanc" : "Noir") + ")");
    }

    /**
     * Demande au joueur en cours de saisir son prochain coup (ex: "e2e4").
     */
    private String askMove() {
        System.out.print("Saisir le coup (Ex: e2e4 ou QUIT): ");
        return scanner.nextLine().trim();
    }

    /**
     * Détermine si un joueur est échec et mat.
     * (Déclaration sans implémentation complète comme spécifié par le TP).
     */
    private boolean isCheckMate() {
        // Code complexe non implémenté.
        return false;
    }

    /**
     * Vérifie si la chaîne de coup est syntaxiquement et sémantiquement valide.
     * Appelle Piece.isValidMove() (Méthode isValidMove du TP).
     * (Simplifié : vérifie le format et appelle la méthode de la pièce).
     */
    private boolean isValidMove(String move) {
        // Vérification de la syntaxe minimale (ex: "e2e4" -> 4 caractères de position)
        if (move.length() != 4) {
            return false;
        }

        // Séparation de la position de départ et d'arrivée
        String startPosStr = move.substring(0, 2);
        String endPosStr = move.substring(2, 4);

        // Simple validation de format (ex: 'a' à 'h', '1' à '8')
        char startCol = startPosStr.charAt(0);
        int startRow = Character.getNumericValue(startPosStr.charAt(1));

        char endCol = endPosStr.charAt(0);
        int endRow = Character.getNumericValue(endPosStr.charAt(1));

        if (startCol < 'a' || startCol > 'h' || startRow < 1 || startRow > 8 ||
                endCol < 'a' || endCol > 'h' || endRow < 1 || endRow > 8) {
            return false;
        }

        // Conversion en coordonnées de matrice pour l'accès au plateau
        int startR = 8 - startRow;
        int startC = startCol - 'a';

        Cell startCell = board[startR][startC];

        // Vérifie si la cellule de départ est vide
        if (startCell.isEmpty()) {
            System.out.println("Case de départ vide.");
            return false;
        }

        // Vérifie si la pièce appartient au joueur actuel
        if (startCell.getPiece().getColor() != currentPlayer.getColor()) {
            System.out.println("Cette pièce ne vous appartient pas.");
            return false;
        }

        // Création des objets Position pour l'appel de isValidMove de la pièce
        Position newPosition = new Position(endCol, endRow);

        // Appel de la méthode polymorphique de la pièce
        return startCell.getPiece().isValidMove(newPosition, board);
    }

    /**
     * Met à jour l'échiquier suite au déplacement d'une pièce.
     * (Simulé : on déplace la pièce sans vérification détaillée du coup).
     */
    private void updateBoard(String move) {
        // Parsing des positions (réutilisé de isValidMove)
        String startPosStr = move.substring(0, 2);
        String endPosStr = move.substring(2, 4);

        char startCol = startPosStr.charAt(0);
        int startRow = Character.getNumericValue(startPosStr.charAt(1));
        char endCol = endPosStr.charAt(0);
        int endRow = Character.getNumericValue(endPosStr.charAt(1));

        int startR = 8 - startRow;
        int startC = startCol - 'a';
        int endR = 8 - endRow;
        int endC = endCol - 'a';

        Cell startCell = board[startR][startC];
        Cell endCell = board[endR][endC];
        Piece pieceToMove = startCell.getPiece();

        // 1. Déplacer la pièce vers la case d'arrivée
        endCell.setPiece(pieceToMove);
        pieceToMove.setPosition(endCell.getPosition());

        // 2. Vider la case de départ
        startCell.setPiece(null);

        System.out.println("Coup effectué: " + move + " par " + currentPlayer.getName());
    }

    /**
     * Change le joueur en cours.
     */
    private void switchPlayer() {
        currentPlayer = (currentPlayer == players[0]) ? players[1] : players[0];
    }
}