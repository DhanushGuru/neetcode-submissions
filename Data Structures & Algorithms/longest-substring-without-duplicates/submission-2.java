class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l = 0; 
        int maxCount = 0;
        HashMap<Character, Integer> map = new HashMap<>();

        for(int r = 0; r < s.length(); r++){
            if(map.containsKey(s.charAt(r))){
                l = Math.max(map.get(s.charAt(r)) + 1, l);               
            }
            map.put(s.charAt(r), r);        
            maxCount = Math.max(maxCount, r - l + 1);
        }
        return maxCount;
    }
}
