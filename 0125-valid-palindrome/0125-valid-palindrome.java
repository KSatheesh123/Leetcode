class Solution {
    public boolean isPalindrome(String s) {
    s=s.toLowerCase();
    int i=0;
    int j=s.length()-1;
    boolean bool=true;
    while(i<=j)
    {
        if(s.length()==1)
        {
            return true;
        }
        char c=s.charAt(i);
        char d=s.charAt(j);
        if(Character.isLetterOrDigit(c)&&Character.isLetterOrDigit(d))
        {
            if(c==d)
            {
                i++;
                j--;
                bool=true;
            }
            else
            {
                return false;
            }
        }
        if(!Character.isLetterOrDigit(c))
        {
            i++;
        }
        if(!Character.isLetterOrDigit(d))
        {
            j--;
        }
    }
    return bool;  
    }
}