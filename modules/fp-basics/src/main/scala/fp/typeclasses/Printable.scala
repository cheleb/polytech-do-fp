package fp.typeclasses

/**
 * Exercise 5a: Type Classes — Printable
 *
 * Define a type class `Printable[A]` that can format any type as a String.
 * Then provide instances and an extension method.
 *
 * Instructions:
 *   - Define given instances for Int, String, Boolean
 *   - Implement the `print` extension method that uses Printable
 *   - Implement `format` in the companion object
 */

/** The Printable type class */
trait Printable[A]:
  def format(value: A): String

object Printable:

  /** Summon a Printable instance */
  def apply[A](using p: Printable[A]): Printable[A] = p

  /** Format a value using its Printable instance */
  def format[A: Printable](value: A): String = ???

  // --- Instances: provide given instances below ---

  /** Printable instance for Int: format as the number itself */
  given intPrintable: Printable[Int] = ???

  /** Printable instance for String: format with quotes around it */
  given stringPrintable: Printable[String] = ???

  /** Printable instance for Boolean: format as "yes" / "no" */
  given boolPrintable: Printable[Boolean] = ???

  /** Printable instance for Option[A]: format as "empty" or the inner value */
  given optionPrintable[A: Printable]: Printable[Option[A]] = ???

/** Extension methods for any type with a Printable instance */
extension [A: Printable](value: A)
  def printed: String = ???
