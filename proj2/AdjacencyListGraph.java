import java.util.*;

public class AdjacencyListGraph implements Graph {

  // Here is the actual adjacency list
  private ArrayList<ArrayList<Neighbor>> A =
    new ArrayList<ArrayList<Neighbor>>();

  // Utility function to help with the implementation
  private Neighbor find(List<Neighbor> Nbrs, int v) {
    int k = Nbrs.size(), i = 0;
    while(i < k && Nbrs.get(i).vertex() != v)
      ++i;
    return i == k ? null : Nbrs.get(i);
  }

  /**** THESE ARE THE INTERFACE METHODS ****/
  
  public int numVertices() { return A.size(); }
  
  public List<Integer> getVertices() {
    var V = new ArrayList<Integer>(A.size());
    for(int i = 0; i < V.size(); i++)
      V.set(i,i);
    return V;
  }
  
  public double getEdge(int u, int v) {
    Neighbor N = find(A.get(u),v);
    return N == null ? 0.0 : N.weight();
  }

  public List<Neighbor> neighbors(int u) {
    return A.get(u);
  }

  public void addVertex(int u) {
    if (u != numVertices())
      throw new RuntimeException("addVertex error");
    A.add(new ArrayList<Neighbor>());
  }

  public void addEdge(int u, int v, double w) {
    A.get(u).add(new Neighbor(v,w));
  }
}
