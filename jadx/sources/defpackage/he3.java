package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class he3 extends t08 implements c63, rs7 {
    public an8 C1;
    public final yja D1;
    public boolean E1;
    public mz0 F1;
    public final pja G1;
    public boolean I1;
    public boolean K1;
    public final vz9 H1 = new vz9(10);
    public long J1 = -1;

    public he3(an8 an8Var, yja yjaVar, boolean z, mz0 mz0Var, pja pjaVar) {
        this.C1 = an8Var;
        this.D1 = yjaVar;
        this.E1 = z;
        this.F1 = mz0Var;
        this.G1 = pjaVar;
    }

    public static boolean c1(he3 he3Var, fn9 fn9Var, long j, long j2, int i) {
        if ((i & 1) != 0) {
            j = he3Var.b1();
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = 0;
        }
        long jE1 = he3Var.e1(fn9Var, j3, j2);
        return Math.abs(Float.intBitsToFloat((int) (jE1 >> 32))) <= 0.5f && Math.abs(Float.intBitsToFloat((int) (jE1 & 4294967295L))) <= 0.5f;
    }

    @Override // defpackage.t08
    public final boolean P0() {
        return false;
    }

    @Override // defpackage.rs7
    public final void a(long j) {
        int iE;
        long j2;
        long jB1 = b1();
        this.J1 = j;
        int iOrdinal = this.C1.ordinal();
        if (iOrdinal == 0) {
            iE = rg6.e((int) (j & 4294967295L), (int) (jB1 & 4294967295L));
        } else {
            if (iOrdinal != 1) {
                x21.d();
                return;
            }
            iE = rg6.e((int) (j >> 32), (int) (jB1 >> 32));
        }
        if (iE >= 0) {
            return;
        }
        if (this.E1) {
            j2 = 0;
        } else {
            j2 = this.C1 == an8.a ? ((long) (((int) (jB1 & 4294967295L)) - ((int) (j & 4294967295L)))) & 4294967295L : ((long) (((int) (jB1 >> 32)) - ((int) (j >> 32)))) << 32;
        }
        long j3 = j2;
        fn9 fn9Var = (fn9) this.G1.invoke();
        if (fn9Var == null || this.K1 || this.I1 || !c1(this, fn9Var, jB1, 0L, 2) || c1(this, fn9Var, 0L, j3, 1)) {
            return;
        }
        this.I1 = true;
        d1(j3);
    }

    public final float a1(mz0 mz0Var, long j) {
        float f;
        fn9 fn9Var;
        int iCompare;
        long j2 = this.J1;
        d78 d78Var = (d78) this.H1.b;
        int i = d78Var.c - 1;
        Object[] objArr = d78Var.a;
        if (i < objArr.length) {
            fn9Var = null;
            while (true) {
                if (i < 0) {
                    f = 0.0f;
                    break;
                }
                fn9 fn9Var2 = (fn9) ((ee3) objArr[i]).a.invoke();
                if (fn9Var2 != null) {
                    long jE = fn9Var2.e();
                    long jF = jwe.f(b1());
                    f = 0.0f;
                    int iOrdinal = this.C1.ordinal();
                    if (iOrdinal == 0) {
                        iCompare = Float.compare(Float.intBitsToFloat((int) (jE & 4294967295L)), Float.intBitsToFloat((int) (jF & 4294967295L)));
                    } else {
                        if (iOrdinal != 1) {
                            x21.d();
                            return 0.0f;
                        }
                        iCompare = Float.compare(Float.intBitsToFloat((int) (jE >> 32)), Float.intBitsToFloat((int) (jF >> 32)));
                    }
                    if (iCompare > 0) {
                        if (fn9Var != null) {
                            break;
                        }
                        fn9Var = fn9Var2;
                        break;
                    }
                    fn9Var = fn9Var2;
                }
                i--;
            }
        } else {
            f = 0.0f;
            fn9Var = null;
        }
        if (fn9Var == null) {
            fn9 fn9Var3 = this.I1 ? (fn9) this.G1.invoke() : null;
            if (fn9Var3 == null) {
                return f;
            }
            fn9Var = fn9Var3;
        }
        long jF2 = jwe.f(j2);
        int iOrdinal2 = this.C1.ordinal();
        if (iOrdinal2 == 0) {
            float f2 = fn9Var.b;
            return mz0Var.a(f2 - ((int) (j & 4294967295L)), fn9Var.d - f2, Float.intBitsToFloat((int) (jF2 & 4294967295L)));
        }
        if (iOrdinal2 == 1) {
            float f3 = fn9Var.a;
            return mz0Var.a(f3 - ((int) (j >> 32)), fn9Var.c - f3, Float.intBitsToFloat((int) (jF2 >> 32)));
        }
        x21.d();
        return f;
    }

    public final long b1() {
        long j = this.J1;
        if (xa6.a(j, -1L)) {
            return 0L;
        }
        return j;
    }

    public final void d1(long j) {
        mz0 mz0Var = this.F1;
        if (mz0Var == null) {
            mz0Var = (mz0) ijf.d(this, oz0.a);
        }
        mz0 mz0Var2 = mz0Var;
        if (this.K1) {
            r86.c("launchAnimation called when previous animation was running");
        }
        mz0 mz0Var3 = this.F1;
        if (mz0Var3 == null) {
            mz0Var3 = (mz0) ijf.d(this, oz0.a);
        }
        mz0Var3.getClass();
        mz0.a.getClass();
        njc njcVar = new njc(lz0.b);
        wye.e(O0(), null, bi3.d, new ge3(this, njcVar, mz0Var2, j, null), 1);
    }

    public final long e1(fn9 fn9Var, long j, long j2) {
        long jF = jwe.f(j);
        int iOrdinal = this.C1.ordinal();
        if (iOrdinal == 0) {
            mz0 mz0Var = this.F1;
            if (mz0Var == null) {
                mz0Var = (mz0) ijf.d(this, oz0.a);
            }
            float f = fn9Var.b;
            return (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(mz0Var.a(f - ((int) (j2 & 4294967295L)), fn9Var.d - f, Float.intBitsToFloat((int) (jF & 4294967295L))))) & 4294967295L);
        }
        if (iOrdinal != 1) {
            x21.d();
            return 0L;
        }
        mz0 mz0Var2 = this.F1;
        if (mz0Var2 == null) {
            mz0Var2 = (mz0) ijf.d(this, oz0.a);
        }
        float f2 = fn9Var.a;
        return (((long) Float.floatToRawIntBits(mz0Var2.a(f2 - ((int) (j2 >> 32)), fn9Var.c - f2, Float.intBitsToFloat((int) (jF >> 32))))) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
    }
}
