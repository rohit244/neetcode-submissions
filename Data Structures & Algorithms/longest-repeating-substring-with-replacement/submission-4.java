class Solution {
    public int characterReplacement(String s, int k) {
        int left = 0;
        int right = 0;
        int maxf = 0;
        int ans = 0;
        Map<Character,Integer> map = new HashMap<>();
        while(right<s.length()){
                    map.put(s.charAt(right),map.getOrDefault(s.charAt(right),0)+1);
                    maxf = Math.max(maxf,map.get(s.charAt(right)));
                    while(right-left+1-maxf>k){
                        map.put(s.charAt(left),map.get(s.charAt(left))-1);
                        left++;
                    }
                    ans = Math.max(ans,right-left+1);
                    right++;
        }
        return ans;
    }
}
