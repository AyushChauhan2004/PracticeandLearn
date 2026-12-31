class Solution {
    public int maxArea(int[] height) {
        int l = 0;
        int r  = height.length - 1;
        int maxarea = 0;
        while(l < r){
            int width = r - l;
            int currentarea = width * (Math.min(height[l],height[r]));
            maxarea = Math.max(currentarea,maxarea);
            if(height[r] > height[l]){
                l++;
            }else{
                r--;
            }
        }
        return maxarea;
    }
}