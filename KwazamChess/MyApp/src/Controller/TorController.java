package Controller;

import Model.Piece;
import Model.ChessBoard;

public class TorController extends PieceController {
    private int turnCount = 0; // Tracks the number of turns since the last transformation

    public TorController(Piece model) {
        super(model);
    }

    @Override
    public boolean checkValidMove(int start_x, int start_y, int end_x, int end_y) {
        // Check if the destination is within the board boundaries
        if (end_x < 0 || end_x >= ChessBoard.COLS || end_y < 0 || end_y >= ChessBoard.ROWS) {
            return false;
        }

        // Tor can only move orthogonally (horizontally or vertically)
        if (start_x != end_x && start_y != end_y) {
            return false; // Not a valid orthogonal move
        }

        // Check if the path is clear
        if (!isPathClear(start_x, start_y, end_x, end_y)) {
            return false;
        }

        // Increment the turn count
        turnCount++;

        // Check if the Tor should transform into Xor
        if (turnCount >= 7) {
            // transformIntoXor();
        }

        return true;
    }

    /**
     * Checks if the path between (start_x, start_y) and (end_x, end_y) is clear.
     */
    private boolean isPathClear(int start_x, int start_y, int end_x, int end_y) {
        if (start_x == end_x) {
            // Vertical move
            int step = (end_y > start_y) ? 1 : -1;
            for (int y = start_y + step; y != end_y; y += step) {
                if (board.getPiece(start_x, y) != null) {
                    return false; // Path is blocked
                }
            }
        } else {
            // Horizontal move
            int step = (end_x > start_x) ? 1 : -1;
            for (int x = start_x + step; x != end_x; x += step) {
                if (board.getPiece(x, start_y) != null) {
                    return false; // Path is blocked
                }
            }
        }

        return true; // Path is clear
    }

   
   
}