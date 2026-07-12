package test.leetcode.param;

public class RottingOranges {
}
/*
Every minute, any fresh orange that is 4-directionally adjacent to a rotten orange becomes rotten.

Return the minimum number of minutes that must elapse until no cell has a fresh orange. If this is impossible, return -1.
* Input: grid = [[2,1,1],[1,1,0],[0,1,1]]
Output: 4

1.  // Step 1: Initialize the queue with all rotten oranges and count fresh ones
2. // If there are no fresh oranges to begin with, 0 minutes are needed
3. // Direction vectors for moving Up, Down, Left, Right
4. // Begin Multi-source BFS
5. // Process all rotten oranges at the current minute level
6. // Check all 4 neighboring directions
7. // If the neighbor is within bounds and is a fresh orange
8. // Add to queue for next minute
9. // Decrease fresh count
10. // Only increment time if this round of rotting actually infected new oranges
11. // If fresh oranges remain, it's impossible to rot them all
* */