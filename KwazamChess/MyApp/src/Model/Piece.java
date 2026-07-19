package Model;

// Abstract class representing a generic chess piece.
public class Piece {
    // Player index representing the owner of the piece.
    private int playerIndex;
    // Type of the chess piece.
    private PieceType pieceType;
    // Checks if piece is rotated on board.
    private Boolean is_rotated = false;
    // Coordinates of the piece on the board.
    private int x; // x-coordinate
    private int y; // y-coordinate

    // Retrieves the player index of the piece.
    public int getPlayerIndex() {
        return playerIndex;
    }

    // Retrieves the type of the piece.
    public PieceType getPieceType() {
        return pieceType;
    }

    // Retrieves the rotation status of the piece.
    public Boolean getRotated() {
        return is_rotated;
    }

    // Retrieves the x-coordinate of the piece.
    public int getX() {
        return x;
    }

    // Retrieves the y-coordinate of the piece.
    public int getY() {
        return y;
    }

    // Sets the player index of the piece.
    public void setPlayerIndex(int playerIndex) {
        this.playerIndex = playerIndex;
    }

    // Sets the piece type of the piece.
    public void setPieceType(PieceType pieceType) {
        this.pieceType = pieceType;
    }

    // Sets the rotation status of the piece.
    public void setRotated(Boolean is_rotated) {
        this.is_rotated = is_rotated;
    }

    // Sets the x-coordinate of the piece.
    public void setX(int x) {
        this.x = x;
    }

    // Sets the y-coordinate of the piece.
    public void setY(int y) {
        this.y = y;
    }
}