class Solution {
    public int secondHighest(String s) {
      int ans = -1;
      int max = Integer.MIN_VALUE;
      int secMax = Integer.MIN_VALUE;
      for(int i=0 ; i<s.length() ; i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch) && Integer.valueOf(ch) > max){
                secMax = max;
                max = Math.max(Integer.valueOf(ch) , max);
            }else if(Integer.valueOf(ch) < max && Integer.valueOf(ch) >= secMax){
                    secMax = Integer.valueOf(ch);
            }
        }

      if(secMax == Integer.MIN_VALUE){
        return -1;
      }else if ( max == secMax){
        return -1;
      }
      return secMax-48;
    }
}