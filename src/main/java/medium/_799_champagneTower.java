package medium;

/**
 * @author: kanedai
 * @date: 2026/10/13
 * 我们把玻璃杯摆成金字塔的形状，其中 第一层 有 1 个玻璃杯， 第二层 有 2 个，
 * 依次类推到第 100 层，每个玻璃杯将盛有香槟。
 */
public class _799_champagneTower {
    public double champagneTower(int poured, int query_row, int query_glass) {
        // 流入杯子的总的香槟量
        double[][] dp = new double[100][100];
        dp[0][0] = poured;
        for(int i = 0; i<=query_row; i++) {
            for(int j = 0 ;j <=i; j++) {
                // 溢出分配的分配
                double more = (dp[i][j] - 1.0 ) / 2;
                if(more > 0){
                    dp[i+1][j] += more;
                    dp[i+1][j+1] += more;
                }
            }
        }
        return Math.min(1, dp[query_row][query_glass]);
    }

    public static void main(String[] args) {
        _799_champagneTower solution = new _799_champagneTower();
        System.out.println(solution.champagneTower(1, 1, 1));
        System.out.println(solution.champagneTower(2, 1, 1));
//        System.out.println(solution.champagneTower(100000009, 33, 17));
    }

}