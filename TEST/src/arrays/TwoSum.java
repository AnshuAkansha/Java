package arrays;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static int[] twoSum(int[] arr, int target)
    {
        Map<Integer, Integer> map = new HashMap<>();
        int[] res = new int[2];
        for(int i=0; i<arr.length; i++)
        {
            int diff = target-arr[i];
            if(map.containsKey(diff))
            {
                res[0]=arr[i];
                res[1]=diff;
            }
            else {
                map.put(arr[i],i);
            }

        }

        return res;
    }
    public static void main(String[] args)
    {
        int[] arr = {2,7,11,15};
        int target=9;
        int[] res = twoSum(arr,target);
        System.out.println("res---"+res);
    }
}
/*
* Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.
* Input: nums = [2,7,11,15], target = 9
* Output: [0,1]
* Explanation: Because nums[0] + nums[1] == 9, we return [0, 1].
* 2, diff=target-2=7, map.contains(diff)->true
* */
