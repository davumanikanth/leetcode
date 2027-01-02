class Solution {
    public int secondHighest(String s) {
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);

           if(Character.isDigit(ch))
           {
              int x=Character.getNumericValue(ch);
              if(!pq.contains(x))
              {
              pq.add(x);
              }
              while(pq.size()>2)
              {
                pq.remove();
              }
           }
        }
        if(pq.size()<2) return -1;
        else return pq.remove();
        
    }
}