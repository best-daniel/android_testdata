package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class he0 {
    public static AudioManager a;
    public static final jf3[] b = new jf3[0];

    public static final n91 a(bb5 bb5Var) {
        return new n91(bb5Var, ym4.a, -2, d21.a);
    }

    public static xwb b(String str) {
        return new xwb("error", str, (Map) null, 12);
    }

    public static synchronized AudioManager c(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                a = null;
            }
            AudioManager audioManager = a;
            if (audioManager != null) {
                return audioManager;
            }
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null && looperMyLooper != Looper.getMainLooper()) {
                q63 q63Var = new q63();
                ro0.c().execute(new ql(3, applicationContext, q63Var));
                q63Var.b();
                AudioManager audioManager2 = a;
                audioManager2.getClass();
                return audioManager2;
            }
            AudioManager audioManager3 = (AudioManager) applicationContext.getSystemService("audio");
            a = audioManager3;
            audioManager3.getClass();
            return audioManager3;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void d(Context context) {
        boolean z;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        int i = 0;
        if (ro0.e(context).getBoolean("proxy_notification_initialized", false)) {
            return;
        }
        try {
            Context applicationContext = context.getApplicationContext();
            PackageManager packageManager = applicationContext.getPackageManager();
            z = (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(applicationContext.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_notification_delegation_enabled")) ? true : applicationInfo.metaData.getBoolean("firebase_messaging_notification_delegation_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        new df9(context, z, taskCompletionSource, i).run();
        taskCompletionSource.getTask();
    }

    public static String e(String str) {
        str.getClass();
        StringBuilder sb = new StringBuilder();
        for (byte b2 : zob.j(str)) {
            int i = b2 & 255;
            char c = (char) i;
            if (('A' > c || c >= '[') && (('a' > c || c >= '{') && !(('0' <= c && c < ':') || c == '-' || c == '.' || c == '_' || c == '~'))) {
                sb.append('%');
                sb.append(String.format("%02X", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1)));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public static final int f(Context context, int i) {
        kof kofVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, wi9.a);
        int i2 = typedArrayObtainStyledAttributes.getInt((typedArrayObtainStyledAttributes.getResources().getConfiguration().uiMode & 48) == 32 ? 3 : 4, -1);
        if (i2 == 0) {
            kofVar = kof.WHITE;
        } else {
            kofVar = (i2 != 1 && i2 == 2) ? kof.BLACK : kof.GRAY;
        }
        typedArrayObtainStyledAttributes.recycle();
        return context.getColor(kofVar.a);
    }
}
