class Solution {
    public int secondHighest(String s) {
        int first=-1;
        int second=-1;
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(Character.isDigit(ch))
            {
                int x=Character.getNumericValue(ch);
                if(first<x)
                {
                    second=first;
                    first=x;
    
                }
                else if(second<x && first >x)
                {
                    second=x;
                }
            }
        }
        return second;
        
    }
}