# Paster

Creates the "debugpaste" of [PlotSquared](https://github.com/IntellectualSites/PlotSquared), [FastAsyncWorldEdit](https://github.com/IntellectualSites/FastAsyncWorldEdit) and [FastAsyncVoxelSniper](https://github.com/IntellectualSites/fastasyncvoxelsniper).

## What is uploaded

- Server and plugin information, provided by the plugin
- Java version, JVM flags, memory, garbage collectors and uptime
- Operating system, CPU load, RAM, swap, disk space, default language and encoding
- `latest.log` and the configuration files the plugin adds. Files longer than 2000 lines are shortened to the first 500 and last 1500.

## Privacy

**Anyone with the link can view a paste.**

- IP addresses are removed from logs and JVM flags, but not from configuration files.
- Values of JVM flags that look like a password, token, secret or key are hidden.
- Player names, UUIDs, chat and commands in the log are not removed.

## Add Paster to your project

Requires Java 17 or newer. Releases are published to Maven Central, snapshots to `https://central.sonatype.com/repository/maven-snapshots/`.

```kotlin
repositories {
    mavenCentral()
}

dependencies {
    implementation("com.intellectualsites.paster:Paster:VERSION")
}
```
You need to shade Paster into your software by either using maven shade or gradle shadow.

## Test locally

Start the server with `-Dpaster.url=http://localhost:8080` to upload to a local [PasteService](https://github.com/IntellectualSites/PasteService).
