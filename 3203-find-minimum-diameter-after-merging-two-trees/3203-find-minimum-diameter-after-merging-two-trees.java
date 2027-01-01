class Solution {
    public int minimumDiameterAfterMerge(int[][] edges1, int[][] edges2) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<=edges1.length;i++)
        {
            adj.add(new ArrayList<>());
        }

        for(int arr[]:edges1)
        {
            int u=arr[0];
            int v=arr[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        
        ArrayList<ArrayList<Integer>> adj1=new ArrayList<>();
        for(int i=0;i<=edges2.length;i++)
        {
            adj1.add(new ArrayList<>());
        }

        for(int arr[]:edges2)
        {
            int u=arr[0];
            int v=arr[1];
            adj1.get(u).add(v);
            adj1.get(v).add(u);
        }    
        
        int dia1=findDiameter(adj);
        int dia2=findDiameter(adj1);

        return Math.max(
            (dia1+1)/2 + (dia2+1)/2 + 1 ,Math.max(dia1,dia2)
        );

    }
    static int findDiameter(ArrayList<ArrayList<Integer>> adj)
    {
        boolean visited[]=new boolean[adj.size()];

        Queue<Integer> q=new ArrayDeque<>();
        q.offer(0);
        visited[0]=true;

        int end=0;

        // we find the one end of the diameter
        while(!q.isEmpty())
        {
            int len=q.size();
            while(len>0)
            {
                int node=q.poll();
                for(int newNode:adj.get(node))
                {
                    if(!visited[newNode])
                    {
                        visited[newNode]=true;
                        q.offer(newNode);
                    }
                }
                end=node;
                len--;
            }
        }

        // now find the another the diameter or longest path from that end

        Arrays.fill(visited,false);
        q.clear();
        q.offer(end);
        int ans=0;
        while(!q.isEmpty())
        {
            int len=q.size();
            while(len>0)
            {
                int node=q.poll();
                for(int newNode:adj.get(node))
                {
                    if(!visited[newNode])
                    {
                        visited[newNode]=true;
                        q.offer(newNode);
                    }
                }
                len--;
            }
            ans++;
        }
        return ans-1;
    }
}