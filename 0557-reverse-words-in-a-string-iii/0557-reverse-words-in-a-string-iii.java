class Solution {
    public String reverseWords(String s) {
        String[] str=s.split(" ");
        String name="";
        for(String p:str)
        {
            StringBuilder s1=new StringBuilder(p);
            s1.reverse();
            name+=s1.toString()+" ";
        }
        return name.trim();
    }
}