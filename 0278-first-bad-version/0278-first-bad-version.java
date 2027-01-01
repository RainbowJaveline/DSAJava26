/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        if(n == 1) return 1;
        int l = 1;
        int h = n;
        int firstBad = 0;
        while(l<h){
            int mid = l+(h-l)/2;
            boolean bad = isBadVersion(mid);
            if(bad == false){
                l = mid+1;
            }else{
                firstBad = mid;
                h = mid;
            }
        }
        return l;
    }
}