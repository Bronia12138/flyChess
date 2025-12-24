// Player.java
package com.company;

import java.util.ArrayList;
import java.util.List;

public class Player {
    private String name;
    private List<ChessPiece> pieces;

    public Player(String name) {
        this.name = name;
        this.pieces = new ArrayList<>();
        // 每个玩家有2个棋子（简化）
        pieces.add(new ChessPiece(name + "的红棋"));
        pieces.add(new ChessPiece(name + "的蓝棋"));
    }

    public String getName() {
        return name;
    }

    public List<ChessPiece> getPieces() {
        return pieces;
    }

    // 检查是否所有棋子都已完成
    public boolean hasWon() {
        for (ChessPiece piece : pieces) {
            if (!piece.isFinished()) {
                return false;
            }
        }
        return true;
    }

    // 检查是否有棋子可以移动
    public boolean hasMovablePiece(int diceValue) {
        for (ChessPiece piece : pieces) {
            if (!piece.hasStarted() && diceValue == 6) {
                return true; // 可以起飞
            }
            if (piece.hasStarted() && !piece.isFinished()) {
                return true; // 可以移动
            }
        }
        return false;
    }
}
