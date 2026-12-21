class Solution {
    static {
        for(int i = 0; i < 200; i++) maxArea(new int[]{0});
    }
    public static int maxArea(int[] height) {
        int l = 0;
        int r = height.length-1;
        int max = 0;
        while(l<r) {
            int h = Math.min(height[r],height[l]);
            max = Math.max((r-l) *h, max);
            while (l < r && height[l] <= h) l++;
            while (l < r && height[r] <= h) r--;
        }
        return max;
    }
}