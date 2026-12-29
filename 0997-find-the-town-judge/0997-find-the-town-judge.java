class Solution {
    public int findJudge(int n, int[][] trust) {
        if (trust.length == 0 && n == 1)  return 1;
        int[] c = new int[n + 1];
        for (int[] p : trust) {
            c[p[0]]--;
            c[p[1]]++;
        }

        for (int p = 0; p < c.length; p++) {
            if (c[p] == n - 1) return p;
        }
        return -1;
    }
}