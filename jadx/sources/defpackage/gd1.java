package defpackage;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gd1 implements o91, jb5 {
    public static final int[] a = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};
    public static final int[] b = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};
    public static final int[] c = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};
    public static final int[] d = {R.attr.name, R.attr.pathData, R.attr.fillType};
    public static final int[] e = {R.attr.drawable};
    public static final int[] f = {R.attr.name, R.attr.animation};

    public static ri9 a(Context context, Bundle bundle) {
        boolean z = bundle.getBoolean("androidx.camera.core.quirks.DEFAULT_QUIRK_ENABLED", true);
        String[] strArrC = c(context, bundle, "androidx.camera.core.quirks.FORCE_ENABLED");
        String[] strArrC2 = c(context, bundle, "androidx.camera.core.quirks.FORCE_DISABLED");
        s9f.g("QuirkSettingsLoader", "Loaded quirk settings from metadata:");
        s9f.g("QuirkSettingsLoader", "  KEY_DEFAULT_QUIRK_ENABLED = " + z);
        s9f.g("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_ENABLED = " + Arrays.toString(strArrC));
        s9f.g("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_DISABLED = " + Arrays.toString(strArrC2));
        return new ri9(z, new HashSet(d(strArrC)), new HashSet(d(strArrC2)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Serializable b(r60 r60Var, x25 x25Var, kf3 kf3Var) throws Throwable {
        h35 h35Var;
        oo9 oo9Var;
        dm6 dm6Var;
        CancellationException cancellationException;
        if (kf3Var instanceof h35) {
            h35Var = (h35) kf3Var;
            int i = h35Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                h35Var.c = i - Integer.MIN_VALUE;
            } else {
                h35Var = new h35(kf3Var);
            }
        } else {
            h35Var = new h35(kf3Var);
        }
        Object obj = h35Var.b;
        int i2 = h35Var.c;
        if (i2 == 0) {
            oo9 oo9VarL = ksb.l(obj);
            try {
                x25 j94Var = new j94(x25Var, oo9VarL);
                h35Var.a = oo9VarL;
                h35Var.c = 1;
                Object objCollect = r60Var.collect(j94Var, h35Var);
                zh3 zh3Var = zh3.a;
                if (objCollect == zh3Var) {
                    return zh3Var;
                }
                return null;
            } catch (Throwable th) {
                th = th;
                oo9Var = oo9VarL;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oo9Var = h35Var.a;
            try {
                mwc.g(obj);
                return null;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        Throwable th3 = (Throwable) oo9Var.a;
        if ((th3 != null && th3.equals(th)) || ((dm6Var = (dm6) h35Var.getContext().get(pt2.f)) != null && dm6Var.isCancelled() && (cancellationException = dm6Var.getCancellationException()) != null && cancellationException.equals(th))) {
            throw th;
        }
        if (th3 == null) {
            return th;
        }
        if (th instanceof CancellationException) {
            yqf.a(th3, th);
            throw th3;
        }
        yqf.a(th, th3);
        throw th;
    }

    public static String[] c(Context context, Bundle bundle, String str) {
        if (!bundle.containsKey(str)) {
            return new String[0];
        }
        int i = bundle.getInt(str, -1);
        if (i == -1) {
            s9f.r("QuirkSettingsLoader", "Resource ID not found for key: ".concat(str));
            return new String[0];
        }
        try {
            return context.getResources().getStringArray(i);
        } catch (Resources.NotFoundException e2) {
            s9f.s("QuirkSettingsLoader", "Quirk class names resource not found: " + i, e2);
            return new String[0];
        }
    }

    public static HashSet d(String[] strArr) {
        Class<?> cls;
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            try {
                cls = Class.forName(str);
                if (!qi9.class.isAssignableFrom(cls)) {
                    s9f.r("QuirkSettingsLoader", str + " does not implement the Quirk interface.");
                    cls = null;
                }
            } catch (ClassNotFoundException e2) {
                s9f.s("QuirkSettingsLoader", "Class not found: " + str, e2);
            }
            if (cls != null) {
                hashSet.add(cls);
            }
        }
        return hashSet;
    }

    public static boolean e(List list) {
        f40 f40Var = new f40(list);
        while (!f40Var.isEmpty()) {
            wx2 wx2Var = (wx2) f40Var.removeLast();
            if (ma.x.contains(wx2Var.a)) {
                return true;
            }
            f40Var.addAll(wx2Var.g);
            f40Var.addAll(wx2Var.a("steps"));
        }
        return false;
    }

    public static int f(int i) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i) * (-862048943)), 15)) * 461845907);
    }
}
