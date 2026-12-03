package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fcf {
    public static final StackTraceElement[] a = new StackTraceElement[0];

    public static final long a(t49 t49Var, boolean z) {
        List list = t49Var.a;
        int size = list.size();
        long jG = 0;
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            b59 b59Var = (b59) list.get(i2);
            if (b59Var.d && b59Var.h) {
                jG = nh8.g(jG, z ? b59Var.c : b59Var.g);
                i++;
            }
        }
        if (i == 0) {
            return 9205357640488583168L;
        }
        return nh8.b(i, jG);
    }

    public static final float b(t49 t49Var, boolean z) {
        long jA = a(t49Var, z);
        float fD = 0.0f;
        if (nh8.c(jA, 9205357640488583168L)) {
            return 0.0f;
        }
        List list = t49Var.a;
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            b59 b59Var = (b59) list.get(i2);
            if (b59Var.d && b59Var.h) {
                i++;
                fD = nh8.d(nh8.f(z ? b59Var.c : b59Var.g, jA)) + fD;
            }
        }
        return fD / i;
    }

    public static void c(long j, String str) {
        if (j >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " (" + j + ") must be >= 0");
    }

    public static void d(boolean z) {
        if (!z) {
            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
        }
    }

    public static final void e(Closeable closeable, Throwable th) throws IOException {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                yqf.a(th, th2);
            }
        }
    }
}
