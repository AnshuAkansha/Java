/*
package test.leetcode.param;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class rottenOranges {
    private static int timeToRotOrange(int[][] grid)
    {
        int rows=grid.length;
        int cols=grid[0].length;
        int freshOranges=0;
        Queue<int[]> queue = new LinkedList<>();
        for(int i=0; i<rows; i++)
        {
            for(int j=0; j<rows; j++)
            {
                if(grid[i][j]==2)
                {
                    queue.offer(new int[]{i,j});
                }
                else if(grid[i][j]==1)
                {
                    freshOranges++;
                }
            }
        }
        if(freshOranges==0) return 0;
        int min=0;

        // Direction vectors for moving Up, Down, Left, Right
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        while(!queue.isEmpty())
        {
            int size = queue.size();
            boolean rottedAnyThisMinute = false;
            for(int i=0; i<size; i++)
            {
                int[] currentRotten = queue.poll();
                int r = currentRotten[i];
                int c = currentRotten[i];
                for(int[] dir : directions)
                {
                    int nextR = r+dir;
                    int nextC = c+dir;
                    if(nextR>=0 && nextR<rows && nextC>=0 && nextC<cols && grid[nextR][nextC]==1)
                    {
                        grid[nextR][nextC] = 2;
                        queue.offer(new int[]{nextR, nextC}); // Add to queue for next minute
                        freshOranges--; // Decrease fresh count
                        rottedAnyThisMinute = true;
                    }
                }
            }
            if (rottedAnyThisMinute) {
                min++;
            }
        }
return freshOranges==0 ? min : -1;
    }
    public static void main(String[] args)
    {
        int[][] grid = {
                {2, 1, 1},
                {1, 1, 0},
                {0, 1, 1}
        };
       int time = timeToRotOrange(grid);
    }
}
*/
/*
* Input: grid = [[2,1,1],[1,1,0],[0,1,1]]
Output: 4

* */
