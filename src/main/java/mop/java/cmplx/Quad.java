package mop.java.cmplx;

import java.util.List;
import java.util.Objects;

/** Abstract quadrilateral cell.
 * Not a simplex, so maybe should be elsewhere.
 * An oriented (ordered up to circular permutation) quadruple
 * of zero simplexes.
 *
 * @author palisades dot lakes at gmail dot com
 * @version 2026-12-10
 */
public final record Quad (ZeroSimplex z0,
                          ZeroSimplex z1,
                          ZeroSimplex z2,
                          ZeroSimplex z3)
  implements Cell, Comparable<Quad> {
  // TODO: make record class
  //--------------------------------------------------------------------
  // TODO: reuse array?

  private static final ZeroSimplex[]
  minimalCircularPermutation (final ZeroSimplex z0,
                              final ZeroSimplex z1,
                              final ZeroSimplex z2,
                              final ZeroSimplex z3) {
    final ZeroSimplex[] z = new mop.java.cmplx.ZeroSimplex[4];
    if ((0 > z0.compareTo(z1))
      && (z0.compareTo(z2) < 0)
      && (z0.compareTo(z3) < 0)) {
      z[0] = z0; z[1] = z1; z[2] = z2; z[3] = z3; }
    else if ((0 > z1.compareTo(z2)) && (z1.compareTo(z3) < 0)) {
      z[0] = z1; z[1] = z2; z[2] = z3; z[3] = z0; }
    else if (0 > z2.compareTo(z3)) {
      z[0] = z2; z[1] = z3; z[2] = z0; z[3] = z1; }
    else {
      z[0] = z3; z[1] = z0; z[2] = z1; z[3] = z2; }
    return z; }

  //--------------------------------------------------------------------
  // Cell
  //--------------------------------------------------------------------
  /** Note: returns immutable list. */
  @Override
  public final List vertices () {
    return List.of(z0(), z1(), z2(), z3()); }

  @Override
  public final boolean equivalent (final Cell that) {
    if (this == that)  { return true; }
    if (that instanceof Quad) {
      final var x = (Quad) that;
      return
        ((z0() == x.z0())
          && (z1() == x.z1())
          && (z2() == x.z2())
          && (z3() == x.z3()));
    }
    else { return false; }
  }

  //--------------------------------------------------------------------
  // Comparable
  //--------------------------------------------------------------------
  /** Lexicographic ordering via vertices.
   */

  @Override
  public final int compareTo (final Quad that) {
    final int c0 = z0().compareTo(that.z0());
    if (0==c0) {
      final int c1 = z1().compareTo(that.z1());
      if (0==c1) {
        final int c2 = z2().compareTo(that.z2());
        if (0==c2) { return z3().compareTo(that.z3()); }
        return c2; }
      return c1; }
    return c0; }

  //--------------------------------------------------------------------
  // Object
  //--------------------------------------------------------------------

  @Override
  public final String toString () {
    return
      "Q[" + z0() + "," + z1() + z2() + "," + z3() + "]"; }

  @Override
  public final int hashCode () {
    return Objects.hash(z0(),z1(),z2(),z3()); }

  @Override
  public final boolean equals (final Object that) {
    assert that instanceof Cell;
    return equivalent((Cell) that); }

  //--------------------------------------------------------------------
  // construction
  //--------------------------------------------------------------------

  public Quad (final ZeroSimplex z0,
               final ZeroSimplex z1,
               final ZeroSimplex z2,
               final ZeroSimplex z3) {
    assert z0 != z1;
    assert z0 != z2;
    assert z0 != z3;
    assert z1 != z2;
    assert z1 != z3;
    assert z2 != z3;
    final ZeroSimplex[] z = minimalCircularPermutation(z0, z1, z2, z3);
    this.z0 = z[0]; this.z1 = z[1]; this.z2 = z[2]; this.z3 = z[3]; }

  public static final mop.java.cmplx.Quad make (final ZeroSimplex z0,
                                                final ZeroSimplex z1,
                                                final ZeroSimplex z2,
                                                final ZeroSimplex z3) {
    return new Quad(z0, z1, z2, z3); }

  //--------------------------------------------------------------------
} // end class
//--------------------------------------------------------------------
