class Solution {
    public void setZeroes(int[][] ma) {
        int n=ma.length;
        int m=ma[0].length;
        boolean[] r=new boolean[n];
        boolean[] c=new boolean[m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(ma[i][j]==0){
                    r[i]=true;
                    c[j]=true;
                }
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(r[i]||c[j])ma[i][j]=0;
            }
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna