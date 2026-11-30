class Solution {
    public int[] rearrangeArray(int[] nums) {
        int h=0,j=1;
        int[] a=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                a[h]=nums[i];
                h+=2;
            }else{
                a[j]=nums[i];
                j+=2;
            }
        }return a;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna