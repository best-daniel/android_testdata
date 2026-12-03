package defpackage;

import android.os.Build;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class enf {
    public static final StackTraceElement[] a = new StackTraceElement[0];

    public static boolean a(String str) {
        String str2 = Build.MANUFACTURER;
        str2.getClass();
        if (str2.equalsIgnoreCase(str)) {
            return true;
        }
        String str3 = Build.BRAND;
        str3.getClass();
        return str3.equalsIgnoreCase(str);
    }

    public static boolean b() {
        if (Build.VERSION.SDK_INT >= 31 && "Spreadtrum".equalsIgnoreCase(Build.SOC_MANUFACTURER)) {
            return true;
        }
        String str = Build.HARDWARE;
        str.getClass();
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        if (zob.t(lowerCase, "ums", false)) {
            return true;
        }
        if (a("Itel")) {
            String lowerCase2 = str.toLowerCase(locale);
            lowerCase2.getClass();
            if (zob.t(lowerCase2, "sp", false)) {
                return true;
            }
        }
        return false;
    }

    public static final void c(aab aabVar, q30 q30Var, int i) {
        while (true) {
            int i2 = aabVar.v;
            if (i > i2 && i < aabVar.u) {
                return;
            }
            if (i2 == 0 && i == 0) {
                return;
            }
            aabVar.L();
            if (aabVar.x(aabVar.v)) {
                q30Var.j();
            }
            aabVar.i();
        }
    }

    public static void d(int i, Object[] objArr) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                s16.u(px3.g(i2, "at index ", new StringBuilder(String.valueOf(i2).length() + 9)));
                return;
            }
        }
    }
}
