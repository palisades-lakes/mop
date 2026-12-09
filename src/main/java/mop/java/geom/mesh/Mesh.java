package mop.java.geom.mesh;

import java.util.Set;

import clojure.lang.IFn;
import mop.java.cmplx.Cell;
import mop.java.cmplx.CellComplex;
import mop.java.cmplx.ZeroSimplex;

/** Embedded cell complex.
 *
 * @author palisades dot lakes at gmail dot com
 * @version 2026-12-09
 */

public interface Mesh {

  /** Defines the (micro)topology of the mesh. */
  public CellComplex cmplx ();

  /** Maps zero simplices (vertices) to points in some space. */
  public IFn embedding ();

  public default Set<ZeroSimplex> vertices () {
    return cmplx().vertices(); }

  /** Return an unmodifiable set. */
  public default Set<? extends Cell> faces () {
    return cmplx().faces(); }

  //--------------------------------------------------------------------
} // end interface
//--------------------------------------------------------------------
