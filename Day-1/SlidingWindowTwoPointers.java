// Approach : Sliding Window + HashMap

import java.util.*;

class Solution{

    public int longestSubstring(String str, int k){

        int left = 0;
        int ans = 0;

        HashMap<Character,Integer> map = new HashMap<>();

        for(int right = 0; right < str.length(); right++){

            char ch = str.charAt(right);

            map.put(ch, map.getOrDefault(ch, 0) + 1);

            while(map.size() > k){

                char remove = str.charAt(left);

                map.put(remove, map.get(remove) - 1);

                if(map.get(remove) == 0){
                    map.remove(remove);
                }

                left++;
            }

            ans = Math.max(ans, right - left + 1);
        }

        return ans;
    }
}

/*
Time Complexity : O(n)
Space Complexity : O(k)
*/