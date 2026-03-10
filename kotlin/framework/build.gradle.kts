plugins { kotlin("jvm") version "2.0.20"; application }
repositories { mavenCentral() }
dependencies { implementation("io.ktor:ktor-server-netty:2.3.12"); implementation("io.ktor:ktor-server-core:2.3.12") }
application { mainClass.set("MainKt") }
