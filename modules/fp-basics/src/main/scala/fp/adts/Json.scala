package fp.adts

/**
 * Exercise 1b: Algebraic Data Types — JSON modeling
 *
 * Model a JSON value as a recursive ADT.
 * Implement a `stringify` function that renders JSON to its string representation.
 *
 * Instructions:
 *   - Complete the `stringify` method.
 *   - Strings should be quoted with double quotes.
 *   - Arrays use `[item1,item2,...]` format (no spaces).
 *   - Objects use `{"key1":value1,"key2":value2}` format (no spaces).
 *   - null renders as `null`, booleans as `true`/`false`, numbers as their toString.
 */
enum Json:
  case JNull
  case JBool(value: Boolean)
  case JNum(value: Double)
  case JStr(value: String)
  case JArr(items: List[Json])
  case JObj(fields: List[(String, Json)])

object Json:

  /** Render a Json value to its string representation */
  def stringify(json: Json): String = ???
