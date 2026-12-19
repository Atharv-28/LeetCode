class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        int i=0,ind=0;
        while(i<s.length() && ind<n)
        {
            String temp = words[ind];
            for(int j=0;j<temp.length();j++)
            {
                if (i >= s.length()) {
                    return false;
                }
                if(s.charAt(i) != temp.charAt(j))
                {
                    return false;
                }
                else{
                    i++;
                }
            }
            ind++;
        }
        return i == s.length();
    }
}