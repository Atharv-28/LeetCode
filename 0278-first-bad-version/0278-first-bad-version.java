/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int a=0, b=n;
        while(a<=b)
        {
            int mid = a + (b-a) /2;
            boolean check = isBadVersion(mid);
            
            if(check == false)
            {
                a = mid+1;
            }
            else if(check == true){
                boolean prev = isBadVersion(mid-1);
                if(prev == false)
                {
                    return mid;
                }
                else{
                    b = mid-1;
                }
            }
        }
        return -1;
    }
}