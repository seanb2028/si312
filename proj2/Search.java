public class Search {

  public static void dijkstraV1(Graph G, int start, BookkeeperD B) {
    // priority queue of vert's that've been found but not yet processed
    PriorityQueueAug<Integer> Q = new LinkedListPriorityQueueAug<Integer>(B);

    // Record start as its own parent, & initiate search 
    B.par[start] = start;
    B.distance[start] = 0;
    Q.enqueue(start);

    while(Q.size() > 0) {
      int u = Q.dequeue();
      B.process(u); // Do whatever work you want with u
      var N = G.neighbors(u);
      for(int i = 0; i < N.size(); i++) {
      int v = N.get(i).vertex();
      double w = N.get(i).weight();
      double dNew = B.distance[u] + w;
      if (B.par[v] == -1) { // was v just discovered?
        B.par[v] = u;
        B.distance[v] = dNew;
        Q.enqueue(v);
      }
      else if (B.distance[v] > dNew) { // is it shorter via u?
        B.par[v] = u;
        B.distance[v] = dNew;
        Q.decreasePriority(v);
      }
      }
    }
  }
}
