package test.leetcode.param;

import java.util.HashMap;
import java.util.Map;

public class isomorphicStrings {
    public static boolean isomorophic(String s, String t)
    {
        if(s.length() != t.length())
        {
            return false;
        }
        Map<Character, Integer> mapS = new HashMap<>();
        Map<Character, Integer> mapT = new HashMap<>();
        for(int i=0; i<s.length(); i++)
        {
            char s1 = s.charAt(i);
            char t1 = t.charAt(i);
            //will check in map if this key exist if not then add and if exist then check its index matches or not
            int idxS = mapS.getOrDefault(s1,0);//index of s1
            int idxT = mapT.getOrDefault(t1,0);//index of t1
            if(idxS != idxT)
            {
               return false;
            }
            mapS.put(s1,i+1);
            mapT.put(t1,i+1);
        }
        return true;
    }
    public static void main(String[] args)
    {
        String s = "egg";
        String t = "add";
        boolean res = isomorophic(s,t);
        System.out.println(res);

    }
}
/*
* class Solution {
    public boolean isIsomorphic(String s, String t) {}
    * }
    *
    * Input: s = "egg", t = "add"

    Output: true
    *
* */