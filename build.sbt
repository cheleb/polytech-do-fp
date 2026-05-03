val scala3Version = "3.8.3"
val zioVersion = "2.1.25"

ThisBuild / scalaVersion := scala3Version
ThisBuild / version := "0.1.0-SNAPSHOT"

lazy val root = project
  .in(file("."))
  .aggregate(fpBasics, zioExercises)
  .settings(
    name := "polytech-do-fp",
    publish / skip := true
  )

lazy val fpBasics = project
  .in(file("modules/fp-basics"))
  .settings(
    name := "fp-basics",
    libraryDependencies ++= Seq(
      "org.scalameta" %% "munit" % "1.3.0" % Test
    )
  )

lazy val zioExercises = project
  .in(file("modules/zio-exercises"))
  .settings(
    name := "zio-exercises",
    libraryDependencies ++= Seq(
      "dev.zio" %% "zio" % zioVersion,
      "dev.zio" %% "zio-streams" % zioVersion,
      "dev.zio" %% "zio-http" % "3.2.0",
      "dev.zio" %% "zio-json" % "0.7.36",
      "dev.zio" %% "zio-test" % zioVersion % Test,
      "dev.zio" %% "zio-test-sbt" % zioVersion % Test
    ),
    testFrameworks += new TestFramework("zio.test.sbt.ZTestFramework")
  )
