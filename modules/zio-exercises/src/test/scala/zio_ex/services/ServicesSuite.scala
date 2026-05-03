package zio_ex.services

import zio.*
import zio.test.*
import zio.test.Assertion.*

object ServicesSuite extends ZIOSpecDefault:

  val testUser = User("1", "Alice", "alice@example.com")
  val testUser2 = User("2", "Bob", "bob@example.com")

  def spec = suite("Exercise 8: ZIO Services & Layers")(
    suite("UserRepository")(
      test("save and findById") {
        for
          _    <- UserRepository.save(testUser)
          user <- UserRepository.findById("1")
        yield assertTrue(user == testUser)
      },
      test("findById returns None for missing user") {
        for result <- UserRepository.findById("missing").exit
        yield assertTrue(result.isFailure)
      },
      test("save and findAll") {
        for
          _     <- UserRepository.save(testUser)
          _     <- UserRepository.save(testUser2)
          users <- UserRepository.findAll
        yield assertTrue(users.toSet == Set(testUser, testUser2))
      },
      test("delete removes user") {
        for
          _      <- UserRepository.save(testUser)
          _      <- UserRepository.delete("1")
          result <- UserRepository.findById("1").exit
        yield assertTrue(result.isFailure)
      },
      test("delete fails for missing user") {
        for result <- UserRepository.delete("missing").exit
        yield assertTrue(result.isFailure)
      }
    ).provide(UserRepository.inMemory),
    suite("UserRegistration")(
      test("register saves user and sends welcome email") {
        for
          user   <- UserRegistration.register(testUser)
          found  <- UserRepository.findById("1")
          emails <- EmailLog.sentEmails
        yield assertTrue(
          user == testUser,
          found == testUser,
          emails.nonEmpty
        )
      }
    ).provide(UserRepository.inMemory, EmailService.test)
  )
