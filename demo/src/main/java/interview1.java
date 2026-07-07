import java.util.HashMap;
import java.util.Map;

public class interview1 {

	public static void main(String[] args) {
		String word1 = "Horse";
		String word2 = "Ros";

		int minDistance = getminDistance(word1, word2);
		System.out.println("minimun distance :" +minDistance );
	}

	public static int getminDistance(String word1, String word2) {
		final int m = word1.length();
		final int n = word2.length();
		int[][] dp = new int[m + 1][n + 1];

		// initialize first column
		for (int i = 0; i <= m; i++) {
			dp[i][0] = i;
		}
		// initialize first row
		for (int j = 0; j <= n; j++) {
			dp[j][0] = j;
		}

		// fill the dp table
		for (int i = 1; i <= m; i++) {
			for (int j = 1; j <= n; j++) {
				if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
					dp[i][j] = dp[i - 1][j - 1];
				} else {
					int insert = dp[i][j - 1];
					int delete = dp[i - 1][j];
					int replace = dp[i - 1][j - 1];

					dp[i][j] = 1 + Math.min(insert, Math.min(delete, replace));
				}
			}

		}
		return dp[m][n];

	}

}
