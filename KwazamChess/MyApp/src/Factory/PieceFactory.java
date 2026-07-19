package Factory;

import Model.PieceType;
import Controller.*;
import Model.Piece;

public abstract class PieceFactory {

    static Piece get_piece_model(PieceType type) {
        Piece ret = new Piece();
        ret.setPieceType(type);
        return ret;
    }

    public static PieceController get_piece_controller(PieceType type, int index) {
        Piece model = get_piece_model(type);
        PieceController controller;

        switch (type) {
            case RAM:
                controller = new RamController(model);
                break;
            case BIZ:
                controller = new BizController(model);
                break;
            case TOR:
                controller = new TorController(model);
                break;
            case XOR:
                controller = new XorController(model);
                break;
            case SAU:
                controller = new SauController(model);
                break;
            default:
                // Handle the case where an unsupported piece type is provided.
                throw new IllegalArgumentException("Unsupported piece type: " + type);
        }

        // Set the player index
        controller.get_model().setPlayerIndex(index);
        return controller;
    }

    public static PieceController get_ram_controller() {
        PieceType type = PieceType.RAM;
        Piece model = get_piece_model(type);
        return new RamController(model);
    }

    public static PieceController get_biz_controller() {
        PieceType type = PieceType.BIZ;
        Piece model = get_piece_model(type);
        return new BizController(model);
    }

    public static PieceController get_tor_controller() {
        PieceType type = PieceType.TOR;
        Piece model = get_piece_model(type);
        return new TorController(model);
    }

    public static PieceController get_xor_controller() {
        PieceType type = PieceType.XOR;
        Piece model = get_piece_model(type);
        return new XorController(model);
    }

    public static PieceController get_sau_controller() {
        PieceType type = PieceType.SAU;
        Piece model = get_piece_model(type);
        return new SauController(model);
    }

    public static PieceController get_ram_controller(int index) {
        PieceController ret = get_ram_controller();
        ret.get_model().setPlayerIndex(index);
        return ret;
    }

    public static PieceController get_biz_controller(int index) {
        PieceController ret = get_biz_controller();
        ret.get_model().setPlayerIndex(index);
        return ret;
    }

    public static PieceController get_tor_controller(int index) {
        PieceController ret = get_tor_controller();
        ret.get_model().setPlayerIndex(index);
        return ret;
    }

    public static PieceController get_xor_controller(int index) {
        PieceController ret = get_xor_controller();
        ret.get_model().setPlayerIndex(index);
        return ret;
    }

    public static PieceController get_sau_controller(int index) {
        PieceController ret = get_sau_controller();
        ret.get_model().setPlayerIndex(index);
        return ret;
    }
}