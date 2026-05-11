// Approach : Frequency Count

class Solution{

    public boolean isAnagram(String first, String second){

        if(first.length() != second.length()){
            return false;
        }

        int[] count = new int[26];

        for(int i = 0; i < first.length(); i++){

            count[first.charAt(i) - 'a']++;
            count[second.charAt(i) - 'a']--;
        }

        for(int num : count){

            if(num != 0){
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