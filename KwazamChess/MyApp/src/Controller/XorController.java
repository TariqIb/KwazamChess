package Controller;

import Model.Piece;
import Model.ChessBoard;

public class XorController extends PieceController {
    private int turnCount = 0; // Tracks the number of turns since the last transformation

    public XorController(Piece model) {
        super(model);
    }

    @Override
    public boolean checkValidMove(int start_x, int start_y, int end_x, int end_y) {
        if (super.checkValidMove(start_x, start_y, end_x, end_y)) {
            // Xor can only move diagonally
            int dx = Math.abs(end_x - start_x);
            int dy = Math.abs(end_y - start_y);
            if (dx != dy) {
                return false; // Not a valid diagonal move
            }

            // Check if the path is clear
            int stepX = (end_x > start_x) ? 1 : -1;
            int stepY = (end_y > start_y) ? 1 : -1;
            int currentX = start_x + stepX;
            int currentY = start_y + stepY;

            while (currentX != end_x && currentY != end_y) {
                Piece piece = board.getPiece(currentX, currentY);
                if (piece != null) {
                    return false; // Path is blocked
                }
                currentX += stepX;
                currentY += stepY;
            }

            // Increment the turn count
            turnCount++;

            // Check if the Xor should transform into Tor
            if (turnCount >= 2) {
                // transformIntoTor();
            }

            return true;
        }

        return false;
    }

  
}