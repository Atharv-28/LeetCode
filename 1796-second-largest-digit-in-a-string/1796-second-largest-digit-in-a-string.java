class Solution {
    public int secondHighest(String s) {
        int largest = -1;
        int secondLargest = -1;

        for (int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);
            int dig=0;
            if(Character.isDigit(c) == true)
            {
                dig = Character.getNumericValue(c);

                if (dig > largest)
                {
                    secondLargest = largest;
                    largest = dig;
                }
                else if (dig < largest && dig > secondLargest) 
                {
                    secondLargest = dig;
                }
            }

        }

        return secondLargest;
    }
}