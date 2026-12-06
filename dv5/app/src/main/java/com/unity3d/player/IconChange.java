package com.unity3d.player;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import androidx.core.content.FileProvider;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class IconChange {
    private static Activity _unityActivity;

    public static Activity getActivity() {
        if (_unityActivity == null) {
            try {
                Class<?> cls = Class.forName("com.unity3d.player.UnityPlayer");
                _unityActivity = (Activity) cls.getDeclaredField("currentActivity").get(cls);
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
            }
        }
        return _unityActivity;
    }

    public static void changeIcon(int i) {
        Activity activity = getActivity();
        updateAlias(Boolean.valueOf(i == 0), new ComponentName(activity, "com.google.firebase.MessagingUnityPlayerActivity"));
        updateAlias(Boolean.valueOf(i == 1), new ComponentName(activity, "com.unity3d.player.newicon"));
    }

    private static void updateAlias(Boolean bool, ComponentName componentName) {
        PackageManager packageManager = getActivity().getPackageManager();
        int componentEnabledSetting = packageManager.getComponentEnabledSetting(componentName);
        int i = bool.booleanValue() ? 1 : 2;
        if (i == componentEnabledSetting) {
            return;
        }
        packageManager.setComponentEnabledSetting(componentName, i, 1);
    }

    public static boolean InstallApk(String str) {
        File file = new File(str);
        if (!file.exists()) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        if (Build.VERSION.SDK_INT >= 24) {
            intent.setFlags(1);
            intent.setDataAndType(FileProvider.getUriForFile(UnityPlayer.currentActivity, UnityPlayer.currentActivity.getPackageName() + ".fileprovider", file), "application/vnd.android.package-archive");
        } else {
            intent.setDataAndType(Uri.fromFile(file), "application/vnd.android.package-archive");
            intent.setFlags(268435456);
        }
        UnityPlayer.currentActivity.startActivity(intent);
        return true;
    }

    public static boolean CheckAppExist(String str) {
        PackageManager packageManager = getActivity().getPackageManager();
        try {
            Log.v("unity", "CheckAppExist=" + str);
            packageManager.getPackageInfo(str, 0);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            Log.v("unity", "CheckAppExist" + e);
            return false;
        }
    }

    public static boolean DoActiveApp(String str) {
        Activity activity = getActivity();
        PackageManager packageManager = activity.getPackageManager();
        if (!CheckAppExist(str)) {
            return false;
        }
        activity.startActivity(packageManager.getLaunchIntentForPackage(str));
        return true;
    }
}
