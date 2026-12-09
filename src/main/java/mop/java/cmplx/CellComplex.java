package mop.java.cmplx;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/** Simplicial and other (eg quadrilateral) cell complexes.
 * <p>
 * Immutable.
 * <p>
 * Identity equality.
 * </p>
 *
 * @author palisades dot lakes at gmail dot com
 * @version 2026-12-09
 */

public interface CellComplex {

  /**
   * Return an unmodifiable set.
   */
  public Set<ZeroSimplex> vertices ();

  public default List<ZeroSimplex> vertexList () {
    return new ArrayList<>(vertices()); }


  /**
   * Return an unmodifiable set.
   */
  public Set<? extends Cell> faces ();

  @SuppressWarnings("unused")
  public default List<Cell> faceList () {
    return new ArrayList<>(faces()); }

}
