class Solution {
    public String reverseWords(String s) {
        String[] w=s.split(" ");
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<w.length;i++){
            StringBuilder b=new StringBuilder(w[i]);
            b.reverse();
            ans.append(b);
            if(i!=w.length-1){
                ans.append(" ");
            }
        }
        return ans.toString();
    }

}