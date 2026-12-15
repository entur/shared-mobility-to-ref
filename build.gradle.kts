import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

buildscript {
    configurations.classpath {
        resolutionStrategy.eachDependency {
            if (requested.group == "com.fasterxml.jackson.core" && requested.name in setOf("jackson-core", "jackson-databind")) {
                useVersion("2.22.4")
            }
            if (requested.group == "com.github.jknack" && requested.name == "handlebars") {
                useVersion("4.5.8")
            }
            if (requested.group == "com.google.guava" && requested.name == "guava") {
                useVersion("33.7.2-jre")
            }
        }
    }
}

plugins {
    idea
    id("org.springframework.boot") version "4.1.2"
    id("io.spring.dependency-management") version "1.1.7"
    kotlin("jvm") version "2.4.21"
    kotlin("plugin.spring") version "2.4.21"
    id("org.jlleitschuh.gradle.ktlint") version "15.0.1"
    id("org.openapi.generator") version "7.26.0"
}

group = "no.entur"

java {
    sourceCompatibility = JavaVersion.VERSION_25
}

repositories {
    val artifactoryUser =
        providers.gradleProperty("entur_artifactory_user").getOrElse(
            System.getenv("ARTIFACTORY") ?: System.getenv("ARTIFACTORY_AUTH_USER"),
        )
    val artifactoryPassword =
        providers.gradleProperty("entur_artifactory_password").getOrElse(
            System.getenv("ARTIFACTORY_PASSWORD") ?: System.getenv("ARTIFACTORY_AUTH_TOKEN"),
        )
    println("Artifactory user: $artifactoryUser")

    mavenCentral()
    // Entur Artifactory internal release
    maven {
        url = uri("https://entur2.jfrog.io/entur2/entur-release-standard")
        credentials {
            username = artifactoryUser
            password = artifactoryPassword
        }
    }
}

dependencyManagement {
    imports {
        mavenBom("com.google.cloud:spring-cloud-gcp-dependencies:8.3.0")
        mavenBom("org.springframework.cloud:spring-cloud-dependencies:2025.1.4")
    }
    dependencies {
        dependency("com.fasterxml.jackson.core:jackson-core:2.22.4")
        dependency("com.fasterxml.jackson.core:jackson-databind:2.22.4")
        dependency("com.github.jknack:handlebars:4.5.8")
        dependency("com.google.guava:guava:33.7.2-jre")
    }
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-actuator")
    implementation("org.springframework.boot:spring-boot-starter-webmvc")
    implementation("org.springframework.boot:spring-boot-starter-webservices")
    implementation("org.springframework.cloud:spring-cloud-starter-openfeign")
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin")
    implementation("io.github.openfeign:feign-httpclient:13.17")
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:3.2.0")
    implementation("com.fasterxml.jackson.core:jackson-annotations:2.22")
    // Security
    implementation("org.entur.auth.client:oidc-client-spring-boot:3.0.4")
    runtimeOnly("io.micrometer:micrometer-registry-prometheus")
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.springframework.security:spring-security-test")
    testImplementation("io.kotest:kotest-property:6.2.6")
    testImplementation("io.kotest:kotest-assertions-core:6.2.6")
    testImplementation("io.mockk:mockk:1.14.11")
}

tasks.withType<KotlinCompile> {
    compilerOptions {
        freeCompilerArgs.add("-Xjsr305=strict")
        freeCompilerArgs.add("-Xannotation-default-target=param-property")
        jvmTarget.set(JvmTarget.JVM_25)
    }
}

val generatedSources = file("$projectDir/build/generated-sources")

sourceSets.main { kotlin.srcDir(generatedSources) }
val swaggerSpecLocation = "$projectDir/src/main/resources/swagger-spec"
val modelPackageTomp150 = "no.entur.shared.mobility.to.ref.tomp150.dto"
val apiPackageTomp150 = "no.entur.shared.mobility.to.ref.tomp150.controller"
val modelPackageTomp160 = "no.entur.shared.mobility.to.ref.tomp160.dto"
val apiPackageTomp160 = "no.entur.shared.mobility.to.ref.tomp160.controller"

