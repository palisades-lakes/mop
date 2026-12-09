package mop.java.cmplx;

import java.util.*;

/**
 * Two dimensional simplicial complex.
 * Minimal representation: vertices and faces only.
 *
 * @author palisades dot lakes at gmail dot com
 * @version 2026-12-09
 */
public final class SimplicialComplex2D implements CellComplex {

  // TODO: ordered sets
  private final Set<ZeroSimplex> _vertices;
  public final Set<ZeroSimplex> vertices () { return _vertices; }

  private final Set<TwoSimplex> _faces;
  public final Set<TwoSimplex> faces () { return _faces; }

  //--------------------------------------------------------------------
  // Object
  //--------------------------------------------------------------------

  @Override
  public final String toString () {
    return
      "vertices:\n" + vertices().toString()
        + "\nfaces:\n" + faces().toString(); }

  //--------------------------------------------------------------------
  // construction
  //--------------------------------------------------------------------
  /** Accumulate the sorted vertices from the provided faces.
   */

  private SimplicialComplex2D (final Collection<TwoSimplex> faces) {
    final Set<ZeroSimplex> vertices = new HashSet<>();
    for (final TwoSimplex f : faces) {
      vertices.add(f.z0());
      vertices.add(f.z1());
      vertices.add(f.z2()); }
    _vertices = Collections.unmodifiableSet(vertices);
    _faces = Set.copyOf(faces); }

  /** Accumulate the sorted vertices from the provided faces.
   * Do not retain a reference to <code>faces</code>.
   * Use unmodifiable lists internally.
   */

  public static final SimplicialComplex2D
  make (final Collection<TwoSimplex> faces) {
    return new SimplicialComplex2D(faces); }

  //--------------------------------------------------------------------
} // end class
//--------------------------------------------------------------------
