scalaVersion := "3.10.1"
scalafmtOnCompile := true

libraryDependencies ++= Seq(
  "co.fs2"                 %% "fs2-io"            % "3.16.0",
  "io.circe"               %% "circe-core"        % "0.14.17",
  "io.circe"               %% "circe-parser"      % "0.14.17",
  "io.github.kitlangton"   %% "neotype"           % "0.7.2",
  "io.github.kitlangton"   %% "neotype-circe"     % "0.7.2",
  "net.sigusr"             %% "fs2-mqtt"          % "1.0.1",
  "is.cir"                 %% "ciris"             % "3.15.2",
  "org.legogroup"          %% "woof-core"         % "0.9.0",
  "org.scalameta"          %% "munit"             % "1.3.7" % Test,
  "org.typelevel"          %% "munit-cats-effect" % "2.2.1" % Test,
  "com.softwaremill.diffx" %% "diffx-munit"       % "0.9.0" % Test,
  compilerPlugin("com.github.ghik" % "zerowaste" % "1.1.0" `cross` CrossVersion.full)
)

Compile / run / fork := true

enablePlugins(BuildInfoPlugin)
buildInfoKeys := Seq[BuildInfoKey](
  version,
  organizationName,
  BuildInfoKey.map(homepage) { case (k, v) => k -> v.fold("")(_.toString) },
  BuildInfoKey(Test / resourceDirectory)
)
buildInfoPackage := "rpimon"

assembly / assemblyOutputPath := baseDirectory.value / "target" / "rpimon.jar"

enablePlugins(AutomateHeaderPlugin)
organization := "rpimon"
organizationName := "github.com/2m/rpimon/contributors"
startYear := Some(2024)
licenses += ("Apache-2.0", uri("http://www.apache.org/licenses/LICENSE-2.0"))
homepage := Some(uri("https://github.com/2m/rpimon"))

enablePlugins(SnapshotsPlugin)
snapshotsPackageName := buildInfoPackage.value
snapshotsIntegrations += SnapshotIntegration.MUnit
