pluginManagement {
    repositories {
        gradlePluginPortal()
        // Plugin dependencies (commons-io, kotlin-stdlib, ...) live on Maven Central;
        // resolve them there directly instead of through the Plugin Portal's redirect.
        mavenCentral()
    }
}

rootProject.name = "keycloak-bulkgate-sms-authenticator"
