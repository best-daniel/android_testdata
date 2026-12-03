package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cx5 {
    public static final List v = kv2.n(1000, 2000, 4000, 8000);
    public final boolean a;
    public boolean c;
    public boolean d;
    public boolean f;
    public int g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public int p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean b = false;
    public ax5 e = ax5.a;

    public cx5(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.c = z2;
        this.d = z3;
    }

    public static void h(kv5 kv5Var, ArrayList arrayList) {
        int iOrdinal = kv5Var.ordinal();
        if (iOrdinal == 0) {
            arrayList.add(new uv5(vw5.a));
        } else if (iOrdinal == 1 || iOrdinal == 6) {
            arrayList.add(new uv5(vw5.b));
        }
    }

    public final void a(ArrayList arrayList) {
        if (this.e == ax5.a && this.f && !this.n && !this.q && !this.s && this.b && this.d && this.c) {
            int i = this.g + 1;
            this.g = i;
            this.e = ax5.b;
            arrayList.add(new vv5(i));
        }
    }

    public final void b(ArrayList arrayList) {
        arrayList.add(ov5.a);
        if (!this.h || this.l) {
            return;
        }
        this.n = true;
        arrayList.add(nv5.a);
    }

    public final void c(ArrayList arrayList) {
        if (this.o) {
            arrayList.add(ov5.a);
            arrayList.add(qv5.a);
            this.e = ax5.g;
        } else {
            b(arrayList);
            this.e = ax5.a;
            a(arrayList);
        }
    }

    public final void d(vr5 vr5Var, ArrayList arrayList) {
        k(arrayList);
        this.e = ax5.f;
        arrayList.add(new pv5(vr5Var));
    }

    public final boolean e() {
        ax5 ax5Var = this.e;
        return ax5Var == ax5.c || ax5Var == ax5.d;
    }

    public final void f(kv5 kv5Var, ArrayList arrayList) {
        if (e()) {
            this.l = true;
            i(kv5Var, arrayList);
            return;
        }
        ax5 ax5Var = this.e;
        if (ax5Var == ax5.e) {
            if (this.o) {
                return;
            }
            this.l = true;
            h(kv5Var, arrayList);
            return;
        }
        if (this.n) {
            this.n = false;
            if (ax5Var == ax5.a) {
                h(kv5Var, arrayList);
                a(arrayList);
            }
        }
    }

    public final ArrayList g(uw5 uw5Var) {
        int iOrdinal;
        ArrayList arrayList = new ArrayList();
        ax5 ax5Var = this.e;
        ax5 ax5Var2 = ax5.g;
        if (ax5Var != ax5Var2) {
            boolean zEquals = uw5Var.equals(bw5.a);
            zw5 zw5Var = zw5.a;
            boolean z = this.a;
            if (!zEquals) {
                boolean zEquals2 = uw5Var.equals(pw5.a);
                ax5 ax5Var3 = ax5.f;
                ax5 ax5Var4 = ax5.b;
                ax5 ax5Var5 = ax5.a;
                ax5 ax5Var6 = ax5.e;
                if (!zEquals2) {
                    boolean z2 = uw5Var instanceof gw5;
                    bx5 bx5Var = bx5.b;
                    if (z2) {
                        boolean z3 = ((gw5) uw5Var).a;
                        if (z3 != this.b) {
                            this.b = z3;
                            if (z3) {
                                a(arrayList);
                            } else if (e()) {
                                i(kv5.y1, arrayList);
                            } else {
                                ax5 ax5Var7 = this.e;
                                if (ax5Var7 == ax5Var6) {
                                    arrayList.add(new lv5(bx5Var));
                                    c(arrayList);
                                } else if (ax5Var7 == ax5Var4) {
                                    this.e = ax5Var5;
                                }
                            }
                        }
                    } else if (uw5Var instanceof sw5) {
                        boolean z4 = ((sw5) uw5Var).a;
                        this.c = z4;
                        if (this.e == ax5Var4 && (!this.b || !this.d || !z4)) {
                            this.e = ax5Var5;
                        }
                        a(arrayList);
                    } else if (uw5Var instanceof fw5) {
                        boolean z5 = ((fw5) uw5Var).a;
                        this.d = z5;
                        if (this.e == ax5Var4 && (!this.b || !z5 || !this.c)) {
                            this.e = ax5Var5;
                        }
                        a(arrayList);
                    } else {
                        boolean z6 = uw5Var instanceof iw5;
                        vr5 vr5Var = vr5.GONE;
                        ax5 ax5Var8 = ax5.c;
                        rv5 rv5Var = rv5.a;
                        if (z6) {
                            iw5 iw5Var = (iw5) uw5Var;
                            int i = iw5Var.a;
                            yw5 yw5Var = iw5Var.b;
                            if (this.e == ax5Var4 && i == this.g) {
                                if (yw5Var instanceof ww5) {
                                    ww5 ww5Var = (ww5) yw5Var;
                                    vr5 vr5Var2 = ww5Var.a;
                                    if ((vr5Var2 == vr5Var || vr5Var2 == vr5.DENIED) && ww5Var.b) {
                                        arrayList.add(rv5Var);
                                    }
                                    d(vr5Var2, arrayList);
                                } else {
                                    if (!(yw5Var instanceof xw5)) {
                                        x21.d();
                                        return null;
                                    }
                                    this.h = ((xw5) yw5Var).a;
                                    this.i = false;
                                    this.j = false;
                                    this.k = false;
                                    this.l = false;
                                    this.m = false;
                                    this.e = ax5Var8;
                                    arrayList.add(yv5.a);
                                }
                            }
                        } else if (uw5Var.equals(mw5.a) || uw5Var.equals(hw5.a)) {
                            if (this.e == ax5Var8 && !this.i) {
                                this.i = true;
                                arrayList.add(xv5.a);
                            }
                        } else if (!uw5Var.equals(nw5.a)) {
                            boolean zEquals3 = uw5Var.equals(jw5.a);
                            vr5 vr5Var3 = vr5.BROKEN;
                            if (zEquals3) {
                                if (this.e == ax5Var8) {
                                    b(arrayList);
                                    d(vr5Var3, arrayList);
                                }
                            } else if (uw5Var.equals(ow5.a)) {
                                if (e()) {
                                    i(kv5.e, arrayList);
                                } else if (this.e == ax5Var6) {
                                    arrayList.add(new lv5(bx5Var));
                                    c(arrayList);
                                }
                            } else if (uw5Var.equals(kw5.a)) {
                                if (e() && this.h && !this.m) {
                                    i(kv5.d, arrayList);
                                }
                            } else if (uw5Var.equals(lw5.a)) {
                                if (this.h) {
                                    if (e()) {
                                        i(kv5.f, arrayList);
                                    } else if (this.e == ax5Var6) {
                                        arrayList.add(new lv5(bx5Var));
                                        c(arrayList);
                                    }
                                }
                            } else if (uw5Var instanceof ew5) {
                                if (e()) {
                                    this.j = ((ew5) uw5Var).a;
                                }
                            } else if (uw5Var instanceof rw5) {
                                int iOrdinal2 = ((rw5) uw5Var).a.ordinal();
                                if (iOrdinal2 == 0) {
                                    f(kv5.a, arrayList);
                                } else if (iOrdinal2 == 1) {
                                    f(kv5.b, arrayList);
                                } else if (iOrdinal2 == 2) {
                                    f(kv5.c, arrayList);
                                } else if (iOrdinal2 == 3) {
                                    f(kv5.g, arrayList);
                                } else if (iOrdinal2 == 4) {
                                    f(kv5.X, arrayList);
                                } else {
                                    if (iOrdinal2 != 5) {
                                        x21.d();
                                        return null;
                                    }
                                    if (this.n) {
                                        this.n = false;
                                        a(arrayList);
                                    }
                                }
                            } else if (uw5Var.equals(qw5.a)) {
                                f(kv5.Y, arrayList);
                            } else {
                                boolean z7 = uw5Var instanceof dw5;
                                ov5 ov5Var = ov5.a;
                                if (z7) {
                                    if (e()) {
                                        arrayList.add(ov5Var);
                                    } else {
                                        ax5 ax5Var9 = this.e;
                                        if (ax5Var9 == ax5Var6 && !this.o) {
                                            arrayList.add(new lv5(bx5Var));
                                            arrayList.add(ov5Var);
                                        } else if (this.n && (ax5Var9 == ax5Var5 || ax5Var9 == ax5Var3)) {
                                            this.n = false;
                                            if (ax5Var9 != ax5Var3) {
                                            }
                                        }
                                    }
                                    arrayList.add(rv5Var);
                                    d(vr5Var, arrayList);
                                } else if (uw5Var instanceof tw5) {
                                    int iOrdinal3 = ((tw5) uw5Var).a.ordinal();
                                    if (iOrdinal3 != 0) {
                                        if (iOrdinal3 != 1) {
                                            if (iOrdinal3 != 2) {
                                                if (iOrdinal3 != 3) {
                                                    if (iOrdinal3 != 4) {
                                                        x21.d();
                                                        return null;
                                                    }
                                                    if (this.t) {
                                                        this.t = false;
                                                        this.k = true;
                                                    }
                                                } else if (this.r) {
                                                    this.r = false;
                                                    if (this.s) {
                                                        this.s = false;
                                                        this.r = true;
                                                        arrayList.add(new zv5(bx5.d, 2000));
                                                        a(arrayList);
                                                    }
                                                }
                                            } else if (this.q) {
                                                this.q = false;
                                                a(arrayList);
                                            }
                                        } else if (this.e == ax5Var6) {
                                            c(arrayList);
                                        }
                                    } else if (this.u) {
                                        this.u = false;
                                        ax5 ax5Var10 = this.e;
                                        if (ax5Var10 == ax5Var8) {
                                            b(arrayList);
                                            d(vr5Var3, arrayList);
                                        } else if (ax5Var10 == ax5Var5) {
                                            if (this.n) {
                                                vr5Var3 = vr5.OFFLINE;
                                            }
                                            d(vr5Var3, arrayList);
                                        }
                                    }
                                } else {
                                    if (!uw5Var.equals(cw5.a)) {
                                        x21.d();
                                        return null;
                                    }
                                    k(arrayList);
                                    boolean zE = e();
                                    mv5 mv5Var = mv5.a;
                                    if (zE && this.h) {
                                        this.e = ax5Var6;
                                        this.o = true;
                                        arrayList.add(mv5Var);
                                        arrayList.add(tv5.a);
                                        arrayList.add(new zv5(bx5Var, 500));
                                    } else if (this.e != ax5Var6) {
                                        if (e()) {
                                            arrayList.add(ov5Var);
                                        }
                                        arrayList.add(qv5.a);
                                        this.e = ax5Var2;
                                    } else if (!this.o) {
                                        this.o = true;
                                        arrayList.add(mv5Var);
                                    }
                                }
                            }
                        } else if (this.e == ax5Var8 && this.i) {
                            this.e = ax5.d;
                            this.t = true;
                            arrayList.add(new wv5(zw5.b));
                            arrayList.add(new zv5(bx5.e, ModuleDescriptor.MODULE_VERSION));
                        }
                    }
                } else if (z && this.f) {
                    this.p = 0;
                    ax5 ax5Var11 = this.e;
                    nv5 nv5Var = nv5.a;
                    if (ax5Var11 == ax5Var3) {
                        this.e = ax5Var5;
                        arrayList.add(new wv5(zw5Var));
                        if (this.n) {
                            arrayList.add(nv5Var);
                        }
                        a(arrayList);
                    } else if (e()) {
                        i(kv5.Z, arrayList);
                    } else {
                        ax5 ax5Var12 = this.e;
                        if (ax5Var12 == ax5Var4) {
                            int i2 = this.g + 1;
                            this.g = i2;
                            arrayList.add(new vv5(i2));
                        } else if (ax5Var12 == ax5Var5 || ax5Var12 == ax5Var6) {
                            if (this.q) {
                                this.q = false;
                                arrayList.add(new lv5(bx5.c));
                            }
                            this.s = false;
                            if (this.e == ax5Var5) {
                                if (this.n) {
                                    arrayList.add(nv5Var);
                                }
                                a(arrayList);
                            }
                        }
                    }
                }
            } else if (!this.f) {
                this.f = true;
                if (z) {
                    arrayList.add(new wv5(zw5Var));
                    a(arrayList);
                } else {
                    d(vr5.UNSUPPORTED, arrayList);
                }
            }
            boolean z8 = this.c && this.d && ((iOrdinal = this.e.ordinal()) == 0 ? !(!this.f || (!this.n && this.b)) : !(iOrdinal != 2 || this.j));
            bx5 bx5Var2 = bx5.a;
            if (z8 && !this.u) {
                this.u = true;
                arrayList.add(new zv5(bx5Var2, 20000));
                return arrayList;
            }
            if (!z8 && this.u) {
                this.u = false;
                arrayList.add(new lv5(bx5Var2));
            }
        }
        return arrayList;
    }

    public final void i(kv5 kv5Var, ArrayList arrayList) {
        boolean z = this.k;
        if (z) {
            this.p = 0;
        }
        ArrayList arrayList2 = new ArrayList();
        kv5 kv5Var2 = kv5.f;
        kv5 kv5Var3 = kv5.e;
        kv5 kv5Var4 = kv5.d;
        kv5 kv5Var5 = kv5.c;
        kv5 kv5Var6 = kv5.b;
        kv5 kv5Var7 = kv5.a;
        if ((kv5Var == kv5Var7 || kv5Var == kv5Var6 || kv5Var == kv5Var5 || kv5Var == kv5Var4 || kv5Var == kv5Var3 || kv5Var == kv5Var2) && !z) {
            int i = this.p;
            int i2 = i + 1;
            this.p = i2;
            if (i2 >= 5) {
                if (kv5Var == kv5Var7 || kv5Var == kv5Var6 || kv5Var == kv5Var5) {
                    arrayList.add(sv5.a);
                    return;
                } else {
                    if (kv5Var == kv5Var4) {
                        this.m = true;
                        return;
                    }
                    j(arrayList);
                    b(arrayList);
                    d(vr5.BROKEN, arrayList);
                    return;
                }
            }
            this.q = true;
            arrayList2.add(new zv5(bx5.c, ((Number) v.get(i)).intValue()));
        } else if (kv5Var == kv5.g || kv5Var == kv5.X || kv5Var == kv5.Y) {
            if (this.r) {
                this.s = true;
            } else {
                this.r = true;
                arrayList2.add(new zv5(bx5.d, 2000));
            }
        }
        j(arrayList);
        h(kv5Var, arrayList);
        arrayList.add(new wv5(zw5.a));
        ov2.A(arrayList, arrayList2);
        if (!this.h || kv5Var == kv5Var3 || kv5Var == kv5Var2 || kv5Var == kv5.y1) {
            b(arrayList);
            this.e = ax5.a;
            a(arrayList);
        } else {
            this.e = ax5.e;
            this.o = false;
            arrayList.add(tv5.a);
            arrayList.add(new zv5(bx5.b, 500));
        }
    }

    public final void j(ArrayList arrayList) {
        if (this.t) {
            this.t = false;
            arrayList.add(new lv5(bx5.e));
        }
    }

    public final void k(ArrayList arrayList) {
        j(arrayList);
        if (this.q) {
            this.q = false;
            arrayList.add(new lv5(bx5.c));
        }
        if (this.r) {
            this.r = false;
            arrayList.add(new lv5(bx5.d));
        }
        this.s = false;
    }
}
