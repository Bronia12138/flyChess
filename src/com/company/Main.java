// Main.java
package com.company;

import java.util.Arrays;

 class Main {
    public static void main(String[] args) {
        System.out.println("欢迎来到飞行棋！\n");
        System.out.println("游戏规则：");
        System.out.println("1. 掷出6点才能起飞");
        System.out.println("2. 两个玩家轮流掷骰子");
        System.out.println("3. 可以选择移动哪个棋子");
        System.out.println("4. 如果撞到对手棋子，对手返回起点");
        System.out.println("5. 正好到达位置20为终点");
        System.out.println("6. 掷出6点可以再掷一次");
        System.out.println("7. 所有棋子都到终点的玩家获胜\n");

        Player player1 = new Player("玩家1");
        Player player2 = new Player("玩家2");

        Board board = new Board(Arrays.asList(player1, player2));
        board.play();
    }
}
