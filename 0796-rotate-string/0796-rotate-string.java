class Solution {
    public boolean rotateString(String s, String goal) {
        char start = s.charAt(0);
        int len = s.length();
        if (s.length() != goal.length()) {
            return false;
        }
        for(int i=0; i<len; i++)
        {
            if(start == goal.charAt(i))
            {
                System.out.println(start);
                int rotateInd = i;
                int k=i;
                int count=0;
                for(int j=0; j<len; j++)
                {
                    if(s.charAt(j) == goal.charAt(k))
                    {
                        System.out.println(k);
                        count++;
                        k = (k + 1) % len;
                    }
                    else{
                        break;
                    }
                }
                if(count == len)
                {
                    return true;
                }
            }
        }
        return false;
    }
}