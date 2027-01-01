/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        //binary search
        int low=0;
        int high=n;
        while(low<high)
        {
            int mid=low+(high-low)/2;
            //boolean isBadVersion(int version);
            if(isBadVersion(mid)==true)
            {
                high=mid;

            }
            else
            {
                low=mid+1;
            }
        }
        return high;
        
    }
}