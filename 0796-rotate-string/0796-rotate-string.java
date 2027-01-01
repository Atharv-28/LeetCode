class Solution {
    public boolean rotateString(String s, String goal) {
        boolean res = false;
        String conct = s+s;
        if(conct.contains(goal)&& s.length()==goal.length())
        {
            res = true;
        }

        return res;
    }
}