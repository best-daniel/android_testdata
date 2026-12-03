package com.stytch.sdk.common.extensions;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.stytch.sdk.common.DeviceInfo;
import defpackage.ksb;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ContextExtKt {
    public static final void clearPreferences(Context context, List<String> list) {
        context.getClass();
        list.getClass();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            context.deleteSharedPreferences((String) it.next());
        }
    }

    public static final DeviceInfo getDeviceInfo(Context context) {
        context.getClass();
        DeviceInfo deviceInfo = new DeviceInfo(null, null, null, null, null, null, 63, null);
        deviceInfo.setApplicationPackageName(context.getApplicationContext().getPackageName());
        deviceInfo.setOsVersion(String.valueOf(Build.VERSION.SDK_INT));
        deviceInfo.setDeviceName(Build.MODEL);
        deviceInfo.setOsName("Android");
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            String applicationPackageName = deviceInfo.getApplicationPackageName();
            applicationPackageName.getClass();
            deviceInfo.setApplicationVersion(packageManager.getPackageInfo(applicationPackageName, 0).versionName);
        } catch (Exception unused) {
            deviceInfo.setApplicationVersion("");
        }
        deviceInfo.setScreenSize(ksb.o("(", context.getResources().getDisplayMetrics().widthPixels, ",", context.getResources().getDisplayMetrics().heightPixels, ")"));
        return deviceInfo;
    }
}
