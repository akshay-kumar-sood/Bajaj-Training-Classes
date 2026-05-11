// Approach : Sliding Window

class Solution{

    public boolean checkInclusion(String s1, String s2){

        if(s1.length() > s2.length()){
            return false;
        }

        int[] first = new int[26];
        int[] second = new int[26];

        for(int i = 0; i < s1.length(); i++){

            first[s1.charAt(i) - 'a']++;
            second[s2.charAt(i) - 'a']++;
        }

        if(match(first, second)){
            return true;
        }

        for(int i = s1.length(); i < s2.length(); i++){

            second[s2.charAt(i) - 'a']++;
            second[s2.charAt(i - s1.length()) - 'a']--;

            if(match(first, second)){
                return true;
            }
        }

        return false;
    }

    boolean match(int[] first, int[] second){

        for(int i = 0; i < 26; i++){

            if(first[i] != second[i]){
                return false;
            }
        }

        return true;
    }
}

/*
Time Complexity : O(n)
Space Complexity : O(1)
*/