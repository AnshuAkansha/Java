package test.leetcode.param;

import java.util.Arrays;

public class uniquePaths {
    public static int uniquePathImpl(int m, int n)
    {
        int[][] dp = new int[m][n];
        //0, 1, 2, 3, 4
        //1 -1 -1 -1 -1
        //2 -1 -1 -1 -1
        //3 -1 -1 -1 -1
        for(int[] row : dp)
        {
            Arrays.fill(row,-1);
        }
        return dfs(0,0, m, n, dp);
    }
    public static int dfs(int start, int end, int m, int n, int[][] dp)
    {
        if(start==m-1 || end==n-1)
        {
            return -1;
        }
        if(start>=m || end>=n)
        {
            return 0;
        }
        if(dp[start][end]!=-1)
        {
            return dp[start][end];
        }
        int right = dfs(start+1, end,m, n, dp);
        int down = dfs(start, end+1,m, n, dp);
        return right+down;
    }
    public static void main(String[] args)
    {
        int m=4;
        int n=3;
        int  count =  uniquePathImpl(m, n);
    }
}

/*
The robot can only move either down or right at any point in time.
from top right -> bottom left
 */