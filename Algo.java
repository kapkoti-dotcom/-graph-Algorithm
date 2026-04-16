              //DIJKSTRA

//PROBLEM KYA HAI?

//👉 weighted graph diya hai
//👉 source se sab nodes ka shortest distance nikalna hai
/*
STEP-BY-STEP THINKING
start node ka distance = 0
baaki sab = infinity
priority queue use karo
smallest distance wala node uthao
uske neighbours update karo
 */
import java.util.*;

class Solution {
    public int[] dijkstra(int V, ArrayList<ArrayList<int[]>> adj, int S) {

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);

        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[S] = 0;
        pq.add(new int[]{S, 0}); // {node, distance}

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int node = curr[0];
            int d = curr[1];

            for (int[] neigh : adj.get(node)) {
                int v = neigh[0];
                int wt = neigh[1];

                if (d + wt < dist[v]) {
                    dist[v] = d + wt;
                    pq.add(new int[]{v, dist[v]});
                }
            }
        }

        return dist;
    }

                                    // BELLMAN FORD
  /*  Bellman–Ford Algorithm is used to find the shortest path from a single source to all other vertices in a weighted graph.
It works by repeatedly relaxing all edges up to V−1 times to ensure minimum distances are found.
It can handle negative edge weights and also detect negative weight cycles.
Use Bellman–Ford when the graph has negative weights or when Dijkstra’s algorithm cannot be applied. */
  int[] bellmanFord(int V, int[][] edges, int S) {
    int dis[] =new int[v];
    Arrays.fill(dis,Integer.MAX_VALUE);
    dis[src]=0;
    for(int i=0;i<v-1;i++){
        for(int e:edges){
            int u=e[0];
            int v=e[1];
            int wt=e[2];
            if (dist[u] != Integer.MAX_VALUE && dist[u] + wt < dist[v]) {
                dist[v] = dist[u] + wt;
            }
        }
    }
    for (int[] e : edges) {
        int u = e[0];
        int v = e[1];
        int wt = e[2];

        if (dist[u] != Integer.MAX_VALUE && dist[u] + wt < dist[v]) {
            System.out.println("Negative Cycle Found");
        }
    }

    return dist;
}
                     //FLOYD WARSHALL
    //PROBLEM

//👉 har node se har node ka shortest path    
void floydWarshall(int[][] dist, int V) {

    for (int k = 0; k < V; k++) {
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {

                if (dist[i][k] != Integer.MAX_VALUE && dist[k][j] != Integer.MAX_VALUE) {
                    dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
                }

            }
        }
    }
}
//Shortest Path in Directed Acyclic Graph (DAG)
/*
WHEN TO USE?

✔ graph DAG ho
✔ weighted ho (positive/negative dono chalega)
✔ fast solution chahiye (better than Dijkstra)

ALGORITHM STEPS
Topological sort nikalo
distance array initialize karo
topo order me nodes process karo
har edge relax kar
 */             
void topoSort(int node, boolean[] vis, Stack<Integer> st, ArrayList<ArrayList<int[]>> adj){
    vis[node] = true;

    for(int[] neigh : adj.get(node)){
        if(!vis[neigh[0]]){
            topoSort(neigh[0], vis, st, adj);
        }
    }

    st.push(node);
}

int[] shortestPath(int V, ArrayList<ArrayList<int[]>> adj, int src){
    boolean[] vis = new boolean[V];
    Stack<Integer> st = new Stack<>();

    for(int i = 0; i < V; i++){
        if(!vis[i]){
            topoSort(i, vis, st, adj);
        }
    }

    int[] dist = new int[V];
    Arrays.fill(dist, Integer.MAX_VALUE);
    dist[src] = 0;

    while(!st.isEmpty()){
        int node = st.pop();

        if(dist[node] != Integer.MAX_VALUE){
            for(int[] neigh : adj.get(node)){
                int v = neigh[0];
                int wt = neigh[1];

                if(dist[node] + wt < dist[v]){
                    dist[v] = dist[node] + wt;
                }
            }
        }
    }

    return dist;
}
// jhonsons algorithm
import java.util.*;

class Johnson {

    static class Edge {
        int u, v, wt;
        Edge(int u, int v, int wt){
            this.u = u;
            this.v = v;
            this.wt = wt;
        }
    }

    // Bellman-Ford
    static int[] bellmanFord(int V, List<Edge> edges, int src){
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        for(int i = 0; i < V - 1; i++){
            for(Edge e : edges){
                if(dist[e.u] != Integer.MAX_VALUE &&
                   dist[e.u] + e.wt < dist[e.v]){
                    dist[e.v] = dist[e.u] + e.wt;
                }
            }
        }

        return dist;
    }

    // Dijkstra
    static int[] dijkstra(int V, ArrayList<ArrayList<int[]>> adj, int src){
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[1]-b[1]);

        dist[src] = 0;
        pq.add(new int[]{src, 0});

        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int u = curr[0];
            int d = curr[1];

            for(int[] neigh : adj.get(u)){
                int v = neigh[0];
                int wt = neigh[1];

                if(d + wt < dist[v]){
                    dist[v] = d + wt;
                    pq.add(new int[]{v, dist[v]});
                }
            }
        }
        return dist;
    }

    static int[][] johnson(int V, List<Edge> edges){

        // Step 1: Add dummy node
        int newV = V + 1;
        List<Edge> newEdges = new ArrayList<>(edges);

        for(int i = 0; i < V; i++){
            newEdges.add(new Edge(V, i, 0));
        }

        // Step 2: Bellman-Ford
        int[] h = bellmanFord(newV, newEdges, V);

        // Step 3: Reweight edges
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
        for(int i = 0; i < V; i++) adj.add(new ArrayList<>());

        for(Edge e : edges){
            int newWt = e.wt + h[e.u] - h[e.v];
            adj.get(e.u).add(new int[]{e.v, newWt});
        }

        // Step 4: Run Dijkstra for each node
        int[][] result = new int[V][V];

        for(int i = 0; i < V; i++){
            int[] dist = dijkstra(V, adj, i);

            for(int j = 0; j < V; j++){
                if(dist[j] != Integer.MAX_VALUE){
                    result[i][j] = dist[j] - h[i] + h[j];
                } else {
                    result[i][j] = Integer.MAX_VALUE;
                }
            }
        }

        return result;
    }
}