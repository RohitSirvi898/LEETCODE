class Solution {
    int[] parent;
    int[] size;
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        size = new int[n];
        boolean ans[] = new boolean[requests.length];
        for(int i=0;i<n;i++){
            parent[i]=i;
        } 
        for(int i = 0; i < requests.length; i++){
            int pu = find(requests[i][0]);
            int pv = find(requests[i][1]);
            if(pu == pv){
                ans[i] = true;
                continue;
            }
            
            boolean valid = true;
            for(int[] r : restrictions){
                int x = find(r[0]);
                int y = find(r[1]);
                if((x==pu && y==pv) || (x==pv && y==pu)) {
                    valid = false;
                    break;
                }
            }

            if(valid){
                union(pu,pv);
                ans[i] = true;
            }
            else{
                ans[i] = false;
            }
        }
        return ans;
        
    }

    public int find(int x){
        if(parent[x]!=x) parent[x] = find(parent[x]);
        return parent[x];
    }
    public void union(int x, int y){
        int px = find(x);
        int py = find(y);
        if(px==py) return;

        if(size[px]<size[py]){
            parent[px] = py;
            size[py]+=size[px];
        }
        else{
            parent[py] = px;
            size[px]+=size[py];
        }
    }
}