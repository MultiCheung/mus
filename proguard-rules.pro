# Hilt 规则
-keepattributes *Annotation*
-keepclassmembers class * {
    @dagger.hilt.android.lifecycle.HiltViewModel *;
}
-keep class dagger.hilt.** { *; }
-keep class * extends dagger.hilt.android.HiltAndroidApp
-keep @javax.inject.Inject class *
-keepclassmembers class * {
    @javax.inject.Inject *;
}

# Retrofit 规则
-keepattributes Signature
-keepattributes *Annotation*
-keep class retrofit2.** { *; }
-keepclasseswithmembers class * {
    @retrofit2.http.* <methods>;
}

# OkHttp 规则
-keep class okhttp3.** { *; }
-keep class okio.** { *; }

# Room 规则
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *
-keepclassmembers class * {
    @androidx.room.* *;
}

# Compose 规则
-keep class androidx.compose.runtime.** { *; }
-keep class androidx.compose.ui.** { *; }
-keep class androidx.compose.foundation.** { *; }
-keep class androidx.compose.material3.** { *; }

# Media3 规则
-keep class androidx.media3.** { *; }

# Kotlin 序列化规则
-keepattributes *Annotation*, InnerClasses
-keepclassmembers class **$serializer {
    *** INSTANCE;
}

# 数据类规则
-keepclassmembers class * implements kotlinx.serialization.Serializable {
    static **$serializer INSTANCE;
}

# 反射规则
-keepclassmembers class kotlin.reflect.jvm.internal.** {
    *;
}

# WebDAV 库规则
-keep class com.thegrizzlylabs.sardine-android.** { *; }

# 模型类规则（保留所有数据模型）
-keep class com.localmusicplayer.data.model.** { *; }

# 实体类规则
-keep @androidx.room.Entity class com.localmusicplayer.data.local.database.** { *; }

# 接口规则
-keep interface com.localmusicplayer.domain.repository.** { *; }

# 视图模型规则
-keep class com.localmusicplayer.presentation.viewmodel.** { *; }

# 保留所有枚举类
-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}

# 保留参数名称（用于反射）
-keepattributes RuntimeVisibleAnnotations, RuntimeVisibleParameterAnnotations

# 不混淆资源类
-keepclassmembers class **.R$* {
    public static <fields>;
}

# 保留本地方法
-keepclasseswithmembernames class * {
    native <methods>;
}

# 保留自定义视图
-keep public class * extends android.view.View {
    public <init>(android.content.Context);
    public <init>(android.content.Context, android.util.AttributeSet);
    public <init>(android.content.Context, android.util.AttributeSet, int);
    public void set*(...);
}

# 保留Parcelable实现
-keep class * implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator *;
}

# 保留Serializable实现
-keepclassmembers class * implements java.io.Serializable {
    static final long serialVersionUID;
    private static final java.io.ObjectStreamField[] serialPersistentFields;
    private void writeObject(java.io.ObjectOutputStream);
    private void readObject(java.io.ObjectInputStream);
    java.lang.Object writeReplace();
    java.lang.Object readResolve();
}

# 保留日志
-assumenosideeffects class android.util.Log {
    public static boolean isLoggable(java.lang.String, int);
    public static int v(...);
    public static int i(...);
    public static int w(...);
    public static int d(...);
    public static int e(...);
}

# 优化配置
-optimizations !code/simplification/arithmetic,!code/simplification/cast,!field/*,!class/merging/*
-optimizationpasses 3
-allowaccessmodification
-mergeinterfacesaggressively

# 警告抑制
-dontwarn kotlinx.coroutines.**
-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn retrofit2.**
-dontwarn javax.annotation.**
-dontwarn org.jetbrains.annotations.**
-dontwarn com.google.errorprone.annotations.**