val modelPackageTomp150Directory = file("$projectDir/src/main/kotlin/" + modelPackageTomp150.replace('.', '/'))
val modelPackageTomp160Directory = file("$projectDir/src/main/kotlin/" + modelPackageTomp160.replace('.', '/'))

ktlint {
    version = "2.0.0"
    debug = true
    verbose = true
    println(generatedSources.path)
    println(modelPackageTomp150Directory.path)
    println(modelPackageTomp160Directory.path)
    filter {
        exclude {
            it.file.path.contains(generatedSources.path) ||
                it.file.path.contains(modelPackageTomp150Directory.path) ||
                it.file.path.contains(modelPackageTomp160Directory.path)
        }
    }
}

val configOptionsTomp =
    mapOf(
        "apiSuffix" to "",
        "useSpringBoot3" to "true",
        "useTags" to "true",
        "beanQualifiers" to "true",
        "interfaceOnly" to "true",
        "requestMappingMode" to "api_interface",
        "enumPropertyNaming" to "UPPERCASE",
        "sourceFolder" to "",
    )
tasks.register<org.openapitools.generator.gradle.plugin.tasks.GenerateTask>("buildTomp150") {
    generatorName.set("kotlin-spring")
    outputDir.set("$generatedSources")
    inputSpec.set("$swaggerSpecLocation/TOMP-API.1.5.yaml")
    version.set("v1")
    modelPackage.set(modelPackageTomp150)
    apiPackage.set(apiPackageTomp150)
    globalProperties.set(
        mapOf(
            "apis" to "Booking,BookingOptional,General,OperatorInformation,Payment,Planning,Support,TripExecution",
            "apiTests" to "false",
        ),
    )
    configOptions.set(configOptionsTomp)
}

tasks.register<org.openapitools.generator.gradle.plugin.tasks.GenerateTask>("buildTomp160") {
    generatorName.set("kotlin-spring")
    outputDir.set("$generatedSources")
    inputSpec.set("$swaggerSpecLocation/TOMP-API.1.6.yaml")
    version.set("v1")
    modelPackage.set(modelPackageTomp160)
    apiPackage.set(apiPackageTomp160)
    globalProperties.set(
        mapOf(
            "apis" to "Booking,BookingOptional,General,OperatorInformation,Payment,Planning,Support,TripExecution,CustomerManagement",
            "apiTests" to "false",
        ),
    )
    configOptions.set(configOptionsTomp)
}

val modelGlobalProps = mapOf("models" to "", "modelDocs" to "false", "modelTests" to "false")

tasks.register<org.openapitools.generator.gradle.plugin.tasks.GenerateTask>("buildTomp150Models") {
    generatorName.set("kotlin-spring")
    outputDir.set("$projectDir/src/main/kotlin")
    inputSpec.set("$swaggerSpecLocation/TOMP-API.1.5.yaml")
    modelPackage.set(modelPackageTomp150)
    globalProperties.set(modelGlobalProps)
    configOptions.set(configOptionsTomp)
}

tasks.register<org.openapitools.generator.gradle.plugin.tasks.GenerateTask>("buildTomp160Models") {
    generatorName.set("kotlin-spring")
    outputDir.set("$projectDir/src/main/kotlin")
    inputSpec.set("$swaggerSpecLocation/TOMP-API.1.6.yaml")
    modelPackage.set(modelPackageTomp160)
    globalProperties.set(modelGlobalProps)
    configOptions.set(configOptionsTomp)
}

tasks.withType<Test> {
    useJUnitPlatform()
}

tasks.register("codegen") {
    dependsOn(":buildTomp150Models", ":buildTomp160Models", ":buildTomp150", ":buildTomp160")
}

