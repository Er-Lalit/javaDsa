class Solution {
    public int[][] validArrangement(int[][] pairs) {

    //first we make the adj
    HashMap<Integer,ArrayList<Integer>> adj=new HashMap<>();
    
    HashMap<Integer,Integer> indegree=new  HashMap<>();
    HashMap<Integer,Integer> outdegree=new HashMap<>();

    

for (int[] pair : pairs) {

    int f = pair[0];
    int s = pair[1];

    if (!adj.containsKey(f)) {
        adj.put(f, new ArrayList<>());
    }

    if (!adj.containsKey(s)) {
        adj.put(s, new ArrayList<>());
    }

    adj.get(f).add(s);

    // Indegree and outdegree
    outdegree.put(f, outdegree.getOrDefault(f, 0) + 1);
    indegree.put(s, indegree.getOrDefault(s, 0) + 1);
}
   int startNode = pairs[0][0];

for (int node : outdegree.keySet()) {
    int in = indegree.getOrDefault(node, 0);
    int out = outdegree.getOrDefault(node, 0);

    if (out - in == 1) {
        startNode = node;
        break;
    }
}

    //traversal

    Stack<Integer> st=new Stack<>();
    st.push(startNode);
    ArrayList<Integer> path=new ArrayList<>();

    while(!st.isEmpty())
    {
        int curr=st.peek();
        if(!adj.get(curr).isEmpty())
        {
            int nbr=adj.get(curr).get(0);

            adj.get(curr).remove(0);

            st.push(nbr);
        }
        else
        {
            path.add(curr);

            st.pop();
        }
    }
    Collections.reverse(path);

    int[][] ans=new int[pairs.length][2];
    for(int i=0;i<path.size()-1;i++)
    {
        ans[i][0]=path.get(i);
        ans[i][1]=path.get(i+1);
    }
    return ans;
        
    }
}