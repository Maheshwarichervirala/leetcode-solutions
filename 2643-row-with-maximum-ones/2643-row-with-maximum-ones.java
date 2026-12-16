class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {

        int max = 0;
        int index = 0;
        for (int i = 0; i < mat.length; i++) {
            int ones = 0;

            for (int j = 0; j < mat[i].length; j++) {
                ones += mat[i][j];
            }
            if (ones > max) {
                max = ones;
                index = i;
            }
        }
        return new int[]{index, max};
    }
}