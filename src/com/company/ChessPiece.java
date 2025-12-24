// ChessPiece.java
package com.company;

class ChessPiece {
    private String name;
    private int position;
    private boolean hasStarted; // 是否已经起飞

    public ChessPiece(String name) {
        this.name = name;
        this.position = -1; // -1表示还未起飞
        this.hasStarted = false;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public boolean hasStarted() {
        return hasStarted;
    }

    // 起飞：只有当骰子是6时才能起飞
    public boolean tryStart(int diceValue) {
        if (!hasStarted && diceValue == 6) {
            position = 0; // 起飞到起点
            hasStarted = true;
            return true;
        }
        return false;
    }

    public void move(int steps) {
        if (hasStarted && position >= 0) {
            position += steps;
            if (position > 20) { // 如果超过终点要倒退
                int overshoot = position - 20;
                position = 20 - overshoot;
                System.out.println(name + "超过终点，倒退到位置 " + position);
            }
        }
    }

    public void returnToStart() {
        if (hasStarted) {
            position = 0; // 被撞回起点
            System.out.println(name + "被撞回起点！");
        }
    }

    public boolean isFinished() {
        return position == 20; // 正好到达20为终点
    }
}
