package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ak6 {
    public double A;
    public lj6 B;
    public lj6 C;
    public double D;
    public zk6 E;
    public float F;
    public float G;
    public float H;
    public xj6 a;
    public f25 b;
    public final long c;
    public zj6 d = zj6.a;
    public boolean e = true;
    public final xx1 f = new xx1();
    public Double g;
    public float h;
    public float i;
    public float j;
    public float k;
    public f25 l;
    public f25 m;
    public float n;
    public float o;
    public float p;
    public float q;
    public double r;
    public f25 s;
    public f25 t;
    public f25 u;
    public double v;
    public double w;
    public List x;
    public lj6 y;
    public lj6 z;

    public ak6(xj6 xj6Var, f25 f25Var, long j) {
        this.a = xj6Var;
        this.b = f25Var;
        this.c = j;
        f25 f25Var2 = f25.c;
        this.l = f25Var2;
        this.m = f25Var2;
        this.r = Double.NEGATIVE_INFINITY;
        this.s = f25Var2;
        this.t = f25Var2;
        this.u = f25Var2;
        this.x = bn4.a;
        lj6 lj6Var = lj6.q;
        this.y = lj6Var;
        this.A = Double.NEGATIVE_INFINITY;
        this.B = lj6Var;
        this.C = lj6Var;
        this.D = Double.NEGATIVE_INFINITY;
        this.E = zk6.None;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0372 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x02d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x02ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x02a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x028b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0094  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:35:0x010f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0163  */
    /* JADX WARN: Code duplicated, block: B:42:0x0174  */
    /* JADX WARN: Code duplicated, block: B:44:0x019f  */
    /* JADX WARN: Code duplicated, block: B:47:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:51:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:53:0x0202  */
    /* JADX WARN: Code duplicated, block: B:54:0x0204  */
    /* JADX WARN: Code duplicated, block: B:58:0x0229  */
    /* JADX WARN: Code duplicated, block: B:62:0x023a  */
    /* JADX WARN: Code duplicated, block: B:64:0x024b  */
    /* JADX WARN: Code duplicated, block: B:65:0x024e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0275  */
    /* JADX WARN: Code duplicated, block: B:78:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:79:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:83:0x0332  */
    /* JADX WARN: Code duplicated, block: B:84:0x0335  */
    /* JADX WARN: Code duplicated, block: B:87:0x0342  */
    /* JADX WARN: Code duplicated, block: B:88:0x0345  */
    /* JADX WARN: Code duplicated, block: B:91:0x0353  */
    /* JADX WARN: Code duplicated, block: B:93:0x036a  */
    /* JADX WARN: Code duplicated, block: B:94:0x036f  */
    public final void a(double d) {
        float f;
        float fMin;
        f25 f25VarD;
        float f2;
        float f3;
        zj6 zj6Var;
        float fMax;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        xx1 xx1Var;
        float fMax2;
        String str;
        Iterator it;
        String str2;
        Iterator it2;
        Iterator it3;
        zk6 zk6Var;
        float f11;
        float fC;
        float f12;
        float fMax3;
        oi6 oi6Var;
        float f13;
        boolean z;
        pi6 pi6Var;
        float fC2;
        float fC3;
        ni6 ni6Var;
        float f14;
        ni6 ni6Var2;
        float f15;
        Double d2 = this.g;
        if (d2 == null) {
            this.g = Double.valueOf(d);
            return;
        }
        if (d <= d2.doubleValue()) {
            return;
        }
        float fMin2 = (float) Math.min(d - d2.doubleValue(), 0.25d);
        while (fMin2 > 0.0f) {
            float fMin3 = Math.min(fMin2, 0.004166667f);
            xj6 xj6Var = this.a;
            int iOrdinal = this.d.ordinal();
            int i = 1;
            f25 f25Var = f25.c;
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    fMin = -xj6Var.a;
                    f = 0.0f;
                } else {
                    if (iOrdinal != 2) {
                        x21.d();
                        return;
                    }
                    f25 f25VarB = this.t.b(this.s);
                    float f16 = f25VarB.b;
                    float f17 = f25VarB.a;
                    float fSqrt = (float) Math.sqrt((f16 * f16) + (f17 * f17));
                    float f18 = xj6Var.h;
                    f25VarD = fSqrt > 0.0f ? new f25((f17 / fSqrt) * f18, (f16 / fSqrt) * f18).d((float) Math.tanh(fSqrt / f18)) : f25Var;
                    f = f25VarD.a * 0.55f;
                    fMin = f25VarD.b * 0.6f;
                }
                if (this.j > 0.0f) {
                    fMin += Math.min(Math.abs(this.k) * 0.035f, 0.1f);
                }
                float f19 = xj6Var.b;
                f2 = xj6Var.i;
                f3 = f19 * 6.2831855f;
                zj6Var = this.d;
                fMax = xj6Var.c;
                if (zj6Var == zj6.b) {
                    fMax = Math.max(fMax, 0.8f);
                }
                float f20 = this.i;
                f4 = (-f3) * f3;
                float f21 = this.h;
                float f22 = ((((f21 - fMin) * f4) - (((fMax * 2.0f) * f3) * f20)) * fMin3) + f20;
                this.i = f22;
                float f23 = (f22 * fMin3) + f21;
                this.h = f23;
                this.h = Math.min(Math.max(f23, -0.4f), 0.45f);
                f5 = 1.0f;
                if (this.d == zj6.c) {
                    float fExp = 1.0f - ((float) Math.exp((-fMin3) / 0.03f));
                    f25 f25Var2 = this.l;
                    this.l = f25Var2.c(f25VarD.b(f25Var2).d(fExp));
                    this.m = f25Var;
                } else {
                    f25 f25VarC = this.m.c(this.l.d(f4).b(this.m.d(f2 * 2.0f * f3)).d(fMin3));
                    this.m = f25VarC;
                    this.l = this.l.c(f25VarC.d(fMin3));
                }
                float f24 = this.o;
                float f25 = this.n;
                float f26 = ((((f25 - f) * (-227.39572f)) - (((f2 * 2.0f) * 15.079646f) * f24)) * fMin3) + f24;
                this.o = f26;
                this.n = (f26 * fMin3) + f25;
                f6 = this.j;
                if (f6 <= 0.0f || this.k > 0.0f) {
                    f7 = this.k - (xj6Var.e * fMin3);
                    this.k = f7;
                    f8 = (f7 * fMin3) + f6;
                    this.j = f8;
                    if (f8 <= 0.0f) {
                        float f27 = -f7;
                        this.j = 0.0f;
                        this.i -= xj6Var.g * f27;
                        this.p = Math.max(this.p, Math.min(f27 / Math.max(xj6Var.d, 0.01f), 1.0f));
                        f9 = f27 * xj6Var.f;
                        this.k = f9;
                        if (f9 < 0.3f) {
                            this.k = 0.0f;
                        }
                    }
                }
                f10 = (43.9823f * fMin3) + this.q;
                this.q = f10;
                if (f10 > 6.2831855f) {
                    this.q = f10 - 6.2831855f;
                }
                float f28 = -fMin3;
                this.p *= (float) Math.exp(f28 / Math.max(xj6Var.k, 0.01f));
                xx1Var = this.f;
                ArrayList arrayList = (ArrayList) xx1Var.f;
                ArrayList arrayList2 = (ArrayList) xx1Var.e;
                fMax2 = fMin3 / Math.max(((pi6) xx1Var.b).a, 0.01f);
                str = (String) xx1Var.c;
                ArrayList arrayList3 = (ArrayList) xx1Var.d;
                it = arrayList3.iterator();
                it.getClass();
                while (it.hasNext()) {
                    Object next = it.next();
                    next.getClass();
                    ni6Var2 = (ni6) next;
                    if (rg6.d(ni6Var2.a, str)) {
                        f15 = f5;
                    } else {
                        f15 = 0.0f;
                    }
                    float f29 = ni6Var2.b;
                    ni6Var2.b = Math.min(Math.max(f15 - f29, -fMax2), fMax2) + f29;
                    f5 = 1.0f;
                }
                ov2.C(arrayList3, new ie6(str, i));
                str2 = (String) xx1Var.g;
                if (str2 == null) {
                    str2 = (String) xx1Var.c;
                }
                it2 = arrayList2.iterator();
                it2.getClass();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    next2.getClass();
                    ni6Var = (ni6) next2;
                    if (rg6.d(ni6Var.a, str2)) {
                        f14 = 1.0f;
                    } else {
                        f14 = 0.0f;
                    }
                    float f30 = ni6Var.b;
                    ni6Var.b = Math.min(Math.max(f14 - f30, -fMax2), fMax2) + f30;
                }
                ov2.C(arrayList2, new ie6(str2, 2));
                it3 = arrayList.iterator();
                it3.getClass();
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    next3.getClass();
                    oi6Var = (oi6) next3;
                    f13 = oi6Var.h + fMin3;
                    oi6Var.h = f13;
                    z = oi6Var.b;
                    pi6Var = (pi6) xx1Var.b;
                    if (z) {
                        float fC4 = qye.c(f13 / Math.max(pi6Var.e, 0.01f));
                        float f31 = oi6Var.c;
                        oi6Var.d = hh3.c(1.0f, f31, fC4, f31);
                        if (xx1Var.a) {
                            oi6Var.f = 1.0f;
                            oi6Var.g = 0.0f;
                        } else {
                            float fMax4 = 6.2831855f / Math.max(((pi6) xx1Var.b).b, 0.01f);
                            float f32 = oi6Var.f;
                            float f33 = ((pi6) xx1Var.b).c * 2.0f * fMax4;
                            float f34 = oi6Var.g;
                            float f35 = ((((f32 - 1.0f) * ((-fMax4) * fMax4)) - (f33 * f34)) * fMin3) + f34;
                            oi6Var.g = f35;
                            oi6Var.f = (f35 * fMin3) + f32;
                        }
                    } else {
                        fC2 = qye.c(f13 / Math.max(pi6Var.f, 0.01f));
                        oi6Var.d = (1.0f - fC2) * oi6Var.c;
                        if (xx1Var.a) {
                            fC3 = 1.0f;
                        } else {
                            float f36 = oi6Var.e;
                            fC3 = hh3.c(((pi6) xx1Var.b).g, f36, fC2, f36);
                        }
                        oi6Var.f = fC3;
                    }
                }
                ov2.C(arrayList, new nd4(i, ((pi6) xx1Var.b).f));
                float fExp2 = 1.0f - ((float) Math.exp(f28 / Math.max(0.18f, 0.01f)));
                float f37 = this.F;
                zk6Var = this.E;
                if (zk6Var == zk6.Character) {
                    f11 = 1.0f;
                } else {
                    f11 = 0.0f;
                }
                fC = hh3.c(f11, f37, fExp2, f37);
                this.F = fC;
                float f38 = this.G;
                if (zk6Var == zk6.User) {
                    f12 = 1.0f;
                } else {
                    f12 = 0.0f;
                }
                this.G = hh3.c(f12, f38, fExp2, f38);
                if (fC > 0.001f) {
                    fMax3 = (fMin3 / Math.max(0.46f, 0.05f)) + this.H;
                    this.H = fMax3;
                    if (fMax3 >= 1.0f) {
                        this.H = fMax3 - 1.0f;
                    }
                } else {
                    this.H = 0.0f;
                }
                fMin2 -= fMin3;
            } else {
                f = 0.0f;
                fMin = 0.0f;
            }
            f25VarD = f25Var;
            if (this.j > 0.0f) {
                fMin += Math.min(Math.abs(this.k) * 0.035f, 0.1f);
            }
            float f110 = xj6Var.b;
            f2 = xj6Var.i;
            f3 = f110 * 6.2831855f;
            zj6Var = this.d;
            fMax = xj6Var.c;
            if (zj6Var == zj6.b) {
                fMax = Math.max(fMax, 0.8f);
            }
            float f210 = this.i;
            f4 = (-f3) * f3;
            float f211 = this.h;
            float f212 = ((((f211 - fMin) * f4) - (((fMax * 2.0f) * f3) * f210)) * fMin3) + f210;
            this.i = f212;
            float f213 = (f212 * fMin3) + f211;
            this.h = f213;
            this.h = Math.min(Math.max(f213, -0.4f), 0.45f);
            f5 = 1.0f;
            if (this.d == zj6.c) {
                float fExp3 = 1.0f - ((float) Math.exp((-fMin3) / 0.03f));
                f25 f25Var3 = this.l;
                this.l = f25Var3.c(f25VarD.b(f25Var3).d(fExp3));
                this.m = f25Var;
            } else {
                f25 f25VarC2 = this.m.c(this.l.d(f4).b(this.m.d(f2 * 2.0f * f3)).d(fMin3));
                this.m = f25VarC2;
                this.l = this.l.c(f25VarC2.d(fMin3));
            }
            float f214 = this.o;
            float f215 = this.n;
            float f216 = ((((f215 - f) * (-227.39572f)) - (((f2 * 2.0f) * 15.079646f) * f214)) * fMin3) + f214;
            this.o = f216;
            this.n = (f216 * fMin3) + f215;
            f6 = this.j;
            if (f6 <= 0.0f) {
                f7 = this.k - (xj6Var.e * fMin3);
                this.k = f7;
                f8 = (f7 * fMin3) + f6;
                this.j = f8;
                if (f8 <= 0.0f) {
                    float f217 = -f7;
                    this.j = 0.0f;
                    this.i -= xj6Var.g * f217;
                    this.p = Math.max(this.p, Math.min(f217 / Math.max(xj6Var.d, 0.01f), 1.0f));
                    f9 = f217 * xj6Var.f;
                    this.k = f9;
                    if (f9 < 0.3f) {
                        this.k = 0.0f;
                    }
                }
            } else {
                f7 = this.k - (xj6Var.e * fMin3);
                this.k = f7;
                f8 = (f7 * fMin3) + f6;
                this.j = f8;
                if (f8 <= 0.0f) {
                    float f218 = -f7;
                    this.j = 0.0f;
                    this.i -= xj6Var.g * f218;
                    this.p = Math.max(this.p, Math.min(f218 / Math.max(xj6Var.d, 0.01f), 1.0f));
                    f9 = f218 * xj6Var.f;
                    this.k = f9;
                    if (f9 < 0.3f) {
                        this.k = 0.0f;
                    }
                }
            }
            f10 = (43.9823f * fMin3) + this.q;
            this.q = f10;
            if (f10 > 6.2831855f) {
                this.q = f10 - 6.2831855f;
            }
            float f219 = -fMin3;
            this.p *= (float) Math.exp(f219 / Math.max(xj6Var.k, 0.01f));
            xx1Var = this.f;
            ArrayList arrayList4 = (ArrayList) xx1Var.f;
            ArrayList arrayList5 = (ArrayList) xx1Var.e;
            fMax2 = fMin3 / Math.max(((pi6) xx1Var.b).a, 0.01f);
            str = (String) xx1Var.c;
            ArrayList arrayList6 = (ArrayList) xx1Var.d;
            it = arrayList6.iterator();
            it.getClass();
            while (it.hasNext()) {
                Object next4 = it.next();
                next4.getClass();
                ni6Var2 = (ni6) next4;
                if (rg6.d(ni6Var2.a, str)) {
                    f15 = f5;
                } else {
                    f15 = 0.0f;
                }
                float f220 = ni6Var2.b;
                ni6Var2.b = Math.min(Math.max(f15 - f220, -fMax2), fMax2) + f220;
                f5 = 1.0f;
            }
            ov2.C(arrayList6, new ie6(str, i));
            str2 = (String) xx1Var.g;
            if (str2 == null) {
                str2 = (String) xx1Var.c;
            }
            it2 = arrayList5.iterator();
            it2.getClass();
            while (it2.hasNext()) {
                Object next5 = it2.next();
                next5.getClass();
                ni6Var = (ni6) next5;
                if (rg6.d(ni6Var.a, str2)) {
                    f14 = 1.0f;
                } else {
                    f14 = 0.0f;
                }
                float f39 = ni6Var.b;
                ni6Var.b = Math.min(Math.max(f14 - f39, -fMax2), fMax2) + f39;
            }
            ov2.C(arrayList5, new ie6(str2, 2));
            it3 = arrayList4.iterator();
            it3.getClass();
            while (it3.hasNext()) {
                Object next6 = it3.next();
                next6.getClass();
                oi6Var = (oi6) next6;
                f13 = oi6Var.h + fMin3;
                oi6Var.h = f13;
                z = oi6Var.b;
                pi6Var = (pi6) xx1Var.b;
                if (z) {
                    float fC5 = qye.c(f13 / Math.max(pi6Var.e, 0.01f));
                    float f310 = oi6Var.c;
                    oi6Var.d = hh3.c(1.0f, f310, fC5, f310);
                    if (xx1Var.a) {
                        oi6Var.f = 1.0f;
                        oi6Var.g = 0.0f;
                    } else {
                        float fMax5 = 6.2831855f / Math.max(((pi6) xx1Var.b).b, 0.01f);
                        float f311 = oi6Var.f;
                        float f312 = ((pi6) xx1Var.b).c * 2.0f * fMax5;
                        float f313 = oi6Var.g;
                        float f314 = ((((f311 - 1.0f) * ((-fMax5) * fMax5)) - (f312 * f313)) * fMin3) + f313;
                        oi6Var.g = f314;
                        oi6Var.f = (f314 * fMin3) + f311;
                    }
                } else {
                    fC2 = qye.c(f13 / Math.max(pi6Var.f, 0.01f));
                    oi6Var.d = (1.0f - fC2) * oi6Var.c;
                    if (xx1Var.a) {
                        fC3 = 1.0f;
                    } else {
                        float f315 = oi6Var.e;
                        fC3 = hh3.c(((pi6) xx1Var.b).g, f315, fC2, f315);
                    }
                    oi6Var.f = fC3;
                }
            }
            ov2.C(arrayList4, new nd4(i, ((pi6) xx1Var.b).f));
            float fExp4 = 1.0f - ((float) Math.exp(f219 / Math.max(0.18f, 0.01f)));
            float f316 = this.F;
            zk6Var = this.E;
            if (zk6Var == zk6.Character) {
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            fC = hh3.c(f11, f316, fExp4, f316);
            this.F = fC;
            float f317 = this.G;
            if (zk6Var == zk6.User) {
                f12 = 1.0f;
            } else {
                f12 = 0.0f;
            }
            this.G = hh3.c(f12, f317, fExp4, f317);
            if (fC > 0.001f) {
                fMax3 = (fMin3 / Math.max(0.46f, 0.05f)) + this.H;
                this.H = fMax3;
                if (fMax3 >= 1.0f) {
                    this.H = fMax3 - 1.0f;
                }
            } else {
                this.H = 0.0f;
            }
            fMin2 -= fMin3;
        }
        this.g = Double.valueOf(d);
    }

    public final lj6 b(double d) {
        double d2 = d - this.D;
        this.a.getClass();
        float fMin = (float) Math.min(Math.max(d2 / ((double) Math.max(0.22f, 0.01f)), 0.0d), 1.0d);
        lj6 lj6Var = this.B;
        lj6 lj6Var2 = this.C;
        lj6Var.getClass();
        lj6Var2.getClass();
        float fMin2 = Math.min(Math.max((3.0f - (fMin * 2.0f)) * fMin * fMin, 0.0f), 1.0f);
        float fB = lj6.b(fMin2, lj6Var.a, lj6Var2.a);
        float fB2 = lj6.b(fMin2, lj6Var.b, lj6Var2.b);
        float fB3 = lj6.b(fMin2, lj6Var.c, lj6Var2.c);
        float fB4 = lj6.b(fMin2, lj6Var.d, lj6Var2.d);
        float fB5 = lj6.b(fMin2, lj6Var.e, lj6Var2.e);
        float fB6 = lj6.b(fMin2, lj6Var.f, lj6Var2.f);
        f25 f25Var = lj6Var.g;
        return new lj6(fB, fB2, fB3, fB4, fB5, fB6, f25Var.c(lj6Var2.g.b(f25Var).d(fMin2)), lj6.b(fMin2, lj6Var.h, lj6Var2.h), lj6.b(fMin2, lj6Var.i, lj6Var2.i), lj6.b(fMin2, lj6Var.j, lj6Var2.j), lj6.b(fMin2, lj6Var.k, lj6Var2.k), lj6.b(fMin2, lj6Var.l, lj6Var2.l), lj6.b(fMin2, lj6Var.m, lj6Var2.m), lj6.b(fMin2, lj6Var.n, lj6Var2.n), lj6.b(fMin2, lj6Var.o, lj6Var2.o), lj6.b(fMin2, lj6Var.p, lj6Var2.p));
    }

    public final f25 c(q15 q15Var) {
        if (q15Var.a() < 0.35d) {
            return f25.c;
        }
        float fA = ((float) q15Var.a()) * 2.0f * 3.1415927f;
        this.a.getClass();
        float fA2 = ((((float) q15Var.a()) * 0.5f) + 0.5f) * 0.7f;
        double d = fA;
        return new f25(((float) Math.cos(d)) * fA2, ((float) Math.sin(d)) * fA2 * 0.55f);
    }

    public final yd6 d(long j, long j2, float f, float f2) {
        long j3 = this.c;
        q15 q15Var = new q15();
        q15Var.a = (j3 ^ (j * (-7046029254386353131L))) ^ ((-3335678366873096957L) * j2);
        return new yd6(((q15Var.a() * ((double) (f2 - f))) / 2.0d) + ((j2 * ((double) (f + f2))) / 2.0d), q15Var);
    }
}
