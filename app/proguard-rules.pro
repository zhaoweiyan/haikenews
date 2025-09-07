# Add project specific ProGuard rules here.
# By default, the flags in this file are appended to flags specified
# in D:\AndroidSdk\sdk/tools/proguard/proguard-android.txt
# You can edit the include path and order by changing the proguardFiles
# directive in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# Add any project specific keep options here:

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}
-keepattributes InnerClasses,Signature
-keepattributes *Annotation*

-keep class cn.qqtheme.framework.entity.** { *;}
# ProGuard configurationsfor NetworkBench Lens
#-keep class com.networkbench.** { *; }
#-dontwarn com.networkbench.**
# -keepattributes Exceptions, Signature, InnerClasses
 # End NetworkBench Lens

 #androidX
 -keep class androidx.** {*;}
 -keep interface androidx.** {*;}
 -keep public class * extends androidx.**
 -keep class com.google.android.material.** {*;}
 -keep class androidx.core.app.CoreComponentFactory
 -dontwarn androidx.**
 -dontwarn com.google.android.material.**
 -dontnote com.google.android.material.**


-keep public class cn.jzvd.JZMediaSystem {*; }
-keep public class cn.jzvd.demo.CustomMedia.CustomMedia {*; }
-keep public class cn.jzvd.demo.CustomMedia.JZMediaIjk {*; }
-keep public class cn.jzvd.demo.CustomMedia.JZMediaSystemAssertFolder {*; }

-keep class tv.danmaku.ijk.media.player.** {*; }
-dontwarn tv.danmaku.ijk.media.player.*
-keep interface tv.danmaku.ijk.media.player.** { *; }

 -ignorewarnings

 #crashreporter
 -keep class com.alibaba.motu.crashreporter.MotuCrashReporter{*;}
 -keep class com.alibaba.motu.crashreporter.ReporterConfigure{*;}
 -keep class com.alibaba.motu.crashreporter.IUTCrashCaughtListener{*;}
 -keep class com.ut.mini.crashhandler.IUTCrashCaughtListener{*;}
 -keep class com.alibaba.motu.crashreporter.utrestapi.UTRestReq{*;}
 -keep class com.alibaba.motu.crashreporter.handler.nativeCrashHandler.NativeCrashHandler{*;}
 -keep class com.alibaba.motu.crashreporter.handler.nativeCrashHandler.NativeExceptionHandler{*;}
 -keep interface com.alibaba.motu.crashreporter.handler.nativeCrashHandler.NativeExceptionHandler{*;}
 #crashreporter3.0以后 一定要加这个
 -keep class com.uc.crashsdk.JNIBridge{*;}

 #防止混淆AliRtcSDK公共类名称
 -keep class com.serenegiant.**{*;}
 -keep class org.webrtc.**{*;}

 ####################友盟数据统计############
 -keep class com.umeng.** {*;}
 -keepclassmembers class * {
    public <init> (org.json.JSONObject);
 }
 -keepclassmembers enum * {
     public static **[] values();
     public static ** valueOf(java.lang.String);
 }
  -keep public class com.lcworld.haiwainet.R$*{
  public static final int *;
  }
 ######################conan混淆配置#########################
 -keepattributes *Annotation*
 -keep class com.alivc.conan.DoNotProguard
 -keep,allowobfuscation @interface com.alivc.conan.DoNotProguard
 -keep @com.alivc.conan.DoNotProguard class *
 -keepclassmembers class * {
     @com.alivc.conan.DoNotProguard *;
 }
 ######################短视频混淆配置#########################
 -keep class com.aliyun.**{*;}
 -keep class com.duanqu.**{*;}
 -keep class com.qu.**{*;}
 -keep class com.alibaba.**{*;}
 -keep class component.alivc.**{*;}
 -keep class com.alivc.**{*;}
 -keep enum com.aliyun.editor.AudioEffectType { *; }

 ######################glide 混淆配置#########################
 -keep class com.bumptech.glide{*;}
 -keep class com.bumptech.glide.**{*;}


 -keep class cn.sharesdk.**{*;}
 -keep class com.sina.**{*;}
 -keep class com.mob.**{*;}
 -keep class com.bytedance.**{*;}
 -dontwarn cn.sharesdk.**
 -dontwarn com.sina.**
 -dontwarn com.mob.**
#华为分析混淆
     -ignorewarnings
     -keepattributes *Annotation*
     -keepattributes Exceptions
     -keepattributes InnerClasses
     -keepattributes Signature
     -keepattributes SourceFile,LineNumberTable
#     -keep class com.huawei.hianalytics.**{*;}--20250617 去掉神策
     -keep class com.huawei.updatesdk.**{*;}
     -keep class com.huawei.hms.**{*;}
 #sdk
 -keep class com.bun.miitmdid.** { *; }
 -keep interface com.bun.supplier.** { *; }
 -keep class androidx.core.**{*;}
 # asus
 -keep class com.asus.msa.SupplementaryDID.** { *; }
 -keep class com.asus.msa.sdid.** { *; }
 # freeme
 -keep class com.android.creator.** { *; }
 -keep class com.android.msasdk.** { *; }
 # huawei -keep class com.huawei.hms.** {*;}
 -keep interface com.huawei.hms.** {*;}
 # lenovo
 -keep class com.zui.deviceidservice.** { *; }
 -keep class com.zui.opendeviceidlibrary.** { *; }
 # meizu
 -keep class com.meizu.flyme.openidsdk.** { *; }
 # nubia
 -keep class com.bun.miitmdid.provider.nubia.NubiaIdentityImpl
 # oppo
 -keep class com.heytap.openid.** { *; }
 # samsung
 -keep class com.samsung.android.deviceidservice.** { *; }
 # vivo
 -keep class com.vivo.identifier.** { *; }
 # xiaomi -keep class com.bun.miitmdid.provider.xiaomi.IdentifierManager
 # zte
 -keep class com.bun.lib.** { *; }
 # coolpad
 -keep class com.coolpad.deviceidsupport.** { *; }
 # EEBBK
 #None
 # honor
 -keep class com.hihonor.** {*; }