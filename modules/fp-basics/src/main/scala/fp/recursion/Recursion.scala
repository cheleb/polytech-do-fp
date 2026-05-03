package fp.recursion

import scala.annotation.tailrec

/**
 * Exercise 4: Recursion & Tail Recursion
 *
 * Practice recursive thinking and learn to make recursion stack-safe
 * using the accumulator pattern and @tailrec annotation.
 *
 * Instructions:
 *   - Implement each function recursively.
 *   - Functions marked "tail-recursive" MUST use @tailrec (compiler will verify).
 *   - The Tree operations can use standard (non-tail) recursion.
 */

/** A binary tree ADT */
enum Tree[+A]:
  case Leaf(value: A)
  case Branch(left: Tree[A], right: Tree[A])

object Recursion:

  /** Factorial — naive recursive version (not tail-recursive) */
  def factorial(n: BigInt): BigInt = ???

  /** Factorial — tail-recursive version using accumulator */
  def factorialTR(n: BigInt): BigInt = ???

  /** Fibonacci — naive recursive version (exponential time) */
  def fibonacci(n: Int): BigInt = ???

  /** Fibonacci — tail-recursive version (linear time) */
  def fibonacciTR(n: Int): BigInt = ???

  /** Reverse a list using tail recursion */
  def reverse[A](list: List[A]): List[A] = ???

  /** 
   * Flatten a nested list structure.
   * Input can contain elements or nested lists (modeled as List[Any]).
   * Example: flatten(List(1, List(2, 3), List(List(4)))) => List(1, 2, 3, 4)
   */
  def flatten(nested: List[Any]): List[Any] = ???

  // --- Tree operations ---

  /** Compute the depth (longest path from root to leaf) of a tree */
  def depth[A](tree: Tree[A]): Int = ???

  /** Count the number of nodes (leaves + branches) in a tree */
  def size[A](tree: Tree[A]): Int = ???

  /** Apply a function to every leaf value in the tree */
  def mapTree[A, B](tree: Tree[A])(f: A => B): Tree[B] = ???

  /** Fold a tree: combine leaf values using a function for branches */
  def foldTree[A, B](tree: Tree[A])(leafFn: A => B)(branchFn: (B, B) => B): B = ???
