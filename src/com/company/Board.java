// Board.java
package com.company;

import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Board {
    private List<Player> players;
    private int currentPlayerIndex;
    private Scanner scanner;
    private boolean gameOver;

    public Board(List<Player> players) {
        this.players = players;
        this.currentPlayerIndex = 0;
        this.scanner = new Scanner(System.in);
        this.gameOver = false;
    }

    public void play() {
        System.out.println("飞行棋游戏开始！🎮🎮\n");

        while (!gameOver) {
            Player currentPlayer = players.get(currentPlayerIndex);

            System.out.println("=== " + currentPlayer.getName() + "的回合 ===");
            System.out.println("按回车键掷骰子...");
            scanner.nextLine(); // 等待用户按回车

            int diceValue = rollDice();
            System.out.println(currentPlayer.getName() + "掷出了: " + diceValue);

            // 显示当前玩家棋子状态
            displayPlayerPieces(currentPlayer);

            if (!currentPlayer.hasMovablePiece(diceValue)) {
                System.out.println("没有可以移动的棋子，跳过回合！");
                nextPlayer();
                continue;
            }

            // 让玩家选择移动哪个棋子
            ChessPiece selectedPiece = selectPiece(currentPlayer, diceValue);

            if (selectedPiece != null) {
                // 如果是起飞
                if (!selectedPiece.hasStarted()) {
                    selectedPiece.tryStart(diceValue);
                    System.out.println(selectedPiece.getName() + "成功起飞！");
                } else {
                    // 正常移动
                    int oldPosition = selectedPiece.getPosition();
                    selectedPiece.move(diceValue);
                    System.out.println(selectedPiece.getName() + "从位置 " + oldPosition +
                            " 移动到位置 " + selectedPiece.getPosition());

                    // 检查是否撞到其他玩家的棋子
                    checkCollision(selectedPiece, currentPlayer);

                    // 检查是否到达终点
                    if (selectedPiece.isFinished()) {
                        System.out.println("🎯 " + selectedPiece.getName() + "到达终点！");
                    }
                }

                // 如果掷出6点，可以再掷一次
                if (diceValue == 6) {
                    System.out.println(" 掷出6点！再掷一次！");
                    continue; // 不切换玩家，继续当前玩家回合
                }
            }

            // 检查胜利
            if (currentPlayer.hasWon()) {
                System.out.println("\n"+ currentPlayer.getName() + "赢得了游戏！");
                gameOver = true;
                break;
            }

            // 切换到下一个玩家
            nextPlayer();
            System.out.println(); // 空行分隔回合
        }

        scanner.close();
    }

    private int rollDice() {
        Random rand = new Random();
        return rand.nextInt(6) + 1;
    }

    private ChessPiece selectPiece(Player player, int diceValue) {
        List<ChessPiece> pieces = player.getPieces();

        // 显示可移动的棋子选项
        System.out.println("\n请选择要移动的棋子:");
        int optionCount = 0;

        for (int i = 0; i < pieces.size(); i++) {
            ChessPiece piece = pieces.get(i);

            if (piece.isFinished()) {
                System.out.println((i+1) + ". " + piece.getName() + " - 已完成 ");
            } else if (!piece.hasStarted() && diceValue == 6) {
                System.out.println((i+1) + ". " + piece.getName() + " - 可以起飞 ️");
                optionCount++;
            } else if (piece.hasStarted() && !piece.isFinished()) {
                System.out.println((i+1) + ". " + piece.getName() + " - 位置: " + piece.getPosition());
                optionCount++;
            }
        }

        if (optionCount == 0) {
            return null;
        }

        System.out.print("请输入选择 (1-" + pieces.size() + "): ");

        try {
            int choice = Integer.parseInt(scanner.nextLine()) - 1;

            if (choice >= 0 && choice < pieces.size()) {
                ChessPiece selected = pieces.get(choice);

                // 检查选择的棋子是否可以移动
                if (!selected.isFinished()) {
                    if (!selected.hasStarted() && diceValue == 6) {
                        return selected; // 可以起飞
                    }
                    if (selected.hasStarted() && !selected.isFinished()) {
                        return selected; // 可以移动
                    }
                }
            }
        } catch (NumberFormatException e) {
            // 输入不是数字
        }

        System.out.println("无效选择，将移动第一个可移动的棋子");

        // 默认选择第一个可移动的棋子
        for (ChessPiece piece : pieces) {
            if (!piece.isFinished()) {
                if (!piece.hasStarted() && diceValue == 6) {
                    return piece;
                }
                if (piece.hasStarted() && !piece.isFinished()) {
                    return piece;
                }
            }
        }

        return null;
    }

    private void checkCollision(ChessPiece movedPiece, Player owner) {
        if (!movedPiece.hasStarted() || movedPiece.isFinished()) {
            return;
        }

        int currentPosition = movedPiece.getPosition();

        // 检查其他玩家的棋子是否在相同位置
        for (Player player : players) {
            if (player == owner) continue;

            for (ChessPiece otherPiece : player.getPieces()) {
                if (otherPiece.hasStarted() && !otherPiece.isFinished() &&
                        otherPiece.getPosition() == currentPosition) {

                    System.out.println(" 撞到了 " + otherPiece.getName() + "!");
                    otherPiece.returnToStart();
                }
            }
        }
    }

    private void displayPlayerPieces(Player player) {
        System.out.println("棋子状态:");
        for (ChessPiece piece : player.getPieces()) {
            if (piece.isFinished()) {
                System.out.println("  " + piece.getName() + ": 已完成 ✅");
            } else if (piece.hasStarted()) {
                System.out.println("  " + piece.getName() + ": 位置 " + piece.getPosition());
            } else {
                System.out.println("  " + piece.getName() + ": 等待起飞 ️");
            }
        }
    }

    private void nextPlayer() {
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    }
}
