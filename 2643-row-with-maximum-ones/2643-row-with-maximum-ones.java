class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int max=0;
        int index=0;
        for(int i=0;i<mat.length;i++)
        {
            int c=0;
            for(int j=0;j<mat[0].length;j++)
            {
                c+=mat[i][j];
            }
            if(c>max)
            {
                max=c;
                index=i;
            }
        }
        return new int[]{index,max};
    }
}