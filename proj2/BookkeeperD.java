import java.util.Comparator;

public class BookkeeperD extends Bookkeeper
                         implements Comparator<Integer> {
  public final double infty = Double.POSITIVE_INFINITY;
  public double[] distance;
  
  public BookkeeperD(Graph G) {
    super(G);
    int n = G.numVertices();
    distance = new double[n];
    for(int i = 0; i < n; i++)
      distance[i] = infty; 
  }

  public int compare(Integer a, Integer b) {
    return Double.compare(distance[a],distance[b]);
  }  

  public void process(int u) { } // do nothing!
}
