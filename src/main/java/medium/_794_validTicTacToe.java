package medium;

/**
 * @author: kanedai
 * @date: 2026/10/14
 * 给你一个字符串数组 board 表示井字游戏的棋盘。当且仅当在井字游戏过程中，棋盘有可能达到 board 所显示的状态时，才返回 true 。
 * <p>
 * 井字游戏的棋盘是一个 3 x 3 数组，由字符 ' '，'X' 和 'O' 组成。字符 ' ' 代表一个空位。
 * <p>
 * 以下是井字游戏的规则：
 * <p>
 * 玩家轮流将字符放入空位（' '）中。
 * 玩家 1 总是放字符 'X' ，而玩家 2 总是放字符 'O' 。
 * 'X' 和 'O' 只允许放置在空位中，不允许对已放有字符的位置进行填充。
 * 当有 3 个相同（且非空）的字符填充任何行、列或对角线时，游戏结束。
 * 当所有位置非空时，也算为游戏结束。
 * 如果游戏结束，玩家不允许再放置字符。
 */
public class _794_validTicTacToe {

    public boolean validTicTacToe(String[] board) {

        int xCount = 0, oCount = 0;
        for (String line : board) {
            for (char term : line.toCharArray()) {
                if ('X' == term) {
                    xCount++;
                } else if ('O' == term) {
                    oCount++;
                }
            }
        }

        if (xCount != oCount && xCount - oCount != 1) {
            return false;
        }
        if (xCount == oCount && isWin(board, "XXX")) {
            return false;
        }
        if (xCount - oCount == 1 && isWin(board, "OOO")) {
            return false;
        }

        return true;

    }

    private boolean isWin(String[] board, String flag) {
        for (int i = 0; i < board.length; i++) {
            if (flag.equals(String.format("%s%s%s", board[0].charAt(i), board[1].charAt(i), board[2].charAt(i))))
                return true;
            if (flag.equals(board[i])) {
                return true;
            }
        }
        if (flag.equals(String.format("%s%s%s", board[0].charAt(0), board[1].charAt(1), board[2].charAt(2))))
            return true;
        if (flag.equals(String.format("%s%s%s", board[0].charAt(2), board[1].charAt(1), board[2].charAt(0))))
            return true;

        return false;
    }

    public static void main(String[] args) {
        System.out.println(new _794_validTicTacToe().validTicTacToe(new String[]{"XOX", "O O", "XOX"}));
    }
}