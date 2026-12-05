plugins {
    id("buildlogic.java-library-conventions")
}

dependencies {
    implementation("io.temporal:temporal-sdk:1.41.1")
    runtimeOnly("ch.qos.logback:logback-classic:1.5.18")
    testImplementation("io.temporal:temporal-testing:1.41.1")
}

tasks.register<JavaExec>("runWorker") {
    group = "application"
    description = "Run the Temporal worker"
    classpath = sourceSets["main"].runtimeClasspath
    mainClass = "helloworkflow.greet.SayHelloWorker"
}

tasks.register<JavaExec>("runStarter") {
    group = "application"
    description = "Run the Temporal starter"
    classpath = sourceSets["main"].runtimeClasspath
    mainClass = "helloworkflow.greet.Starter"
}