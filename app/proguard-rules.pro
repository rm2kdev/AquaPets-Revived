# Aqua Pets Revived — release ProGuard rules
#
# Release builds currently set minifyEnabled false in app/build.gradle.
# Add keep rules here if minification is enabled later.

-keep class com.bionicpanda.aquapets.** { *; }
-keep class org.anddev.andengine.** { *; }
