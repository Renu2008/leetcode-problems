class Solution {
    public int numJewelsInStones(String jewels, String stones) {
      char[] arr = jewels.toCharArray();
      char[] a=stones.toCharArray();
      int count=0;
      for(int i=0;i<arr.length;i++){
          for(int j=0;j<a.length;j++){
            if(arr[i]==a[j]){
                count=count+1;
            }
          }
      }  
      return count;
    }
}