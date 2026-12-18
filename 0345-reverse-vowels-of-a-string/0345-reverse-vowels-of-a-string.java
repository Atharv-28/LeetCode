class Solution {
    public String reverseVowels(String s) {
        Stack<Character> vowels = new Stack<>();
        int n= s.length();
        char[] revS = s.toCharArray();
        for(int i=0; i<n; i++)
        {
            char c = s.charAt(i);
            if(c == 'a'|| c == 'e'|| c=='i' || c=='o' || c=='u'|| c == 'A'|| c == 'E'|| c=='I' || c=='O' || c=='U')
            {
                vowels.push(c);
            }
        } 

        for(int i=0; i<n; i++)
        {
            char c = s.charAt(i);
            if(c == 'a'|| c == 'e'|| c=='i' || c=='o' || c=='u'|| c == 'A'|| c == 'E'|| c=='I' || c=='O' || c=='U')
            {
                char temp = vowels.pop();
                revS[i] = temp;
            }
        } 
        return new String(revS);
    }
}