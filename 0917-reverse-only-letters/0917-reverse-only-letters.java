class Solution {
    public String reverseOnlyLetters(String s) {
    int i=0;
    int j=s.length()-1;
    StringBuilder sb=new StringBuilder(s);
    while(i<j)
    {
        if(Character.isLetter(s.charAt(i))&&Character.isLetter(s.charAt(j)))
        {
            char c=sb.charAt(i);
            sb.setCharAt(i,sb.charAt(j));
            sb.setCharAt(j,c);
            i++;
            j--;
        }
        else if(!Character.isLetter(s.charAt(i)))
        {
            i++;
        }
        else
        {
            j--;
        }
    } 
    return sb.toString(); 
    }
}