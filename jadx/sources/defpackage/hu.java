package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hu {
    public static final LinearInterpolator a = new LinearInterpolator();
    public static final fx4 b;
    public static final fx4 c;
    public static final DecelerateInterpolator d;

    static {
        new fx4(1);
        b = new fx4(0);
        c = new fx4(fx4.e);
        d = new DecelerateInterpolator();
    }

    public static float a(float f, float f2, float f3) {
        return hh3.c(f2, f, f3, f);
    }

    public static float b(float f, float f2, float f3, float f4, float f5) {
        if (f5 <= f3) {
            return f;
        }
        return f5 >= f4 ? f2 : a(f, f2, (f5 - f3) / (f4 - f3));
    }

    public static int c(int i, float f, int i2) {
        return Math.round(f * (i2 - i)) + i;
    }
}
