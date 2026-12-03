package androidx.camera.camera2.compat.quirk;

import android.os.Build;
import defpackage.qi9;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class DisableAbortCapturesOnStopQuirk implements qi9 {
    public static final boolean a;
    public static final boolean b;

    /* JADX WARN: Code duplicated, block: B:14:0x003f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    /* JADX WARN: Code duplicated, block: B:6:0x001a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0024  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    static {
        boolean z;
        String str = Build.MANUFACTURER;
        str.getClass();
        boolean z2 = false;
        if (!str.equalsIgnoreCase("Samsung")) {
            String str2 = Build.BRAND;
            str2.getClass();
            if (!str2.equalsIgnoreCase("Samsung")) {
                z = false;
            } else if ("d2q".equalsIgnoreCase(Build.DEVICE)) {
                z = true;
            } else {
                z = false;
            }
        } else if ("d2q".equalsIgnoreCase(Build.DEVICE)) {
            z = true;
        } else {
            z = false;
        }
        a = z;
        str.getClass();
        if (!str.equalsIgnoreCase("Poco")) {
            String str3 = Build.BRAND;
            str3.getClass();
            if (str3.equalsIgnoreCase("Poco")) {
                if ("M2102J20SG".equalsIgnoreCase(Build.MODEL)) {
                    z2 = true;
                }
            }
        } else if ("M2102J20SG".equalsIgnoreCase(Build.MODEL)) {
            z2 = true;
        }
        b = z2;
    }
}
