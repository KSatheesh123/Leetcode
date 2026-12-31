class Solution {
    public int compareVersion(String version1, String version2) {
     String[]b1= version1.split("\\.");
     String[]b2= version2.split("\\.");
       int i=0;
       while(i<Math.max(b1.length, b2.length))
       {
        int t1=(i<b1.length)?Integer.parseInt(b1[i]):0;
        int t2=(i<b2.length)?Integer.parseInt(b2[i]):0;
        if(t1>t2) return 1;
        else if (t2>t1)return -1;
        i++;
       }
       return 0;
    }
}