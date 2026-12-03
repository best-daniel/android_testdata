package defpackage;

import android.view.ViewConfiguration;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h38 extends kf8 {
    public final yn7 f;
    public final l21 g;
    public ekb h;

    public h38(yja yjaVar, yn7 yn7Var, y23 y23Var, p24 p24Var) {
        super(yjaVar, y23Var, p24Var);
        this.f = yn7Var;
        this.g = a4f.a(Integer.MAX_VALUE, null, null, 6);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static final Object e(h38 h38Var, oo9 oo9Var, lo9 lo9Var, yja yjaVar, oo9 oo9Var2, long j, kf3 kf3Var) {
        g38 g38Var;
        lo9 lo9Var2;
        yja yjaVar2;
        oo9 oo9Var3;
        boolean z;
        if (kf3Var instanceof g38) {
            g38Var = (g38) kf3Var;
            int i = g38Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                g38Var.g = i - Integer.MIN_VALUE;
            } else {
                g38Var = new g38(kf3Var);
            }
        } else {
            g38Var = new g38(kf3Var);
        }
        Object objG = g38Var.f;
        int i2 = g38Var.g;
        jf3 jf3Var = null;
        if (i2 == 0) {
            mwc.g(objG);
            if (j < 0) {
                return Boolean.FALSE;
            }
            m64 m64Var = new m64(h38Var, jf3Var, 22);
            g38Var.a = h38Var;
            g38Var.b = oo9Var;
            g38Var.c = lo9Var;
            g38Var.d = yjaVar;
            g38Var.e = oo9Var2;
            g38Var.g = 1;
            objG = sbf.g(j, m64Var, g38Var);
            zh3 zh3Var = zh3.a;
            if (objG == zh3Var) {
                return zh3Var;
            }
            lo9Var2 = lo9Var;
            yjaVar2 = yjaVar;
            oo9Var3 = oo9Var2;
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oo9 oo9Var4 = g38Var.e;
            yja yjaVar3 = g38Var.d;
            lo9Var2 = g38Var.c;
            oo9 oo9Var5 = g38Var.b;
            h38 h38Var2 = g38Var.a;
            mwc.g(objG);
            oo9Var3 = oo9Var4;
            yjaVar2 = yjaVar3;
            oo9Var = oo9Var5;
            h38Var = h38Var2;
        }
        d38 d38Var = (d38) objG;
        if (d38Var != null) {
            boolean z2 = ((d38) oo9Var.a).c;
            long j2 = d38Var.a;
            oo9Var.a = new d38(j2, d38Var.b, z2);
            lo9Var2.a = yjaVar2.i(yjaVar2.e(j2));
            oo9Var3.a = kid.a(0.0f, 0.0f, 30);
            hs3 hs3Var = h38Var.e;
            long j3 = d38Var.b;
            long j4 = d38Var.a;
            ((woc) hs3Var.b).a(Float.intBitsToFloat((int) (j4 >> 32)), j3);
            ((woc) hs3Var.c).a(Float.intBitsToFloat((int) (j4 & 4294967295L)), j3);
            z = !kjf.c(lo9Var2.a);
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static d38 g(l21 l21Var) {
        d38 d38Var = null;
        xua xuaVarC = ava.c(new b75(new gu5(l21Var, 1), 0 == true ? 1 : 0, 2));
        while (xuaVarC.hasNext()) {
            d38 d38VarA = (d38) xuaVarC.next();
            if (d38Var != null) {
                d38VarA = d38Var.a(d38VarA);
            }
            d38Var = d38VarA;
        }
        return d38Var;
    }

    public final float c(xja xjaVar, float f) {
        yja yjaVar = this.a;
        long jH = yjaVar.h(yjaVar.d(f));
        yja yjaVar2 = xjaVar.a;
        return yjaVar.g(yjaVar.e(yjaVar2.c(yjaVar2.k, jH, 1)));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object d(yja yjaVar, d38 d38Var, float f, float f2, kf3 kf3Var) {
        e38 e38Var;
        iic iicVar;
        Object obj;
        lo9 lo9Var;
        float f3;
        yja yjaVar2;
        if (kf3Var instanceof e38) {
            e38Var = (e38) kf3Var;
            int i = e38Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                e38Var.f = i - Integer.MIN_VALUE;
            } else {
                e38Var = new e38(this, kf3Var);
            }
        } else {
            e38Var = new e38(this, kf3Var);
        }
        e38 e38Var2 = e38Var;
        Object obj2 = e38Var2.d;
        int i2 = e38Var2.f;
        hs3 hs3Var = this.e;
        iic iicVar2 = iic.a;
        Object obj3 = zh3.a;
        if (i2 == 0) {
            oo9 oo9VarL = ksb.l(obj2);
            oo9VarL.a = d38Var;
            iicVar = iicVar2;
            long j = d38Var.b;
            long j2 = d38Var.a;
            ((woc) hs3Var.b).a(Float.intBitsToFloat((int) (j2 >> 32)), j);
            ((woc) hs3Var.c).a(Float.intBitsToFloat((int) (j2 & 4294967295L)), j);
            d38 d38VarG = g(this.g);
            if (d38VarG != null) {
                long j3 = d38VarG.b;
                long j4 = d38VarG.a;
                ((woc) hs3Var.b).a(Float.intBitsToFloat((int) (j4 >> 32)), j3);
                ((woc) hs3Var.c).a(Float.intBitsToFloat((int) (j4 & 4294967295L)), j3);
                oo9VarL.a = ((d38) oo9VarL.a).a(d38VarG);
            }
            lo9 lo9Var2 = new lo9();
            float fG = yjaVar.g(yjaVar.e(((d38) oo9VarL.a).a));
            lo9Var2.a = fG;
            if (!kjf.c(fG)) {
                oo9 oo9Var = new oo9();
                oo9Var.a = kid.a(0.0f, 0.0f, 30);
                obj = obj3;
                bb5 f38Var = new f38(lo9Var2, oo9Var, oo9VarL, f, this, f2, yjaVar, null);
                e38Var2.a = yjaVar;
                e38Var2.b = lo9Var2;
                e38Var2.c = f2;
                e38Var2.f = 1;
                if (b(f38Var, e38Var2) != obj) {
                    lo9Var = lo9Var2;
                    f3 = f2;
                    yjaVar2 = yjaVar;
                }
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                mwc.g(obj2);
                return iicVar2;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        f3 = e38Var2.c;
        lo9Var = e38Var2.b;
        yjaVar2 = e38Var2.a;
        mwc.g(obj2);
        obj = obj3;
        iicVar = iicVar2;
        long jC = ujf.c(((woc) hs3Var.b).b(Float.MAX_VALUE), ((woc) hs3Var.c).b(Float.MAX_VALUE));
        if (jC == 0) {
            float fD = yjaVar2.d(Math.signum(lo9Var.a)) * Math.min(Math.abs(lo9Var.a) / 100.0f, f3) * 1000.0f;
            if (fD == 0.0f) {
                jC = 0;
            } else {
                jC = yjaVar2.d == an8.b ? ujf.c(fD, 0.0f) : ujf.c(0.0f, fD);
            }
        }
        uoc uocVar = new uoc(jC);
        e38Var2.a = null;
        e38Var2.b = null;
        e38Var2.f = 2;
        return this.b.invoke(uocVar, e38Var2) == obj ? obj : iicVar;
    }

    public final boolean f(t49 t49Var) {
        long j;
        ViewConfiguration viewConfiguration = (ViewConfiguration) this.f.b;
        float f = -viewConfiguration.getScaledVerticalScrollFactor();
        float f2 = -viewConfiguration.getScaledHorizontalScrollFactor();
        List list = t49Var.a;
        nh8 nh8Var = new nh8(0L);
        int size = list.size();
        boolean zD = false;
        int i = 0;
        while (true) {
            j = nh8Var.a;
            if (i >= size) {
                break;
            }
            nh8Var = new nh8(nh8.g(j, ((b59) list.get(i)).j));
            i++;
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32)) * f2)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) * f)) & 4294967295L);
        yja yjaVar = this.a;
        float fI = yjaVar.i(yjaVar.e(jFloatToRawIntBits));
        if (fI != 0.0f) {
            tja tjaVar = yjaVar.a;
            zD = fI > 0.0f ? tjaVar.d() : tjaVar.b();
        }
        if (zD) {
            return !(this.g.m(new d38(jFloatToRawIntBits, ((b59) jv2.N(t49Var.a)).b, false)) instanceof mp1);
        }
        return this.d;
    }
}
