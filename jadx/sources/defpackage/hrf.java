package defpackage;

import android.os.Build;
import androidx.camera.camera2.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import androidx.compose.runtime.Composer;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hrf {
    public static final boolean a(Object obj, Composer composer, int i) {
        Object obj2;
        if ((i & 1) != 0) {
            obj = null;
        }
        y68 y68VarB = m0f.b(o79.b, composer, 0);
        qc5 qc5Var = (qc5) composer;
        boolean zG = qc5Var.g(obj);
        Object objS = qc5Var.S();
        if (zG || objS == s43.a) {
            obj2 = objS;
            boolean z = !((Boolean) y68VarB.getValue()).booleanValue();
            n79 n79Var = new n79();
            n79Var.a = z;
            qc5Var.o0(n79Var);
            obj2 = n79Var;
        }
        obj2 = objS;
        n79 n79Var2 = (n79) obj2;
        if (!((Boolean) y68VarB.getValue()).booleanValue()) {
            n79Var2.a = true;
        }
        return n79Var2.a;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    public static final int b(sra sraVar, int i) {
        int i2;
        int[] iArr = sraVar.f;
        int i3 = i + 1;
        int length = sraVar.e.length - 1;
        int i4 = 0;
        while (i4 <= length) {
            i2 = (i4 + length) >>> 1;
            int i5 = iArr[i2];
            if (i5 < i3) {
                i4 = i2 + 1;
            } else {
                if (i5 <= i3) {
                    if (i2 >= 0) {
                        return i2;
                    }
                    return ~i2;
                }
                length = i2 - 1;
            }
        }
        i2 = (-i4) - 1;
        if (i2 >= 0) {
            return i2;
        }
        return ~i2;
    }

    public static boolean c() {
        String str = Build.MANUFACTURER;
        str.getClass();
        if (!str.equalsIgnoreCase("Google")) {
            String str2 = Build.BRAND;
            str2.getClass();
            if (!str2.equalsIgnoreCase("Google")) {
                return false;
            }
        }
        String str3 = Build.MODEL;
        str3.getClass();
        String upperCase = str3.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        return ExtraSupportedSurfaceCombinationsQuirk.c.contains(upperCase);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:? A[LOOP:0: B:7:0x002d->B:16:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x0019  */
    /* JADX WARN: Code duplicated, block: B:9:0x0033  */
    public static boolean d() {
        String upperCase;
        Iterator it;
        String str = Build.MANUFACTURER;
        str.getClass();
        if (str.equalsIgnoreCase("Samsung")) {
            String str2 = Build.MODEL;
            str2.getClass();
            upperCase = str2.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            it = ExtraSupportedSurfaceCombinationsQuirk.d.iterator();
            while (it.hasNext()) {
                if (zob.t(upperCase, (String) it.next(), false)) {
                    return true;
                }
            }
        } else {
            String str3 = Build.BRAND;
            str3.getClass();
            if (str3.equalsIgnoreCase("Samsung")) {
                String str4 = Build.MODEL;
                str4.getClass();
                upperCase = str4.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                it = ExtraSupportedSurfaceCombinationsQuirk.d.iterator();
                while (it.hasNext()) {
                    if (zob.t(upperCase, (String) it.next(), false)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final yze e(Object obj, Object obj2) {
        yze yzeVarB = (yze) obj;
        yze yzeVar = (yze) obj2;
        if (!yzeVar.isEmpty()) {
            if (!yzeVarB.a) {
                yzeVarB = yzeVarB.b();
            }
            yzeVarB.e();
            if (!yzeVar.isEmpty()) {
                yzeVarB.putAll(yzeVar);
            }
        }
        return yzeVarB;
    }
}
