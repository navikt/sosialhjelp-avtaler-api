import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar

plugins {
    application
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.plugin.serialization)
    alias(libs.plugins.ktor)
    alias(libs.plugins.ktlint)
    alias(libs.plugins.version.catalog.update)
}

group = "no.nav.sosialhjelp"
version = "1.0.0"

buildscript {
    configurations.classpath {
        resolutionStrategy.force("org.codehaus.plexus:plexus-utils:4.3.0")
        resolutionStrategy.force("com.fasterxml.jackson.core:jackson-core:2.23.0")
        resolutionStrategy.force("com.google.guava:guava:33.7.2-jre")
        resolutionStrategy.force("org.apache.logging.log4j:log4j-core:2.26.1")
        resolutionStrategy.force("org.apache.logging.log4j:log4j-api:2.26.1")
    }
}

tasks.named<ShadowJar>("shadowJar") {
    mergeServiceFiles()
    isZip64 = true
    duplicatesStrategy = DuplicatesStrategy.INCLUDE
}

application {
    mainClass.set("no.nav.sosialhjelp.avtaler.ApplicationKt")

    val isDevelopment: Boolean = project.ext.has("development")
    applicationDefaultJvmArgs = listOf("-Dio.ktor.development=$isDevelopment")
}

repositories {
    mavenCentral()
}

dependencies {

    implementation(libs.konfig)

    implementation(libs.bundles.ktor.server)

    implementation(libs.bundles.ktor.client)

    implementation(libs.bundles.serialization)
    implementation(libs.fasterxml.jackson.bom)
    implementation(libs.jackson.bom)

    constraints {
        implementation("io.netty:netty-handler:4.2.22.Final") {
            because("Temporary override for GHSA-3qp7-7mw8-wx86/CVE-2026-44249 until upstream transitive dependencies are updated")
        }
    }

    implementation(platform(libs.koin.bom))
    implementation(libs.koin.ktor)
    implementation(libs.koin.logging)

    implementation(libs.bundles.logging)

    implementation(libs.bundles.database)

    implementation(libs.token.validation.ktor)
    implementation(libs.token.client.core)

    implementation(libs.signature.api.client.java)
    implementation("org.apache.httpcomponents.client5:httpclient5:5.6.6")
    implementation(libs.jaxb.api)

    implementation(platform(libs.libraries.bom))
    implementation(libs.google.cloud.secretmanager)

    implementation(libs.google.cloud.storage)

    implementation(libs.ktor.client.mock)
    implementation(libs.bundles.apache.poi)
    implementation(libs.opentelemetry.instrumentation.annotations)
    implementation(libs.micrometer.registry.prometheus)

    testImplementation(libs.bundles.test)
}
