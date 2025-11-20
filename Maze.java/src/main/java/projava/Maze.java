package projava;

import java.io.IOException;

public class Maze {
    public static void main(String[] args) throws IOException {
        record Position(int x, int y) {
        }
        int[][] map = {
                {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
                {1, 0, 1, 0, 0, 0, 1, 1, 0, 0, 0, 1},
                {1, 0, 0, 0, 1, 1, 1, 0, 0, 1, 0, 1},
                {1, 0, 1, 0, 0, 0, 1, 1, 0, 0, 1, 1},
                {1, 0, 1, 0, 1, 0, 0, 1, 1, 0, 1, 1},
                {1, 0, 1, 0, 0, 1, 0, 1, 0, 0, 1, 1},
                {1, 1, 0, 1, 0, 1, 0, 0, 0, 1, 0, 1},
                {1, 0, 0, 0, 0, 1, 0, 1, 0, 0, 0, 1},
                {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}
        };
        var current = new Position(10, 1);
        var icon = true;
        var goal = new Position(1, 7);
        int ch = 0;
        for (; ; ) {
            // 迷路の表示
            for (int y = current.y() - 2; y <= current.y() + 2; y++) {
                for (int x = current.x() - 2; x <= current.x() + 2; x++) {
                    if (x >= 0 && x <= 11 && y >= 0 && y <= 8) {
                        if (x == current.x() && y == current.y()) {
                            if (icon) {
                                System.out.print("o ");
                                icon = false;
                            } else {
                                System.out.print("〇");
                                icon = true;
                            }
                            ;
                        } else if (x == goal.x() && y == goal.y()) {
                            System.out.print("G ");
                        } else if (map[y][x] == 1) {
                            System.out.print("* ");
                        } else {
                            System.out.print(". ");
                        }
                    }
                }
                System.out.println();
            }

            // ゴール判定
            if (current.equals(goal)) {
                System.out.println("GOAL!!!");
                break;
            }

            // キー入力処理
            ch = System.in.read();
            if (ch == 119 || ch == 97 || ch == 115 || ch == 100) {
                // 押された方向の座標を得る
                var next = switch (ch) {
                    case 'w' -> new Position(current.x(), current.y() - 1);
                    case 'a' -> new Position(current.x() - 1, current.y());
                    case 's' -> new Position(current.x(), current.y() + 1);
                    case 'd' -> new Position(current.x() + 1, current.y());
                    default -> new Position(current.x(), current.y());
                };
                // 押された方向が通路なら進む
                if (map[next.y()][next.x()] == 0) {
                    current = next;
                }
                //練習8の内容をどうにかする,System.in.*について調べる
                // Enterキーの入力を捨てる
                System.in.read();
                ch = 0;
            }
        }
    }
}
