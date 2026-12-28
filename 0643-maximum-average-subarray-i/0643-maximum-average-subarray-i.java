
class Solution {
    public double findMaxAverage(int[] nums, int k) {
        //I am using sliding window Technique
        double maxAverage = 0.0d;
        double sum =0;
        for(int i =0; i<k;i++){
            sum =sum+ nums[i];
        }
        maxAverage = sum/k;

        for(int i =k; i< nums.length; i++){
            sum = sum+ nums[i];
            sum = sum -nums[i-k];
         maxAverage =  Math.max(maxAverage,sum/k );
            
        }
        return maxAverage;
        
    }
}