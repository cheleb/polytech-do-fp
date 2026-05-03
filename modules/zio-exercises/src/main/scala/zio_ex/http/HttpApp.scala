package zio_ex.http

import zio.*
import zio.json.*
import zio.http.*

/**
 * Exercise 11: ZIO HTTP
 *
 * Build a simple REST API using zio-http.
 *
 * Key concepts:
 *   - Routes & Handler: define HTTP endpoints
 *   - Request/Response: HTTP abstractions
 *   - JSON: serialize/deserialize with zio-json
 *   - Middleware: cross-cutting concerns (logging, timing)
 *
 * Instructions:
 *   - Define the JSON codecs for the domain types.
 *   - Implement the routes.
 *   - The UserStore service provides in-memory storage.
 */

// --- Domain ---

case class CreateUserRequest(name: String, email: String)
case class UserResponse(id: String, name: String, email: String)
case class ErrorResponse(message: String)

object CreateUserRequest:
  /** Derive JSON decoder for CreateUserRequest */
  given JsonDecoder[CreateUserRequest] = ???

object UserResponse:
  /** Derive JSON encoder for UserResponse */
  given JsonEncoder[UserResponse] = ???

object ErrorResponse:
  /** Derive JSON encoder for ErrorResponse */
  given JsonEncoder[ErrorResponse] = ???

// --- UserStore Service (provided, no need to implement) ---

trait UserStore:
  def getAll: ZIO[Any, Nothing, List[UserResponse]]
  def getById(id: String): ZIO[Any, Nothing, Option[UserResponse]]
  def create(name: String, email: String): ZIO[Any, Nothing, UserResponse]

object UserStore:
  def getAll: ZIO[UserStore, Nothing, List[UserResponse]] =
    ZIO.serviceWithZIO[UserStore](_.getAll)

  def getById(id: String): ZIO[UserStore, Nothing, Option[UserResponse]] =
    ZIO.serviceWithZIO[UserStore](_.getById(id))

  def create(name: String, email: String): ZIO[UserStore, Nothing, UserResponse] =
    ZIO.serviceWithZIO[UserStore](_.create(name, email))

  /** In-memory implementation */
  val inMemory: ZLayer[Any, Nothing, UserStore] = ZLayer {
    for ref <- Ref.make(Map.empty[String, UserResponse])
    yield new UserStore:
      def getAll: ZIO[Any, Nothing, List[UserResponse]] =
        ref.get.map(_.values.toList)

      def getById(id: String): ZIO[Any, Nothing, Option[UserResponse]] =
        ref.get.map(_.get(id))

      def create(name: String, email: String): ZIO[Any, Nothing, UserResponse] =
        for
          id   <- Random.nextUUID.map(_.toString.take(8))
          user  = UserResponse(id, name, email)
          _    <- ref.update(_ + (id -> user))
        yield user
  }

// --- Routes ---

object UserRoutes:

  /**
   * Define the application routes:
   *
   * GET  /users       -> return all users as JSON array
   * GET  /users/:id   -> return user by ID, or 404 with ErrorResponse
   * POST /users       -> create user from JSON body, return 201 with created user
   *
   * Hint: use `handler { ... }` and pattern match on Method/Path.
   */
  def routes: Routes[UserStore, Nothing] = ???

// --- Middleware ---

object AppMiddleware:

  /**
   * Create a middleware that adds a "X-Request-Id" header to every response.
   * Generate a unique ID for each request using Random.nextUUID.
   */
  def requestId: Middleware[Any] = ???

// --- Main App (for running locally, not tested) ---

object HttpMain extends ZIOAppDefault:
  def run =
    Server
      .serve(UserRoutes.routes)
      .provide(
        Server.default,
        UserStore.inMemory
      )
