class Solution {

    public int trap(int[] height) {
        int n = height.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];
        int leftMax = Integer.MIN_VALUE;
        int area = 0;
        for(int i=0;i<n;i++) {
            leftMax = Math.max(leftMax,height[i]);
            prefix[i] = leftMax;
        }
        int rightMax = height[n-1];
        for(int i=n-1;i>=0;i--) {
            rightMax = Math.max(rightMax,height[i]);
            area+=Math.min(prefix[i],rightMax)-height[i];
        }
       
        return area;


        
    }
}
