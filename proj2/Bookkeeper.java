
public class Bookkeeper {
  private Graph G = null;
  public int[] par;

  public Bookkeeper(Graph G) {
    this.G = G;

    // create par array, which both tracks
    // parent & records that vertex is found
    int n = G.numVertices();
    par = new int[n];
    for(int i = 0; i < n; i++)
      par[i] = -1; // -1 means vertex i not yet discovered
  }

  public void process(int u) {
    System.out.printf("-- processing %d (parent %d)\n",u,par[u]);
  }
}
  
