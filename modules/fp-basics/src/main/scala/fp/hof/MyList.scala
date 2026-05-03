package fp.hof

/**
 * Exercise 2a: Higher-Order Functions — Custom List
 *
 * Implement fundamental higher-order functions on a custom linked list ADT.
 * This helps understand how map, filter, fold work internally.
 *
 * Instructions:
 *   - Implement each method using pattern matching and recursion.
 *   - Do NOT use Scala's built-in List methods.
 */
enum MyList[+A]:
  case Nil
  case Cons(head: A, tail: MyList[A])

object MyList:

  /** Create a MyList from varargs */
  def apply[A](elems: A*): MyList[A] =
    elems.foldRight(Nil: MyList[A])((a, acc) => Cons(a, acc))

  /** Apply a function to each element, producing a new list */
  def myMap[A, B](list: MyList[A])(f: A => B): MyList[B] = ???

  /** Keep only elements satisfying the predicate */
  def myFilter[A](list: MyList[A])(p: A => Boolean): MyList[A] = ???

  /** Left fold: process elements from left to right with an accumulator */
  def myFoldLeft[A, B](list: MyList[A])(zero: B)(f: (B, A) => B): B = ???

  /** Right fold: process elements from right to left */
  def myFoldRight[A, B](list: MyList[A])(zero: B)(f: (A, B) => B): B = ???

  /** FlatMap: map then flatten */
  def myFlatMap[A, B](list: MyList[A])(f: A => MyList[B]): MyList[B] = ???

  /** Append two lists */
  def append[A](l1: MyList[A], l2: MyList[A]): MyList[A] = ???

  /** Convert to a standard Scala List (for testing convenience) */
  def toList[A](ml: MyList[A]): List[A] = ml match
    case Nil            => scala.Nil
    case Cons(head, tl) => head :: toList(tl)
