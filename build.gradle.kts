plugins {
    `java-library`
    signing

    alias(libs.plugins.spotless)
    alias(libs.plugins.publish)
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(17))
}

group = "com.intellectualsites.paster"
version = "1.1.10-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    compileOnly(libs.gson)
    compileOnly(libs.guava)
    compileOnly(libs.findbugs)
}

spotless {
    java {
        licenseHeaderFile(rootProject.file("HEADER.txt"))
        target("src/**/*.java")
        endWithNewline()
        trimTrailingWhitespace()
        removeUnusedImports()
    }
}

tasks {
    compileJava {
        options.encoding = "UTF-8"
        options.release.set(17)
    }

    javadoc {
        val opt = options as StandardJavadocDocletOptions
        opt.links("https://javadoc.io/doc/com.google.code.findbugs/jsr305/3.0.2/")
        opt.noTimestamp()
    }
}

signing {
    if (!project.hasProperty("skip.signing") && !version.toString().endsWith("-SNAPSHOT")) {
        useInMemoryPgpKeys(
                providers.gradleProperty("signingKey").orNull,
                providers.gradleProperty("signingPassword").orNull
        )
        sign(publishing.publications)
    }
}

mavenPublishing {
    coordinates(
            groupId = "$group",
            artifactId = project.name,
            version = "${project.version}",
    )

    pom {
        name.set(project.name)
        description.set("A library focused on collecting and assembling debug data provided from the jvm as json.")
        url.set("https://github.com/IntellectualSites/Paster")

        licenses {
            license {
                name.set("GNU General Public License, Version 3.0")
                url.set("https://www.gnu.org/licenses/gpl-3.0.html")
                distribution.set("repo")
            }
        }

        developers {
            developer {
                id.set("Sauilitired")
                name.set("Alexander Söderberg")
                organization.set("IntellectualSites")
                organizationUrl.set("https://github.com/IntellectualSites/")
            }
            developer {
                id.set("NotMyFault")
                name.set("Alexander Brandes")
                organization.set("IntellectualSites")
                email.set("contact(at)notmyfault.dev")
            }
            developer {
                id.set("SirYwell")
                name.set("Hannes Greule")
                organization.set("IntellectualSites")
                organizationUrl.set("https://github.com/IntellectualSites/")
            }
            developer {
                id.set("dordsor21")
                name.set("dordsor21")
                organization.set("IntellectualSites")
                organizationUrl.set("https://github.com/IntellectualSites/")
            }
        }

        scm {
            url.set("https://github.com/IntellectualSites/Paster")
            connection.set("scm:git:https://github.com/IntellectualSites/Paster.git")
            developerConnection.set("scm:git:git@github.com:IntellectualSites/Paster.git")
            tag.set("${project.version}")
        }

        issueManagement {
            system.set("GitHub")
            url.set("https://github.com/IntellectualSites/Paster/issues")
        }
    }

    publishToMavenCentral()
}
