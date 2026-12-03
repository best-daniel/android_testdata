package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gp5 extends kyc {
    public static final int[] k = new int[2];

    public static void m(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 != 1) {
                    return;
                }
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0268  */
    /* JADX WARN: Code duplicated, block: B:118:0x0278  */
    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    @Override // defpackage.v24
    public final void a(v24 v24Var) {
        float f;
        int iG;
        int i;
        int iG2;
        float f2;
        float f3;
        float f4;
        int i2;
        if (hh3.B(this.j) == 3) {
            zc3 zc3Var = this.b;
            l(zc3Var.H, zc3Var.J, 0);
            return;
        }
        l74 l74Var = this.e;
        boolean z = l74Var.j;
        w24 w24Var = this.h;
        w24 w24Var2 = this.i;
        if (z || this.d != 3) {
            f = 0.5f;
        } else {
            zc3 zc3Var2 = this.b;
            int i3 = zc3Var2.r;
            if (i3 == 2) {
                f = 0.5f;
                ad3 ad3Var = zc3Var2.S;
                if (ad3Var != null) {
                    l74 l74Var2 = ad3Var.d.e;
                    if (l74Var2.j) {
                        l74Var.d((int) ((l74Var2.g * zc3Var2.w) + 0.5f));
                    }
                }
            } else if (i3 == 3) {
                int i4 = zc3Var2.s;
                if (i4 == 0 || i4 == 3) {
                    jpc jpcVar = zc3Var2.e;
                    w24 w24Var3 = jpcVar.h;
                    w24 w24Var4 = jpcVar.i;
                    boolean z2 = zc3Var2.H.f != null;
                    boolean z3 = zc3Var2.I.f != null;
                    boolean z4 = zc3Var2.J.f != null;
                    boolean z5 = zc3Var2.K.f != null;
                    f = 0.5f;
                    int i5 = zc3Var2.W;
                    if (z2 && z3 && z4 && z5) {
                        float f5 = zc3Var2.V;
                        boolean z6 = w24Var3.j;
                        ArrayList arrayList = w24Var3.l;
                        int[] iArr = k;
                        if (z6 && w24Var4.j) {
                            if (w24Var.c && w24Var2.c) {
                                m(iArr, ((w24) w24Var.l.get(0)).g + w24Var.f, ((w24) w24Var2.l.get(0)).g - w24Var2.f, w24Var3.g + w24Var3.f, w24Var4.g - w24Var4.f, f5, i5);
                                l74Var.d(iArr[0]);
                                this.b.e.e.d(iArr[1]);
                                return;
                            }
                            return;
                        }
                        if (w24Var.j && w24Var2.j) {
                            if (!w24Var3.c || !w24Var4.c) {
                                return;
                            }
                            m(iArr, w24Var.g + w24Var.f, w24Var2.g - w24Var2.f, ((w24) arrayList.get(0)).g + w24Var3.f, ((w24) w24Var4.l.get(0)).g - w24Var4.f, f5, i5);
                            l74Var.d(iArr[0]);
                            this.b.e.e.d(iArr[1]);
                        }
                        if (!w24Var.c || !w24Var2.c || !w24Var3.c || !w24Var4.c) {
                            return;
                        }
                        m(iArr, ((w24) w24Var.l.get(0)).g + w24Var.f, ((w24) w24Var2.l.get(0)).g - w24Var2.f, ((w24) arrayList.get(0)).g + w24Var3.f, ((w24) w24Var4.l.get(0)).g - w24Var4.f, f5, i5);
                        l74Var.d(iArr[0]);
                        this.b.e.e.d(iArr[1]);
                    } else if (z2 && z4) {
                        if (!w24Var.c || !w24Var2.c) {
                            return;
                        }
                        float f6 = zc3Var2.V;
                        int i6 = ((w24) w24Var.l.get(0)).g + w24Var.f;
                        int i7 = ((w24) w24Var2.l.get(0)).g - w24Var2.f;
                        if (i5 == -1 || i5 == 0) {
                            int iG3 = g(i7 - i6, 0);
                            int i8 = (int) ((iG3 * f6) + 0.5f);
                            int iG4 = g(i8, 1);
                            if (i8 != iG4) {
                                iG3 = (int) ((iG4 / f6) + 0.5f);
                            }
                            l74Var.d(iG3);
                            this.b.e.e.d(iG4);
                        } else if (i5 == 1) {
                            int iG5 = g(i7 - i6, 0);
                            int i9 = (int) ((iG5 / f6) + 0.5f);
                            int iG6 = g(i9, 1);
                            if (i9 != iG6) {
                                iG5 = (int) ((iG6 * f6) + 0.5f);
                            }
                            l74Var.d(iG5);
                            this.b.e.e.d(iG6);
                        }
                    } else if (z3 && z5) {
                        if (!w24Var3.c || !w24Var4.c) {
                            return;
                        }
                        float f7 = zc3Var2.V;
                        int i10 = ((w24) w24Var3.l.get(0)).g + w24Var3.f;
                        int i11 = ((w24) w24Var4.l.get(0)).g - w24Var4.f;
                        if (i5 == -1) {
                            iG = g(i11 - i10, 1);
                            i = (int) ((iG / f7) + 0.5f);
                            iG2 = g(i, 0);
                            if (i != iG2) {
                                iG = (int) ((iG2 * f7) + 0.5f);
                            }
                            l74Var.d(iG2);
                            this.b.e.e.d(iG);
                        } else if (i5 == 0) {
                            int iG7 = g(i11 - i10, 1);
                            int i12 = (int) ((iG7 * f7) + 0.5f);
                            int iG8 = g(i12, 0);
                            if (i12 != iG8) {
                                iG7 = (int) ((iG8 / f7) + 0.5f);
                            }
                            l74Var.d(iG8);
                            this.b.e.e.d(iG7);
                        } else if (i5 == 1) {
                            iG = g(i11 - i10, 1);
                            i = (int) ((iG / f7) + 0.5f);
                            iG2 = g(i, 0);
                            if (i != iG2) {
                                iG = (int) ((iG2 * f7) + 0.5f);
                            }
                            l74Var.d(iG2);
                            this.b.e.e.d(iG);
                        }
                    }
                } else {
                    int i13 = zc3Var2.W;
                    if (i13 != -1) {
                        if (i13 == 0) {
                            f4 = zc3Var2.e.e.g / zc3Var2.V;
                            i2 = (int) (f4 + 0.5f);
                        } else if (i13 != 1) {
                            i2 = 0;
                        } else {
                            f2 = zc3Var2.e.e.g;
                            f3 = zc3Var2.V;
                        }
                        l74Var.d(i2);
                        f = 0.5f;
                    } else {
                        f2 = zc3Var2.e.e.g;
                        f3 = zc3Var2.V;
                    }
                    f4 = f2 * f3;
                    i2 = (int) (f4 + 0.5f);
                    l74Var.d(i2);
                    f = 0.5f;
                }
            } else {
                f = 0.5f;
            }
        }
        boolean z7 = w24Var.c;
        ArrayList arrayList2 = w24Var.l;
        if (z7) {
            boolean z8 = w24Var2.c;
            ArrayList arrayList3 = w24Var2.l;
            if (z8) {
                if (w24Var.j && w24Var2.j && l74Var.j) {
                    return;
                }
                if (!l74Var.j && this.d == 3) {
                    zc3 zc3Var3 = this.b;
                    if (zc3Var3.r == 0 && !zc3Var3.v()) {
                        w24 w24Var5 = (w24) arrayList2.get(0);
                        w24 w24Var6 = (w24) arrayList3.get(0);
                        int i14 = w24Var5.g + w24Var.f;
                        int i15 = w24Var6.g + w24Var2.f;
                        w24Var.d(i14);
                        w24Var2.d(i15);
                        l74Var.d(i15 - i14);
                        return;
                    }
                }
                if (!l74Var.j && this.d == 3 && this.a == 1 && arrayList2.size() > 0 && arrayList3.size() > 0) {
                    int iMin = Math.min((((w24) arrayList3.get(0)).g + w24Var2.f) - (((w24) arrayList2.get(0)).g + w24Var.f), l74Var.m);
                    zc3 zc3Var4 = this.b;
                    int i16 = zc3Var4.v;
                    int iMax = Math.max(zc3Var4.u, iMin);
                    if (i16 > 0) {
                        iMax = Math.min(i16, iMax);
                    }
                    l74Var.d(iMax);
                }
                if (l74Var.j) {
                    w24 w24Var7 = (w24) arrayList2.get(0);
                    w24 w24Var8 = (w24) arrayList3.get(0);
                    int i17 = w24Var7.g;
                    int i18 = w24Var.f + i17;
                    int i19 = w24Var8.g;
                    int i20 = w24Var2.f + i19;
                    float f8 = this.b.c0;
                    if (w24Var7 == w24Var8) {
                        f8 = f;
                    } else {
                        i17 = i18;
                        i19 = i20;
                    }
                    w24Var.d((int) ((((i19 - i17) - l74Var.g) * f8) + i17 + f));
                    w24Var2.d(w24Var.g + l74Var.g);
                }
            }
        }
    }

    @Override // defpackage.kyc
    public final void d() {
        zc3 zc3Var;
        ad3 ad3Var;
        int i;
        ad3 ad3Var2;
        ad3 ad3Var3;
        int i2;
        zc3 zc3Var2 = this.b;
        boolean z = zc3Var2.a;
        l74 l74Var = this.e;
        if (z) {
            l74Var.d(zc3Var2.o());
        }
        boolean z2 = l74Var.j;
        ArrayList arrayList = l74Var.k;
        ArrayList arrayList2 = l74Var.l;
        w24 w24Var = this.i;
        w24 w24Var2 = this.h;
        if (!z2) {
            zc3 zc3Var3 = this.b;
            int i3 = zc3Var3.o0[0];
            this.d = i3;
            if (i3 != 3) {
                if (i3 == 4 && (ad3Var3 = zc3Var3.S) != null && ((i2 = ad3Var3.o0[0]) == 1 || i2 == 4)) {
                    int iO = (ad3Var3.o() - this.b.H.d()) - this.b.J.d();
                    kyc.b(w24Var2, ad3Var3.d.h, this.b.H.d());
                    kyc.b(w24Var, ad3Var3.d.i, -this.b.J.d());
                    l74Var.d(iO);
                    return;
                }
                if (i3 == 1) {
                    l74Var.d(zc3Var3.o());
                }
            }
        } else if (this.d == 4 && (ad3Var = (zc3Var = this.b).S) != null && ((i = ad3Var.o0[0]) == 1 || i == 4)) {
            kyc.b(w24Var2, ad3Var.d.h, zc3Var.H.d());
            kyc.b(w24Var, ad3Var.d.i, -this.b.J.d());
            return;
        }
        if (l74Var.j) {
            zc3 zc3Var4 = this.b;
            if (zc3Var4.a) {
                mc3[] mc3VarArr = zc3Var4.P;
                mc3 mc3Var = mc3VarArr[0];
                mc3 mc3Var2 = mc3Var.f;
                if (mc3Var2 != null && mc3VarArr[1].f != null) {
                    boolean zV = zc3Var4.v();
                    zc3 zc3Var5 = this.b;
                    if (zV) {
                        w24Var2.f = zc3Var5.P[0].d();
                        w24Var.f = -this.b.P[1].d();
                        return;
                    }
                    w24 w24VarH = kyc.h(zc3Var5.P[0]);
                    if (w24VarH != null) {
                        kyc.b(w24Var2, w24VarH, this.b.P[0].d());
                    }
                    w24 w24VarH2 = kyc.h(this.b.P[1]);
                    if (w24VarH2 != null) {
                        kyc.b(w24Var, w24VarH2, -this.b.P[1].d());
                    }
                    w24Var2.b = true;
                    w24Var.b = true;
                    return;
                }
                if (mc3Var2 != null) {
                    w24 w24VarH3 = kyc.h(mc3Var);
                    if (w24VarH3 != null) {
                        kyc.b(w24Var2, w24VarH3, this.b.P[0].d());
                        kyc.b(w24Var, w24Var2, l74Var.g);
                        return;
                    }
                    return;
                }
                mc3 mc3Var3 = mc3VarArr[1];
                if (mc3Var3.f != null) {
                    w24 w24VarH4 = kyc.h(mc3Var3);
                    if (w24VarH4 != null) {
                        kyc.b(w24Var, w24VarH4, -this.b.P[1].d());
                        kyc.b(w24Var2, w24Var, -l74Var.g);
                        return;
                    }
                    return;
                }
                if ((zc3Var4 instanceof jp0) || zc3Var4.S == null || zc3Var4.g(7).f != null) {
                    return;
                }
                zc3 zc3Var6 = this.b;
                kyc.b(w24Var2, zc3Var6.S.d.h, zc3Var6.p());
                kyc.b(w24Var, w24Var2, l74Var.g);
                return;
            }
        }
        if (this.d == 3) {
            zc3 zc3Var7 = this.b;
            int i4 = zc3Var7.r;
            if (i4 == 2) {
                ad3 ad3Var4 = zc3Var7.S;
                if (ad3Var4 != null) {
                    l74 l74Var2 = ad3Var4.e.e;
                    arrayList2.add(l74Var2);
                    l74Var2.k.add(l74Var);
                    l74Var.b = true;
                    arrayList.add(w24Var2);
                    arrayList.add(w24Var);
                }
            } else if (i4 == 3) {
                if (zc3Var7.s == 3) {
                    w24Var2.a = this;
                    w24Var.a = this;
                    jpc jpcVar = zc3Var7.e;
                    jpcVar.h.a = this;
                    jpcVar.i.a = this;
                    l74Var.a = this;
                    if (zc3Var7.w()) {
                        arrayList2.add(this.b.e.e);
                        this.b.e.e.k.add(l74Var);
                        jpc jpcVar2 = this.b.e;
                        jpcVar2.e.a = this;
                        arrayList2.add(jpcVar2.h);
                        arrayList2.add(this.b.e.i);
                        this.b.e.h.k.add(l74Var);
                        this.b.e.i.k.add(l74Var);
                    } else {
                        boolean zV2 = this.b.v();
                        zc3 zc3Var8 = this.b;
                        if (zV2) {
                            zc3Var8.e.e.l.add(l74Var);
                            arrayList.add(this.b.e.e);
                        } else {
                            zc3Var8.e.e.l.add(l74Var);
                        }
                    }
                } else {
                    l74 l74Var3 = zc3Var7.e.e;
                    arrayList2.add(l74Var3);
                    l74Var3.k.add(l74Var);
                    this.b.e.h.k.add(l74Var);
                    this.b.e.i.k.add(l74Var);
                    l74Var.b = true;
                    arrayList.add(w24Var2);
                    arrayList.add(w24Var);
                    w24Var2.l.add(l74Var);
                    w24Var.l.add(l74Var);
                }
            }
        }
        zc3 zc3Var9 = this.b;
        mc3[] mc3VarArr2 = zc3Var9.P;
        mc3 mc3Var4 = mc3VarArr2[0];
        mc3 mc3Var5 = mc3Var4.f;
        if (mc3Var5 != null && mc3VarArr2[1].f != null) {
            boolean zV3 = zc3Var9.v();
            zc3 zc3Var10 = this.b;
            if (zV3) {
                w24Var2.f = zc3Var10.P[0].d();
                w24Var.f = -this.b.P[1].d();
                return;
            }
            w24 w24VarH5 = kyc.h(zc3Var10.P[0]);
            w24 w24VarH6 = kyc.h(this.b.P[1]);
            if (w24VarH5 != null) {
                w24VarH5.b(this);
            }
            if (w24VarH6 != null) {
                w24VarH6.b(this);
            }
            this.j = 4;
            return;
        }
        if (mc3Var5 != null) {
            w24 w24VarH7 = kyc.h(mc3Var4);
            if (w24VarH7 != null) {
                kyc.b(w24Var2, w24VarH7, this.b.P[0].d());
                c(w24Var, w24Var2, 1, l74Var);
                return;
            }
            return;
        }
        mc3 mc3Var6 = mc3VarArr2[1];
        if (mc3Var6.f != null) {
            w24 w24VarH8 = kyc.h(mc3Var6);
            if (w24VarH8 != null) {
                kyc.b(w24Var, w24VarH8, -this.b.P[1].d());
                c(w24Var2, w24Var, -1, l74Var);
                return;
            }
            return;
        }
        if ((zc3Var9 instanceof jp0) || (ad3Var2 = zc3Var9.S) == null) {
            return;
        }
        kyc.b(w24Var2, ad3Var2.d.h, zc3Var9.p());
        c(w24Var, w24Var2, 1, l74Var);
    }

    @Override // defpackage.kyc
    public final void e() {
        w24 w24Var = this.h;
        if (w24Var.j) {
            this.b.X = w24Var.g;
        }
    }

    @Override // defpackage.kyc
    public final void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.e.c();
        this.g = false;
    }

    @Override // defpackage.kyc
    public final boolean k() {
        return this.d != 3 || this.b.r == 0;
    }

    public final void n() {
        this.g = false;
        w24 w24Var = this.h;
        w24Var.c();
        w24Var.j = false;
        w24 w24Var2 = this.i;
        w24Var2.c();
        w24Var2.j = false;
        this.e.j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.b.g0;
    }
}
