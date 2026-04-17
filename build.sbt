ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "3.8.3"

lazy val root = (project in file("."))
  .settings(
    name := "FP Course"
  )

// TODO: Neue Version oder eine alternative finden
// addCompilerPlugin("org.typelevel" %% "kind-projector" % "0.11.3" cross CrossVersion.full)

libraryDependencies += "org.typelevel" %% "cats-core" % "2.13.0"
libraryDependencies += "org.typelevel" %% "cats-laws" % "2.13.0"
libraryDependencies += "org.typelevel" %% "discipline-core" % "1.7.0"
libraryDependencies += "org.typelevel" %% "discipline-scalatest" % "2.3.0"
libraryDependencies += "org.scalatest" %% "scalatest" % "3.2.20"