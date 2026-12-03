import java.util.*;

/**
 * Graph ADT as a Java interface for a wieghted, directed graph
 * IMPORTANT: This Graph ADT assumes that a node is identified
 *       uniquely as integer index in 0,...,n-1 where n is the
 *        number ofvertices
 * NOTE: The Java List<T> interface does not mean "linked list".
 *       The most commonly used implementation of it is, in fact,
 *       ArrayList!
 */
public interface Graph {
  
  // A "record" is the Java version of a "struct", in this case
  // representing a Neighbor as a (vertex,weight) ordered pair.
  // Note that with "record", Java automatically creates methods
  // vertex() and weight() for accessing those values!  This is
  // a newer Java language feature.  Note also that the fields
  // in a "record" are implicitly final, ie cannot be modified.
  public static record Neighbor(int vertex, double weight) {};
  
  public int numVertices(); // returns the number of vertices

  public List<Integer> getVertices(); // returns list of 
  // vertices in the graph. Kind of pointless when vertices
  // are 0,1,...,n-1 but ...

  public double getEdge(int u, int v); // returns eight of edge 
  // from u to v, or zero if there is no such edge

  public List<Neighbor> neighbors(int u); // returns list of
  // edges that start from the vertex labeled u

  public void addVertex(int u); // adds a new vertex labeled u,
  // which will initially have no neighbors IMPORTANT!  u must
  // be numVertices() when this is called!  Otherwise an
  // exception should be thrown!

  public void addEdge(int u, int v, double w); // adds edge from
  // u to v of weight w
}
