class Solution {
    public int orangesRotting(int[][] grid) {
        ArrayList<int[]> s=new ArrayList<>();
        int fresh=0;
        for(int i=0;i<grid.length;i++)
        {
            for(int j=0;j<grid[0].length;j++)
            {
                if(grid[i][j]==2)
                {
                    s.add(new int[]{i,j});
                }
                else if(grid[i][j]==1)
                {
                    fresh++;
                }
            }
        }

        Queue<int[]> q=new ArrayDeque<>();
        for(int[] arr:s)
        {
            q.offer(arr);
        }

        int time=0;
        int[][] direction={{0,-1},{0,1},{-1,0},{1,0}};

        while(!q.isEmpty() && fresh>0)
        {
            int len=q.size();
            while(len>0)
            {
                int rotten[]=q.poll();
                int rX=rotten[0];
                int rY=rotten[1];
                for(int[] dir:direction)
                {
                    int newRX=rX+dir[0];
                    int newRY=rY+dir[1];
                    if(newRX>=0 && newRX<grid.length && newRY>=0 && newRY<grid[0].length && grid[newRX][newRY]!=0 && grid[newRX][newRY]!=2)
                    {
                        grid[newRX][newRY]=2;
                        q.offer(new int[]{newRX,newRY});
                        fresh--;
                    }
                }
                len--;
            }
            time++;
        }

        return fresh==0?time:-1;      
    }
}