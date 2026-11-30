class Solution {
    public List<Integer> spiralOrder(int[][] m) {
        int t=0,l=0;
        int b=m.length-1,r=m[0].length-1;
        List<Integer> a=new ArrayList<>();
        while(l<=r && t<=b){
            for(int i=l;i<=r;i++){
                a.add(m[t][i]);
            }t++;
            for(int i=t;i<=b;i++){
                a.add(m[i][r]);
            }
            r--;
            if(t<=b){
                for(int i=r;i>=l;i--){
                    a.add(m[b][i]);
                }
                b--;
            }
            if(l<=r){
                for(int i=b;i>=t;i--){
                    a.add(m[i][l]);
                }
                l++;
            }
        }
        return a;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna