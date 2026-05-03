package fp.typeclasses

/**
 * Exercise 5b: Type Classes — Combinable (Monoid-like)
 *
 * Define a type class that can combine values of the same type
 * and has an identity element.
 *
 * Instructions:
 *   - Provide given instances for Int (addition), String (concatenation), List[A]
 *   - Implement `combineAll` that folds a list using the Combinable instance
 */

/** The Combinable type class (simplified Monoid) */
trait Combinable[A]:
  def empty: A
  def combine(x: A, y: A): A

object Combinable:

  /** Summon a Combinable instance */
  def apply[A](using c: Combinable[A]): Combinable[A] = c

  /** Combine all elements in a list. Return empty if the list is empty. */
  def combineAll[A: Combinable](list: List[A]): A = ???

  // --- Instances ---

  /** Int addition monoid */
  given intAddition: Combinable[Int] = ???

  /** String concatenation monoid */
  given stringConcat: Combinable[String] = ???

  /** List concatenation monoid */
  given listConcat[A]: Combinable[List[A]] = ???

/** Extension method: combine two values with |+| operator */
extension [A: Combinable](x: A)
  def |+|(y: A): A = ???
