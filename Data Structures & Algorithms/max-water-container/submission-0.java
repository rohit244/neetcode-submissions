class Solution {
    public int maxArea(int[] heights) {
        int ans = 0;
        int left = 0;
        int right = heights.length-1;
        while(left<right){
            int vol = Math.min(heights[left],heights[right]) * (right-left);
            ans = ans>vol ? ans : vol;
            if(heights[left] >heights[right]){
                right--;
            }else{
                left++;
            }
        }
        return ans;
    }
}
