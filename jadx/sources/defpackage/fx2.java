package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fx2 {
    public static final ug5 a = new ug5("CommonUtils", "", 0);

    public static String a(Context context) {
        try {
            return String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException e) {
            String strConcat = "Exception thrown when trying to get app version ".concat(e.toString());
            ug5 ug5Var = a;
            if (!Log.isLoggable(ug5Var.a, 6)) {
                return "";
            }
            Log.e("CommonUtils", ug5Var.a(strConcat));
            return "";
        }
    }
}
