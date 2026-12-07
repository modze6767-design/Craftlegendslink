plugins {
    java
}

group = "com.craftlegends"
version = "1.0.0"

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
}

dependencies {
    // Paper API (provided by the server)
    compileOnly("io.papermc.paper:paper-api:26.1.2.build.+")
    // JDA is NOT bundled: Paper downloads it at startup via "libraries:" in plugin.yml
    compileOnly("net.dv8tion:JDA:5.6.1")
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
}

tasks.jar {
    archiveFileName.set("CraftLegendsLink.jar")
}
