class Solution {
    public int findCenter(int[][] edges) {
      int u=edges[0][0];
      int v=edges[0][1];
      int y=edges[1][0];
      int z=edges[1][1]; 
      int x=0;

      if(u==y || u==z) x=u;
      else if(v==y || v==z) x=v;
      return x;
      
        
    }
}