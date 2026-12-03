package defpackage;

import androidx.compose.runtime.j;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dh9 extends u14 implements mc8 {
    public boolean E1;
    public ma5 F1;
    public eh9 H1;
    public float I1;
    public boolean G1 = true;
    public final tc8 J1 = new tc8(this, null);
    public final mbb K1 = j.b(0.0f);
    public final mbb L1 = j.b(0.0f);

    public dh9(boolean z, ma5 ma5Var, eh9 eh9Var, float f) {
        this.E1 = z;
        this.F1 = ma5Var;
        this.H1 = eh9Var;
        this.I1 = f;
    }

    @Override // defpackage.mc8
    public final long B(long j, int i, long j2) {
        if (this.H1.a.f() || !this.G1) {
            return 0L;
        }
        int i2 = 1;
        if (i != 1) {
            return 0L;
        }
        long jF1 = f1(j2);
        wye.e(O0(), null, null, new ah9(this, null, i2), 3);
        return jF1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.mc8
    public final Object J(long j, jf3 jf3Var) {
        bh9 bh9Var;
        if (jf3Var instanceof bh9) {
            bh9Var = (bh9) jf3Var;
            int i = bh9Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bh9Var.c = i - Integer.MIN_VALUE;
            } else {
                bh9Var = new bh9(this, (kf3) jf3Var);
            }
        } else {
            bh9Var = new bh9(this, (kf3) jf3Var);
        }
        Object objH1 = bh9Var.a;
        int i2 = bh9Var.c;
        if (i2 == 0) {
            mwc.g(objH1);
            float fC = uoc.c(j);
            bh9Var.c = 1;
            objH1 = h1(fC, bh9Var);
            Object obj = zh3.a;
            if (objH1 == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objH1);
        }
        return new uoc(ujf.c(0.0f, ((Number) objH1).floatValue()));
    }

    @Override // defpackage.mc8
    public final long P(int i, long j) {
        if (!this.H1.a.f() && this.G1 && i == 1 && Float.intBitsToFloat((int) (4294967295L & j)) < 0.0f) {
            return f1(j);
        }
        return 0L;
    }

    @Override // defpackage.t08
    public final boolean P0() {
        return false;
    }

    @Override // defpackage.t08
    public final void S0() {
        a1(this.J1);
        wye.e(O0(), null, null, new ah9(this, null, 0), 3);
        j1(this.E1 ? g1() : 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object d1(kf3 kf3Var) {
        yg9 yg9Var;
        if (kf3Var instanceof yg9) {
            yg9Var = (yg9) kf3Var;
            int i = yg9Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                yg9Var.c = i - Integer.MIN_VALUE;
            } else {
                yg9Var = new yg9(this, kf3Var);
            }
        } else {
            yg9Var = new yg9(this, kf3Var);
        }
        yg9 yg9Var2 = yg9Var;
        Object obj = yg9Var2.a;
        int i2 = yg9Var2.c;
        iic iicVar = iic.a;
        try {
            if (i2 == 0) {
                mwc.g(obj);
                eh9 eh9Var = this.H1;
                yg9Var2.c = 1;
                Object objA = yr.a(eh9Var.a, new Float(0.0f), null, null, null, yg9Var2, 14);
                zh3 zh3Var = zh3.a;
                if (objA != zh3Var) {
                    objA = iicVar;
                }
                if (objA == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
            }
            i1(0.0f);
            j1(0.0f);
            return iicVar;
        } catch (Throwable th) {
            i1(0.0f);
            j1(0.0f);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object e1(kf3 kf3Var) {
        zg9 zg9Var;
        if (kf3Var instanceof zg9) {
            zg9Var = (zg9) kf3Var;
            int i = zg9Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                zg9Var.c = i - Integer.MIN_VALUE;
            } else {
                zg9Var = new zg9(this, kf3Var);
            }
        } else {
            zg9Var = new zg9(this, kf3Var);
        }
        zg9 zg9Var2 = zg9Var;
        Object obj = zg9Var2.a;
        int i2 = zg9Var2.c;
        iic iicVar = iic.a;
        try {
            if (i2 == 0) {
                mwc.g(obj);
                eh9 eh9Var = this.H1;
                zg9Var2.c = 1;
                Object objA = yr.a(eh9Var.a, new Float(1.0f), null, null, null, zg9Var2, 14);
                zh3 zh3Var = zh3.a;
                if (objA != zh3Var) {
                    objA = iicVar;
                }
                if (objA == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
            }
            if (this.B1) {
                i1(g1());
                j1(g1());
            }
            return iicVar;
        } catch (Throwable th) {
            if (!this.B1) {
                throw th;
            }
            i1(g1());
            j1(g1());
            throw th;
        }
    }

    public final long f1(long j) {
        float fK;
        float fG1;
        if (this.E1) {
            fK = 0.0f;
        } else {
            mbb mbbVar = this.L1;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L)) + mbbVar.k();
            if (fIntBitsToFloat < 0.0f) {
                fIntBitsToFloat = 0.0f;
            }
            fK = fIntBitsToFloat - mbbVar.k();
            i1(fIntBitsToFloat);
            if (mbbVar.k() * 0.5f <= g1()) {
                fG1 = mbbVar.k() * 0.5f;
            } else {
                float fC = pj1.c(Math.abs((mbbVar.k() * 0.5f) / g1()) - 1.0f, 0.0f, 2.0f);
                fG1 = g1() + (g1() * (fC - (((float) Math.pow(fC, 2.0d)) / 4.0f)));
            }
            j1(fG1);
        }
        return (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fK)) & 4294967295L);
    }

    public final int g1() {
        return anf.j(this).M1.z0(this.I1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h1(float f, kf3 kf3Var) {
        ch9 ch9Var;
        if (kf3Var instanceof ch9) {
            ch9Var = (ch9) kf3Var;
            int i = ch9Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ch9Var.d = i - Integer.MIN_VALUE;
            } else {
                ch9Var = new ch9(this, kf3Var);
            }
        } else {
            ch9Var = new ch9(this, kf3Var);
        }
        Object obj = ch9Var.b;
        int i2 = ch9Var.d;
        if (i2 == 0) {
            mwc.g(obj);
            if (this.E1) {
                return new Float(0.0f);
            }
            mbb mbbVar = this.L1;
            if (mbbVar.k() * 0.5f > g1()) {
                this.F1.invoke();
            }
            if (mbbVar.k() == 0.0f || f < 0.0f) {
                f = 0.0f;
            }
            ch9Var.a = f;
            ch9Var.d = 1;
            Object objD1 = d1(ch9Var);
            Object obj2 = zh3.a;
            if (objD1 == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f = ch9Var.a;
            mwc.g(obj);
        }
        i1(0.0f);
        return new Float(f);
    }

    public final void i1(float f) {
        this.L1.m(f);
    }

    public final void j1(float f) {
        this.K1.m(f);
    }
}
