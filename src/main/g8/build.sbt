val scala3Version = "3.7.4"

ThisBuild / organization := "com.example"

lazy val root = (project in file(".")).
  settings(
    name := "scala3-seed",

    scalaVersion := scala3Version,

    scalacOptions ++= Seq(
      "-unchecked",
      "-feature", // Emit warning and location for usages of features that should be imported explicitly.
      "-deprecation", // Emit warning and location for usages of deprecated APIs.
      "-encoding",
      "utf-8", // Specify character encoding used by source files.
      "-explaintypes", // Explain type errors in more detail.
      "-Wunused:all"
    )
  )

Global / onChangedBuildSource := ReloadOnSourceChanges

scalafmtOnCompile := true
scalafixOnCompile := true
semanticdbEnabled := true