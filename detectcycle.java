import java.util.ArrayList;
import java.util.*;
public class detectcycle {
     static class Edge{
        int source;
        int dest;
        

        public Edge(int source,int dest){
            this.source=source;
            this.dest=dest;
        }
    }
    static void creategraph(ArrayList<Edge>graph[]){ // TRUE->cycle
        for(int i=0;i<graph.length;i++){
            graph[i]=new ArrayList<>();
        }
        
        graph[0].add(new Edge(0, 2 ));
    
        graph[1].add(new Edge(1, 0));
       
        graph[2].add(new Edge(2, 3));

        graph[3].add(new Edge(3, 0));
       
    }
    public static boolean iscycle(ArrayList<Edge>[] graph){
        boolean vis[]=new boolean[graph.length];
        boolean stack[]=new boolean[graph.length];

        for(int i=0;i<graph.length;i++){
            if(!vis[i]){
                iscycleutil(graph,i,stack,vis);
                return true;
            }
        }
        return false;
    }

    public static boolean iscycleutil(ArrayList<Edge>[] graph,int curr, boolean vis[],boolean stack[]){
        vis[curr]=true;
        stack[curr]=true;

        for(int i=0;i<graph[curr].size();i++){
            Edge e= graph[curr].get(i);
            if(stack[e.dest]){
                return true;
            }
            if(!vis[e.dest] && iscycleutil(graph, e.dest, vis, stack)){
                return true;
            }
        }
        stack[curr]=false;
        return false;
    }
    public static void main(String[] args) {
        int V=4;
        ArrayList<Edge> graph[] = new ArrayList[V];
        creategraph(graph);
        System.out.println(iscycle(graph));
    }
}
