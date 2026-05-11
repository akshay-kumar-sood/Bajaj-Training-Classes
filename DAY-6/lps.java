// Approach : Expand Around Center

class Solution{

    public String longestPalindrome(String str){

        String ans = "";

        for(int i = 0; i < str.length(); i++){

            String odd = expand(str, i, i);
            String even = expand(str, i, i + 1);

            if(odd.length() > ans.length()){
                ans = odd;
            }

            if(even.length() > ans.length()){
                ans = even;
            }
        }

        return ans;
    }

    String expand(String str, int left, int right){

        while(left >= 0 &&
              right < str.length() &&
              str.charAt(left) == str.charAt(right)){

            left--;
            right++;
        }

        return str.substring(left + 1, right);
    }
}

/*
Time Complexity : O(n²)
Space Complexity : O(1)
*/