plugins {
    bluemap.implementation
    bluemap.modrinth
    bluemap.hangar
}

val supportedMinecraftVersions = listOf(
    "26.1.1", "26.1.2",
    "26.2",
    "26.3",
    "26.4"
)

val paper263 = providers.gradleProperty("paper26.3").isPresent
val paper264 = providers.gradleProperty("paper26.4").isPresent
require(!(paper263 && paper264)) { "Choose a single Paper build target" }
val apiVersion = when {
    paper264 -> "26.4"
    paper263 -> "26.3"
    else -> "26.1.1"
}
val paperVersion = when {
    paper264 -> "26.4.build.58-alpha"
    paper263 -> "26.3.build.26-alpha"
    else -> "26.1.1.build.29-alpha"
}

dependencies {
    api ( project( ":common" ) ) {
        exclude( group = "com.google.code.gson", module = "gson" )
        exclude( group = "net.kyori", module = "adventure-api" )
        exclude( group = "net.kyori", module = "option" )
    }

    shadow ("io.papermc.paper:paper-api:$paperVersion")
    api ( libs.bstats.bukkit )
    api ( libs.bluecommands.brigadier ) {
        exclude ( group = "com.mojang", module = "brigadier" )
    }
}

tasks.shadowJar {

    // exclude libraries added via plugin.yml
    dependencies {
        exclude( dependency ( libs.flow.math.get() ) )
    }

    // airlift
    relocate ("io.airlift", "de.bluecolored.shadow.airlift")

    // caffeine
    relocate ("com.github.benmanes.caffeine", "de.bluecolored.shadow.caffeine")
    relocate ("org.checkerframework", "de.bluecolored.shadow.checkerframework")
    relocate ("com.google.errorprone", "de.bluecolored.shadow.errorprone")

    // dbcp2
    relocate ("org.apache.commons", "de.bluecolored.shadow.apache.commons")

    // configurate
    relocate ("org.spongepowered.configurate", "de.bluecolored.shadow.configurate")
    relocate ("com.typesafe.config", "de.bluecolored.shadow.typesafe.config")
    relocate ("io.leangen.geantyref", "de.bluecolored.shadow.geantyref")

    // lz4
    relocate ("net.jpountz", "de.bluecolored.shadow.jpountz")

    // bstats
    relocate ("org.bstats", "de.bluecolored.shadow.bstats")

    // not correctly relocated and not needed -> exclude
    exclude(
        "META-INF/services/org.spongepowered.configurate*"
    )

}

tasks.processResources {
    val resourceProperties = mapOf(
        "version" to project.version.toString(),
        "api_version" to apiVersion,
        "flow_math_version" to libs.flow.math.get().version!!
    )
    inputs.properties(resourceProperties)

    from("src/main/resources") {
        include("plugin.yml")
        duplicatesStrategy = DuplicatesStrategy.INCLUDE

        expand(resourceProperties)
    }
}

modrinth {
    loaders.addAll("paper", "purpur", "folia")
    gameVersions.addAll(supportedMinecraftVersions)
}

hangarPublish {
    publications.named("bluemap") {
        platforms.paper {
            platformVersions = supportedMinecraftVersions
        }
    }
}

tasks.register("verifyPaperApi") {
    doLast {
        val api = configurations.compileClasspath.get().resolvedConfiguration.resolvedArtifacts.single {
            it.moduleVersion.id.group == "io.papermc.paper" && it.name == "paper-api"
        }
        check(api.moduleVersion.id.version == paperVersion) {
            "Expected paper-api:$paperVersion, resolved ${api.moduleVersion.id}"
        }
        logger.lifecycle("paper-api:jar:${api.moduleVersion.id.version}")
    }
}
