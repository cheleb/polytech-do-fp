package zio_ex.services

import zio.*

/**
 * Exercise 8: ZIO Services & Layers
 *
 * Learn the ZIO service pattern: define services as traits,
 * provide implementations via ZLayer, and compose them.
 *
 * Key concepts:
 *   - Service trait + companion object with accessor methods
 *   - ZLayer for dependency injection
 *   - Live vs Test implementations
 *   - Layer composition with >>> and ++
 *
 * Instructions:
 *   - Define the service traits and their accessor methods.
 *   - Implement the Live and InMemory variants.
 *   - Wire the layers in the companion objects.
 */

// --- Domain ---

case class User(id: String, name: String, email: String)

// --- UserRepository Service ---

trait UserRepository:
  def findById(id: String): ZIO[Any, Option[Nothing], User]
  def save(user: User): ZIO[Any, Nothing, Unit]
  def delete(id: String): ZIO[Any, Option[Nothing], Unit]
  def findAll: ZIO[Any, Nothing, List[User]]

object UserRepository:

  /** Accessor: find a user by ID */
  def findById(id: String): ZIO[UserRepository, Option[Nothing], User] = ???

  /** Accessor: save a user */
  def save(user: User): ZIO[UserRepository, Nothing, Unit] = ???

  /** Accessor: delete a user by ID */
  def delete(id: String): ZIO[UserRepository, Option[Nothing], Unit] = ???

  /** Accessor: get all users */
  def findAll: ZIO[UserRepository, Nothing, List[User]] = ???

  /** In-memory implementation using a Ref */
  def inMemory: ZLayer[Any, Nothing, UserRepository] = ???

// --- EmailService ---

trait EmailService:
  def sendWelcome(user: User): ZIO[Any, Nothing, Unit]
  def sendNotification(email: String, message: String): ZIO[Any, Nothing, Unit]

object EmailService:

  /** Accessor: send welcome email */
  def sendWelcome(user: User): ZIO[EmailService, Nothing, Unit] = ???

  /** Accessor: send notification */
  def sendNotification(email: String, message: String): ZIO[EmailService, Nothing, Unit] = ???

  /** 
   * Test implementation that logs sent emails to a Ref for verification.
   * Returns both the layer and access to the log.
   */
  def test: ZLayer[Any, Nothing, EmailService & EmailLog] = ???

// --- EmailLog (for testing) ---

trait EmailLog:
  def sentEmails: ZIO[Any, Nothing, List[String]]

object EmailLog:
  def sentEmails: ZIO[EmailLog, Nothing, List[String]] = ???

// --- Application logic (composes services) ---

object UserRegistration:

  /**
   * Register a new user:
   * 1. Save the user to the repository
   * 2. Send a welcome email
   * 
   * Returns the saved user.
   */
  def register(user: User): ZIO[UserRepository & EmailService, Nothing, User] = ???
