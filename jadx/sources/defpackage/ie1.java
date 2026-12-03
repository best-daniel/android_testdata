package defpackage;

import android.os.Build;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ie1 {
    public final boolean a;
    public final td0 b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    /* JADX WARN: Code duplicated, block: B:29:0x006b  */
    public ie1(boolean z, td0 td0Var, int i, boolean z2, int i2) {
        boolean z3;
        if ((i2 & 2) != 0) {
            z = Build.VERSION.SDK_INT >= 30;
        }
        td0Var = (i2 & 4) != 0 ? new td0(0, je1.a) : td0Var;
        i = (i2 & 16) != 0 ? 0 : i;
        if ((i2 & 32) != 0) {
            Map map = vb1.c;
            String str = Build.HARDWARE;
            if (!rg6.d(str, "samsungexynos7870") && (!zob.l(str, "qcom", true) || Build.VERSION.SDK_INT > 31)) {
                Map map2 = vb1.d;
                String str2 = Build.BRAND;
                str2.getClass();
                Locale locale = Locale.ROOT;
                String lowerCase = str2.toLowerCase(locale);
                lowerCase.getClass();
                Set set = (Set) map2.get(lowerCase);
                if (set != null) {
                    String str3 = Build.MODEL;
                    str3.getClass();
                    String lowerCase2 = str3.toLowerCase(locale);
                    lowerCase2.getClass();
                    z3 = set.contains(lowerCase2) ? true : z3;
                }
                z3 = false;
            }
        }
        z2 = (i2 & 64) != 0 ? false : z2;
        boolean z4 = (i2 & 128) == 0;
        this.a = z;
        this.b = td0Var;
        this.c = i;
        this.d = z3;
        this.e = z2;
        this.f = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ie1) {
            ie1 ie1Var = (ie1) obj;
            if (this.a == ie1Var.a && this.b == ie1Var.b && this.c == ie1Var.c && this.d == ie1Var.d && this.e == ie1Var.e && this.f == ie1Var.f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + ksb.i(ksb.i(px3.c(this.c, (this.b.hashCode() + ksb.i(Boolean.hashCode(false) * 31, 31, this.a)) * 961, 31), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Flags(configureBlankSessionOnStop=false, abortCapturesOnStop=");
        sb.append(this.a);
        sb.append(", awaitRepeatingRequestBeforeCapture=");
        sb.append(this.b);
        sb.append(", awaitRepeatingRequestOnDisconnect=null, finalizeSessionOnCloseBehavior=");
        sb.append((Object) ("FinalizeSessionOnCloseBehavior(value=" + this.c + ')'));
        sb.append(", closeCaptureSessionOnDisconnect=");
        sb.append(this.d);
        sb.append(", closeCameraDeviceOnClose=");
        sb.append(this.e);
        sb.append(", enableRestartDelays=");
        return oe9.o(sb, this.f, ')');
    }
}
