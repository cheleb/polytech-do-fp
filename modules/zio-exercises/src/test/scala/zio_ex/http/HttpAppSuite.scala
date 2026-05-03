package zio_ex.http

import zio.*
import zio.json.*
import zio.http.*
import zio.test.*
import zio.test.Assertion.*

object HttpAppSuite extends ZIOSpecDefault:

  given JsonDecoder[UserResponse] = DeriveJsonDecoder.gen[UserResponse]
  given JsonDecoder[ErrorResponse] = DeriveJsonDecoder.gen[ErrorResponse]
  given JsonEncoder[CreateUserRequest] = DeriveJsonEncoder.gen[CreateUserRequest]

  val routes = UserRoutes.routes

  private def url(path: String): URL = URL.decode(path).toOption.get

  def spec = suite("Exercise 11: ZIO HTTP")(
    test("GET /users returns empty list initially") {
      for
        response <- routes.runZIO(Request.get(url("/users")))
        body     <- response.body.asString
      yield assertTrue(
        response.status == Status.Ok,
        body == "[]"
      )
    },
    test("POST /users creates a user") {
      val req = Request
        .post(
          url("/users"),
          Body.fromString(CreateUserRequest("Alice", "alice@example.com").toJson)
        )
        .addHeader(Header.ContentType(MediaType.application.json))
      for
        response <- routes.runZIO(req)
        body     <- response.body.asString
        user      = body.fromJson[UserResponse]
      yield assertTrue(
        response.status == Status.Created,
        user.isRight,
        user.toOption.get.name == "Alice",
        user.toOption.get.email == "alice@example.com"
      )
    },
    test("GET /users/:id returns 404 for missing user") {
      for
        response <- routes.runZIO(Request.get(url("/users/missing")))
      yield assertTrue(response.status == Status.NotFound)
    },
    test("GET /users/:id returns created user") {
      val createReq = Request
        .post(
          url("/users"),
          Body.fromString(CreateUserRequest("Bob", "bob@test.com").toJson)
        )
        .addHeader(Header.ContentType(MediaType.application.json))
      for
        createResp <- routes.runZIO(createReq)
        createBody <- createResp.body.asString
        created     = createBody.fromJson[UserResponse].toOption.get
        getResp    <- routes.runZIO(Request.get(url(s"/users/${created.id}")))
        getBody    <- getResp.body.asString
        fetched     = getBody.fromJson[UserResponse]
      yield assertTrue(
        getResp.status == Status.Ok,
        fetched == Right(created)
      )
    },
    test("GET /users returns all created users") {
      val create1 = Request
        .post(
          url("/users"),
          Body.fromString(CreateUserRequest("U1", "u1@t.com").toJson)
        )
        .addHeader(Header.ContentType(MediaType.application.json))
      val create2 = Request
        .post(
          url("/users"),
          Body.fromString(CreateUserRequest("U2", "u2@t.com").toJson)
        )
        .addHeader(Header.ContentType(MediaType.application.json))
      for
        _        <- routes.runZIO(create1)
        _        <- routes.runZIO(create2)
        response <- routes.runZIO(Request.get(url("/users")))
        body     <- response.body.asString
        users     = body.fromJson[List[UserResponse]]
      yield assertTrue(
        response.status == Status.Ok,
        users.isRight,
        users.toOption.get.size == 2
      )
    }
  ).provide(UserStore.inMemory, Scope.default)
