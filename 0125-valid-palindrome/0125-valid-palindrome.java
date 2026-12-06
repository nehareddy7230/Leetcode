class Solution {
    public boolean isPalindrome(String s) {
        String ans = "";
        String str = s.replaceAll("[^a-zA-Z0-9]","");
        String clean = str.toLowerCase();
        return checkpal(clean);
    }
    public boolean checkpal(String str)
    {
        int ptr1 = 0;
        int ptr2 = str.length()-1;
        while(ptr1<=ptr2)
        {
            if(str.charAt(ptr1)!=str.charAt(ptr2))
            {
                return false;
            }
            ptr1++;
            ptr2--;
        }
        return true;
    }
}