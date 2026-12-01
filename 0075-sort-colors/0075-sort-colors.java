class Solution {
    public void sortColors(int[] nums) {
        int j=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]==0){
                int t=nums[i];
                nums[i]=nums[j];
                nums[j]=t;
                j++;
            }
        }
        int h=n-1;
        for(int i=n-1;i>=j;i--){
            if(nums[i]==2){
                int t=nums[i];
                nums[i]=nums[h];
                nums[h]=t;
                h--;
            }
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna