import org.gradle.api.tasks.testing.logging.TestLogEvent.STARTED
import org.gradle.api.tasks.testing.logging.TestLogEvent.FAILED
import org.gradle.api.tasks.testing.logging.TestLogEvent.PASSED
import org.gradle.api.tasks.testing.logging.TestLogEvent.SKIPPED

plugins {
  java
  application
  id("io.freefair.lombok") version "9.0.0"
}

group = "com.nova"
version = "1.0-SNAPSHOT"

java {
  toolchain {
    languageVersion.set(JavaLanguageVersion.of(24))
  }
}

val vertxVersion = "5.0.4"

val mainVerticleName = "com.sp.demo.MainVerticle"
val launcherClassName = "io.vertx.launcher.application.VertxApplication"

application {
  mainClass.set(launcherClassName)
}

repositories {
  mavenCentral()
}

dependencies {
  implementation(platform("io.vertx:vertx-stack-depchain:$vertxVersion"))
  implementation("io.vertx:vertx-core")
  implementation("io.vertx:vertx-launcher-application")
  implementation("io.vertx:vertx-rx-java3")

  implementation("org.slf4j:slf4j-api:2.0.17")
  implementation("org.slf4j:jul-to-slf4j:2.0.17")
  implementation("ch.qos.logback:logback-classic:1.5.19")

  runtimeOnly("io.netty:netty-resolver-dns-native-macos::osx-aarch_64")

  testImplementation(platform("org.junit:junit-bom:5.10.0"))
  testImplementation("org.junit.jupiter:junit-jupiter")
  testImplementation("io.vertx:vertx-junit5-rx-java3")
  testImplementation("org.assertj:assertj-core:3.27.6")

  testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
  useJUnitPlatform()
}

tasks.withType<JavaExec> {
  args = listOf(mainVerticleName)
  jvmArgs = listOf(
    "--enable-native-access=ALL-UNNAMED",
    "--sun-misc-unsafe-memory-access=allow"
  )
}

tasks.withType<Test> {
  useJUnitPlatform()
  testLogging {
    events = setOf(STARTED, PASSED, SKIPPED, FAILED)
  }
  jvmArgs = listOf(
    "--enable-native-access=ALL-UNNAMED",
    "--sun-misc-unsafe-memory-access=allow"
  )
}
