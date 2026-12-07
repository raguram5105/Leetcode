class Solution {
    public int maxDepth(String s) {
        int mx=0;
        int c=0;
        for(char ch:s.toCharArray()){
            if(ch=='('){
                c++;
            }else if(ch==')'){
                c--;
            }
            mx=Math.max(mx,c);
        }
        return mx;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna