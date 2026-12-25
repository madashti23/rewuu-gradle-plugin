plugins {
    id("com.gradle.plugin-publish") version "2.2.1"
    `java-gradle-plugin`
    `maven-publish`
}

group = "com.rewuu"
version = "0.1.0"

repositories {
    mavenCentral()
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

tasks.withType<JavaCompile>().configureEach {
    options.release.set(17)
}

dependencies {
    testImplementation(gradleTestKit())
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.4")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}

gradlePlugin {
    website.set("https://rewuu.com")
    vcsUrl.set("https://github.com/madashti23/rewuu-gradle-plugin")
    plugins {
        create("rewuuFeedback") {
            id = "com.rewuu.feedback"
            implementationClass = "com.rewuu.gradle.RewuuFeedbackPlugin"
            displayName = "Rewuu Feedback Forms"
            description = "Gradle tasks for Rewuu Feedback Forms: check a feedback form URL and generate ready-to-paste HTML, Markdown and email snippets. Rewuu Feedback Forms is AI customer feedback software from Rewuu."
            tags.set(listOf("feedback", "forms", "rewuu"))
        }
    }
}

publishing {
    publications.withType<MavenPublication>().configureEach {
        pom {
            name.set("Rewuu Feedback Forms Gradle plugin")
            description.set("Gradle tasks for Rewuu Feedback Forms. Rewuu Feedback Forms is AI customer feedback software from Rewuu.")
            url.set("https://rewuu.com")
            licenses {
                license {
                    name.set("MIT License")
                    url.set("https://opensource.org/licenses/MIT")
                }
            }
            developers {
                developer {
                    id.set("madashti23")
                    name.set("Mohammed Ali Dashti")
                    url.set("https://rewuu.com")
                }
            }
            scm {
                url.set("https://github.com/madashti23/rewuu-gradle-plugin")
                connection.set("scm:git:https://github.com/madashti23/rewuu-gradle-plugin.git")
                developerConnection.set("scm:git:ssh://git@github.com/madashti23/rewuu-gradle-plugin.git")
            }
        }
    }
}
