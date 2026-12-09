pluginManagement {
    repositories {
        gradlePluginPortal()
        // Plugin dependencies (commons-io, kotlin-stdlib, ...) live on Maven Central;
        // the Plugin Portal no longer reliably redirects there.
        mavenCentral()
    }
}

rootProject.name = "keycloak-bulkgate-sms-authenticator"