tasks.named("runKtlintFormatOverMainSourceSet") {
    dependsOn(":codegen")
}
tasks.named("runKtlintFormatOverTestSourceSet") {
    dependsOn(":codegen")
}
tasks.named("runKtlintCheckOverMainSourceSet") {
    dependsOn("runKtlintFormatOverMainSourceSet")
}
tasks.named("runKtlintCheckOverTestSourceSet") {
    dependsOn("runKtlintFormatOverTestSourceSet")
}
tasks.named("runKtlintCheckOverKotlinScripts") {
    dependsOn("runKtlintFormatOverKotlinScripts")
}

tasks.named("compileKotlin") {
    dependsOn(":codegen")
}

tasks.register("fetchSecrets") {
    group = "setup"

    doLast {
        // Define project ID
        val projectId = "ent-shmotoref-dev"

        // Function to run shell commands and return output
        fun runCommand(command: String): String {
            val ex =
                providers
                    .exec {
                        // Corrected commandLine configuration
                        commandLine =
                            if (System.getProperty("os.name").lowercase().contains("windows")) {
                                listOf("cmd", "/c", command)
                            } else {
                                listOf("sh", "-c", command)
                            }
                    }
            ex.result.get().assertNormalExitValue() // Ensure the command ran without errors
            return ex.standardOutput.asText
                .get()
                .trim()
        }

        // Fetch secrets using gcloud commands
        val clientId =
            runCommand("""gcloud secrets versions access latest --secret=MNG_AUTH0_INT_CLIENT_ID --project="$projectId"""")
        val clientSecret =
            runCommand("""gcloud secrets versions access latest --secret=MNG_AUTH0_INT_CLIENT_SECRET --project="$projectId"""")

        // Store fetched secrets in extra properties
        project.extensions.extraProperties.set("MNG_AUTH0_INT_CLIENT_ID", clientId)
        project.extensions.extraProperties.set("MNG_AUTH0_INT_CLIENT_SECRET", clientSecret)
    }
}

tasks.register<Exec>("dockerBuild") {
    dependsOn("assemble") // Sikrer at applikasjonen er bygget før Docker-image bygges
    group = "docker"
    description = "Builds the Docker image."

    // Docker build-kommandoen
    commandLine("docker", "build", "-t", "shared-mobility-to-ref-0.0.1:latest", ".")
    doLast {
        println("Docker image has been built successfully.")
    }
}

tasks.register<Exec>("run") {
    dependsOn("dockerBuild", "fetchSecrets")

    group = "application"
    description = "Runs the Docker container."

    doFirst {
        println("Running the application with fetched secrets and Docker...")

        // Retrieve the dynamically fetched secrets
        val clientId = project.extra["MNG_AUTH0_INT_CLIENT_ID"] as String
        val clientSecret = project.extra["MNG_AUTH0_INT_CLIENT_SECRET"] as String

        // Define the container name
        val containerName = "shared-mobility-to-ref"

        // Stop and remove any existing container with the same name
        val existingContainerId =
            providers
                .exec {
                    commandLine("docker", "ps", "-q", "--filter", "name=^$containerName$")
                }.standardOutput.asText
        if (existingContainerId.get().trim().isNotEmpty()) {
            println("Stopping existing container $containerName with id ${existingContainerId.get()}...")
            providers
                .exec {
                    commandLine("docker", "stop", existingContainerId.get())
                }.result
                .get()
        }

        // Set the command to run the new Docker container
        commandLine(
            "docker",
            "run",
            "--name",
            "shared-mobility-to-ref",
            "--rm",
            "-p",
            "8080:8080",
            "-e",
            "APP_ENV=local",
            "-e",
            "MNG_AUTH0_INT_CLIENT_ID=$clientId",
            "-e",
            "MNG_AUTH0_INT_CLIENT_SECRET=$clientSecret",
            "shared-mobility-to-ref-0.0.1",
        )
    }
    // Set working directory to project directory
    workingDir = project.projectDir
}
