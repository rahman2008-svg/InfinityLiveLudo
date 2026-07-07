# Add project specific ProGuard rules here.
-keep class com.infinity.ludo.** { *; }
-keepclassmembers class * {
    @androidx.room.* <fields>;
}
