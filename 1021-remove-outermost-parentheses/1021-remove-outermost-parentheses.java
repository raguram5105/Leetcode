class Solution {
    public String removeOuterParentheses(String s) {
        String res="";
        int c=0;
        for(char ch:s.toCharArray()){
            if(ch=='{'|| ch=='[' || ch=='('){
                c++;
            }
            if(c>1){
                res+=ch;
            }
            if(ch=='}'|| ch==']' || ch==')'){
                c--;
            }
        }
        return res;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna