package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g5c {
    public final f5c a;
    public uv6 b = null;
    public uv6 c;

    public g5c(f5c f5cVar, uv6 uv6Var) {
        this.a = f5cVar;
        this.c = uv6Var;
    }

    public final long a(long j) {
        fn9 fn9VarN;
        uv6 uv6Var = this.b;
        fn9 fn9Var = fn9.e;
        if (uv6Var != null) {
            if (uv6Var.r()) {
                uv6 uv6Var2 = this.c;
                fn9VarN = uv6Var2 != null ? uv6Var2.N(uv6Var, true) : null;
            } else {
                fn9VarN = fn9Var;
            }
            if (fn9VarN != null) {
                fn9Var = fn9VarN;
            }
        }
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        float fIntBitsToFloat2 = fn9Var.a;
        if (fIntBitsToFloat >= fIntBitsToFloat2) {
            float fIntBitsToFloat3 = Float.intBitsToFloat(i);
            fIntBitsToFloat2 = fn9Var.c;
            if (fIntBitsToFloat3 <= fIntBitsToFloat2) {
                fIntBitsToFloat2 = Float.intBitsToFloat(i);
            }
        }
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat4 = Float.intBitsToFloat(i2);
        float fIntBitsToFloat5 = fn9Var.b;
        if (fIntBitsToFloat4 >= fIntBitsToFloat5) {
            float fIntBitsToFloat6 = Float.intBitsToFloat(i2);
            fIntBitsToFloat5 = fn9Var.d;
            if (fIntBitsToFloat6 <= fIntBitsToFloat5) {
                fIntBitsToFloat5 = Float.intBitsToFloat(i2);
            }
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) & 4294967295L);
    }

    public final int b(long j, boolean z) {
        if (z) {
            j = a(j);
        }
        return this.a.b.g(d(j));
    }

    public final boolean c(long j) {
        long jD = d(a(j));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (4294967295L & jD));
        f5c f5cVar = this.a;
        int iE = f5cVar.b.e(fIntBitsToFloat);
        int i = (int) (jD >> 32);
        return Float.intBitsToFloat(i) >= f5cVar.f(iE) && Float.intBitsToFloat(i) <= f5cVar.g(iE);
    }

    public final long d(long j) {
        uv6 uv6Var;
        uv6 uv6Var2 = this.b;
        if (uv6Var2 != null) {
            if (!uv6Var2.r()) {
                uv6Var2 = null;
            }
            if (uv6Var2 != null && (uv6Var = this.c) != null) {
                uv6 uv6Var3 = uv6Var.r() ? uv6Var : null;
                if (uv6Var3 != null) {
                    return uv6Var2.I(uv6Var3, j);
                }
            }
        }
        return j;
    }

    public final long e(long j) {
        uv6 uv6Var;
        uv6 uv6Var2 = this.b;
        if (uv6Var2 != null) {
            if (!uv6Var2.r()) {
                uv6Var2 = null;
            }
            if (uv6Var2 != null && (uv6Var = this.c) != null) {
                uv6 uv6Var3 = uv6Var.r() ? uv6Var : null;
                if (uv6Var3 != null) {
                    return uv6Var3.I(uv6Var2, j);
                }
            }
        }
        return j;
    }
}
