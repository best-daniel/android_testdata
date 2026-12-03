package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ac4 extends u14 implements e59, x76, c63, wd5 {
    public an8 E1;
    public Function1 F1;
    public boolean G1;
    public r58 H1;
    public xd5 I1;
    public l21 J1;
    public cc4 K1;
    public boolean L1;
    public boolean M1;
    public xa4 N1;
    public ab4 O1;
    public za4 P1;
    public ya4 Q1;
    public oof R1;
    public z86 S1;
    public zq U1;
    public w76 V1;
    public long T1 = 9205357640488583168L;
    public long W1 = 0;

    public ac4(Function1 function1, boolean z, r58 r58Var, an8 an8Var) {
        this.E1 = an8Var;
        this.F1 = function1;
        this.G1 = z;
        this.H1 = r58Var;
    }

    public static void h1(ac4 ac4Var, b59 b59Var, long j, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = 0;
        }
        za4 za4Var = ac4Var.P1;
        if (za4Var == null) {
            za4Var = new za4();
            za4Var.b = null;
            za4Var.c = Long.MAX_VALUE;
            za4Var.d = false;
            ac4Var.P1 = za4Var;
        }
        za4Var.b = b59Var;
        za4Var.c = j;
        zq zqVar = ac4Var.U1;
        an8 an8Var = ac4Var.E1;
        if (zqVar == null) {
            ac4Var.U1 = new zq(an8Var, 2);
        } else {
            zqVar.c = an8Var;
            zqVar.b = j2;
        }
        za4Var.d = false;
        ac4Var.R1 = za4Var;
    }

    @Override // defpackage.wd5
    public final boolean C(p76 p76Var) {
        return cve.f(p76Var) && this.G1;
    }

    @Override // defpackage.e59
    public final void M() {
        if (this.M1) {
            f1();
            if (this.L1) {
                o1().m(hb4.a);
            }
            this.S1 = null;
        }
        this.M1 = false;
    }

    @Override // defpackage.t08
    public final void T0() {
        this.L1 = false;
        d1();
        this.W1 = 0L;
        xd5 xd5Var = this.I1;
        if (xd5Var != null) {
            b1(xd5Var);
        }
        this.I1 = null;
    }

    @Override // defpackage.wd5
    public final boolean Y(b59 b59Var) {
        if (cqf.c(b59Var)) {
            return this.G1;
        }
        if (!cqf.e(b59Var)) {
            if (this.U1 == null) {
                this.U1 = new zq(this.E1, 2);
            }
            float f = ((usc) ijf.d(this, h63.t)).f();
            long jG = cqf.g(b59Var, false);
            zq zqVar = this.U1;
            if (zqVar == null) {
                oq3.n("Touch slop detector not initialized.");
                return false;
            }
            if (!nh8.c(zqVar.G(f, jG, false), 9205357640488583168L)) {
                long jG2 = nh8.g(zqVar.b, jG);
                double dAtan2 = ((double) (((float) Math.atan2(Math.abs(Float.intBitsToFloat((int) (jG2 & 4294967295L))), Math.abs(Float.intBitsToFloat((int) (jG2 >> 32))))) * 180.0f)) / 3.141592653589793d;
                an8 an8Var = (an8) zqVar.c;
                int i = an8Var == null ? -1 : iac.a[an8Var.ordinal()];
                if (i == 1 ? dAtan2 < 30.0d : !(i != 2 || dAtan2 <= 30.0d)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void d1() {
        cc4 cc4Var = this.K1;
        if (cc4Var != null) {
            r58 r58Var = this.H1;
            if (r58Var != null) {
                ((s58) r58Var).b(new bc4(cc4Var));
            }
            this.K1 = null;
        }
    }

    public abstract Object e1(zb4 zb4Var, zb4 zb4Var2);

    public final void f1() {
        xa4 xa4Var = this.N1;
        wa4 wa4Var = wa4.c;
        if (xa4Var == null) {
            xa4Var = new xa4();
            xa4Var.b = wa4Var;
            xa4Var.c = false;
            this.N1 = xa4Var;
        }
        xa4Var.b = wa4Var;
        xa4Var.c = false;
        this.R1 = xa4Var;
    }

    public final void g1(b59 b59Var, long j, zq zqVar) {
        ya4 ya4Var = this.Q1;
        if (ya4Var == null) {
            ya4Var = new ya4();
            ya4Var.b = null;
            ya4Var.c = Long.MAX_VALUE;
            this.Q1 = ya4Var;
        }
        ya4Var.b = b59Var;
        ya4Var.c = j;
        zqVar.b = 0L;
        this.R1 = ya4Var;
    }

    public final void i1(lb4 lb4Var) {
        if ((lb4Var instanceof jb4) && !this.L1) {
            this.L1 = true;
            t1();
        }
        o1().m(lb4Var);
    }

    public abstract void j1(long j);

    public abstract void k1(kb4 kb4Var);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l1(kf3 kf3Var) {
        wb4 wb4Var;
        if (kf3Var instanceof wb4) {
            wb4Var = (wb4) kf3Var;
            int i = wb4Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                wb4Var.c = i - Integer.MIN_VALUE;
            } else {
                wb4Var = new wb4(this, kf3Var);
            }
        } else {
            wb4Var = new wb4(this, kf3Var);
        }
        Object obj = wb4Var.a;
        int i2 = wb4Var.c;
        if (i2 == 0) {
            mwc.g(obj);
            cc4 cc4Var = this.K1;
            if (cc4Var != null) {
                r58 r58Var = this.H1;
                if (r58Var != null) {
                    bc4 bc4Var = new bc4(cc4Var);
                    wb4Var.c = 1;
                    Object objA = ((s58) r58Var).a(bc4Var, wb4Var);
                    zh3 zh3Var = zh3.a;
                    if (objA == zh3Var) {
                        return zh3Var;
                    }
                }
            }
            k1(new kb4(0L, false));
            return iic.a;
        }
        if (i2 != 1) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        this.K1 = null;
        k1(new kb4(0L, false));
        return iic.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m1(jb4 jb4Var, kf3 kf3Var) {
        xb4 xb4Var;
        r58 r58Var;
        cc4 cc4Var;
        jb4 jb4Var2;
        cc4 cc4Var2;
        if (kf3Var instanceof xb4) {
            xb4Var = (xb4) kf3Var;
            int i = xb4Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                xb4Var.e = i - Integer.MIN_VALUE;
            } else {
                xb4Var = new xb4(this, kf3Var);
            }
        } else {
            xb4Var = new xb4(this, kf3Var);
        }
        Object obj = xb4Var.c;
        int i2 = xb4Var.e;
        zh3 zh3Var = zh3.a;
        if (i2 == 0) {
            mwc.g(obj);
            cc4 cc4Var3 = this.K1;
            if (cc4Var3 != null && (r58Var = this.H1) != null) {
                bc4 bc4Var = new bc4(cc4Var3);
                xb4Var.a = jb4Var;
                xb4Var.e = 1;
                if (((s58) r58Var).a(bc4Var, xb4Var) != zh3Var) {
                }
                return zh3Var;
            }
            this.K1 = cc4Var;
            j1(jb4Var.a);
            return iic.a;
        }
        if (i2 == 1) {
            jb4Var = xb4Var.a;
            mwc.g(obj);
        } else {
            if (i2 != 2) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            cc4Var2 = xb4Var.b;
            jb4Var2 = xb4Var.a;
            mwc.g(obj);
        }
        cc4Var = cc4Var2;
        jb4Var = jb4Var2;
        this.K1 = cc4Var;
        j1(jb4Var.a);
        return iic.a;
        cc4Var = new cc4();
        r58 r58Var2 = this.H1;
        if (r58Var2 != null) {
            xb4Var.a = jb4Var;
            xb4Var.b = cc4Var;
            xb4Var.e = 2;
            if (((s58) r58Var2).a(cc4Var, xb4Var) != zh3Var) {
                jb4Var2 = jb4Var;
                cc4Var2 = cc4Var;
                cc4Var = cc4Var2;
                jb4Var = jb4Var2;
            }
            return zh3Var;
        }
        this.K1 = cc4Var;
        j1(jb4Var.a);
        return iic.a;
    }

    @Override // defpackage.x76
    public final void n0() {
        w76 w76Var = this.V1;
        if (w76Var != null) {
            w76Var.a();
            ac4 ac4Var = w76Var.a;
            if (ac4Var.L1) {
                ac4Var.i1(hb4.a);
            }
            w76Var.g = null;
            the theVar = w76Var.k;
            theVar.b = 0;
            ((v58) theVar.c).b = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n1(kb4 kb4Var, kf3 kf3Var) {
        yb4 yb4Var;
        if (kf3Var instanceof yb4) {
            yb4Var = (yb4) kf3Var;
            int i = yb4Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                yb4Var.d = i - Integer.MIN_VALUE;
            } else {
                yb4Var = new yb4(this, kf3Var);
            }
        } else {
            yb4Var = new yb4(this, kf3Var);
        }
        Object obj = yb4Var.b;
        int i2 = yb4Var.d;
        if (i2 == 0) {
            mwc.g(obj);
            cc4 cc4Var = this.K1;
            if (cc4Var != null) {
                r58 r58Var = this.H1;
                if (r58Var != null) {
                    dc4 dc4Var = new dc4(cc4Var);
                    yb4Var.a = kb4Var;
                    yb4Var.d = 1;
                    Object objA = ((s58) r58Var).a(dc4Var, yb4Var);
                    zh3 zh3Var = zh3.a;
                    if (objA == zh3Var) {
                        return zh3Var;
                    }
                }
            }
            k1(kb4Var);
            return iic.a;
        }
        if (i2 != 1) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kb4Var = yb4Var.a;
        mwc.g(obj);
        this.K1 = null;
        k1(kb4Var);
        return iic.a;
    }

    public final wo1 o1() {
        l21 l21Var = this.J1;
        if (l21Var != null) {
            return l21Var;
        }
        oq3.n("Events channel not initialized.");
        return null;
    }

    public final z86 p1() {
        z86 z86Var = this.S1;
        if (z86Var != null) {
            return z86Var;
        }
        oq3.n("Velocity Tracker not initialized.");
        return null;
    }

    public final void q1(long j, b59 b59Var) {
        long jX = anf.i(this.a).x(0L);
        if (!nh8.c(this.T1, 9205357640488583168L) && !nh8.c(jX, this.T1)) {
            this.W1 = nh8.g(this.W1, nh8.f(jX, this.T1));
        }
        this.T1 = jX;
        vjf.d(p1(), b59Var, this.W1);
        o1().m(new ib4(j, false));
    }

    public final void r1(b59 b59Var, b59 b59Var2, long j) {
        if (this.S1 == null) {
            this.S1 = new z86(29);
        }
        vjf.d(p1(), b59Var, 0L);
        long jF = nh8.f(b59Var2.c, j);
        this.W1 = 0L;
        if (((Boolean) this.F1.invoke(new k59(b59Var.i))).booleanValue()) {
            if (!this.L1) {
                if (this.J1 == null) {
                    this.J1 = a4f.a(Integer.MAX_VALUE, null, null, 6);
                }
                t1();
            }
            this.T1 = anf.i(this).x(0L);
            o1().m(new jb4(jF));
        }
    }

    public abstract boolean s1();

    public final void t1() {
        this.L1 = true;
        if (this.J1 == null) {
            this.J1 = a4f.a(Integer.MAX_VALUE, null, null, 6);
        }
        wye.e(O0(), null, null, new zb4(this, null), 3);
    }

    public final void u1(Function1 function1, boolean z, r58 r58Var, an8 an8Var, boolean z2) {
        this.F1 = function1;
        boolean z3 = true;
        if (this.G1 != z) {
            this.G1 = z;
            if (!z) {
                d1();
                this.V1 = null;
            }
            z2 = true;
        }
        if (!rg6.d(this.H1, r58Var)) {
            d1();
            this.H1 = r58Var;
        }
        if (this.E1 != an8Var) {
            this.E1 = an8Var;
        } else {
            z3 = z2;
        }
        if (z3) {
            boolean z4 = this.M1;
            hb4 hb4Var = hb4.a;
            if (z4) {
                f1();
                if (this.L1) {
                    o1().m(hb4Var);
                }
                this.S1 = null;
            }
            w76 w76Var = this.V1;
            if (w76Var != null) {
                w76Var.a();
                ac4 ac4Var = w76Var.a;
                if (ac4Var.L1) {
                    ac4Var.i1(hb4Var);
                }
                w76Var.g = null;
                the theVar = w76Var.k;
                theVar.b = 0;
                ((v58) theVar.c).b = 0;
            }
        }
    }

    @Override // defpackage.x76
    public final void x(jn jnVar, u49 u49Var) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        r76 r76Var;
        int i = jnVar.b;
        ArrayList arrayList = (ArrayList) jnVar.c;
        if (this.I1 == null) {
            xd5 xd5Var = new xd5(this);
            a1(xd5Var);
            this.I1 = xd5Var;
        }
        if (this.G1) {
            w76 w76Var = this.V1;
            if (w76Var == null) {
                w76Var = new w76(this);
                this.V1 = w76Var;
            }
            w76 w76Var2 = w76Var;
            ac4 ac4Var = w76Var2.a;
            yue yueVar = w76Var2.f;
            Object obj6 = yueVar;
            if (yueVar == null) {
                r76 r76Var2 = w76Var2.b;
                if (r76Var2 == null) {
                    r76Var = r76Var2;
                    r76 r76Var3 = new r76();
                    r76Var3.c = q76.c;
                    r76Var3.d = false;
                    w76Var2.b = r76Var3;
                    r76Var = r76Var3;
                }
                r76Var = r76Var2;
                w76Var2.f = r76Var;
                obj6 = r76Var;
            }
            boolean z = obj6 instanceof r76;
            u49 u49Var2 = u49.a;
            boolean z2 = true;
            u49 u49Var3 = u49.b;
            if (z) {
                r76 r76Var4 = (r76) obj6;
                if (arrayList.isEmpty()) {
                    return;
                }
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    if (!cve.f((p76) arrayList.get(i2))) {
                        return;
                    }
                }
                p76 p76Var = (p76) jv2.N(arrayList);
                int i3 = v76.a[r76Var4.c.ordinal()];
                q76 q76Var = q76.b;
                q76 q76Var2 = q76.a;
                q76 q76Var3 = i3 == 1 ? !ac4Var.s1() ? q76Var2 : q76Var : r76Var4.c;
                r76Var4.c = q76Var3;
                if (u49Var == u49Var2 && q76Var3 == q76Var) {
                    p76Var.i = true;
                    r76Var4.d = true;
                }
                if (u49Var == u49Var3) {
                    if (q76Var3 == q76Var2) {
                        w76.c(w76Var2, p76Var, p76Var.a, 0L, 12);
                        return;
                    }
                    if (r76Var4.d) {
                        w76Var2.f(p76Var, p76Var, new o76(i), 0L);
                        w76Var2.e(p76Var, new o76(i), 0L);
                        long j = p76Var.a;
                        u76 u76Var = w76Var2.c;
                        if (u76Var == null) {
                            u76Var = new u76();
                            u76Var.c = Long.MAX_VALUE;
                            w76Var2.c = u76Var;
                        }
                        u76Var.c = j;
                        w76Var2.f = u76Var;
                        return;
                    }
                    return;
                }
                return;
            }
            boolean z3 = obj6 instanceof t76;
            u49 u49Var4 = u49.c;
            if (!z3) {
                if (obj6 instanceof s76) {
                    s76 s76Var = (s76) obj6;
                    if (u49Var != u49Var4) {
                        return;
                    }
                    int size2 = arrayList.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        if (((p76) arrayList.get(i4)).i) {
                            z2 = false;
                            break;
                        }
                    }
                    int size3 = arrayList.size();
                    for (int i5 = 0; i5 < size3; i5++) {
                        if (((p76) arrayList.get(i5)).d) {
                            if (arrayList.isEmpty()) {
                                break;
                            }
                            if (z2) {
                                long jI = cve.i((p76) jv2.N(arrayList), ac4Var.E1, new o76(i));
                                p76 p76Var2 = s76Var.c;
                                p76Var2.getClass();
                                long jF = nh8.f(jI, cve.i(p76Var2, ac4Var.E1, new o76(i)));
                                p76 p76Var3 = s76Var.c;
                                if (p76Var3 != null) {
                                    w76.c(w76Var2, p76Var3, s76Var.d, jF, 8);
                                    return;
                                } else {
                                    oq3.n("AwaitGesturePickup.initialDown was not initialized.");
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    w76Var2.a();
                    return;
                }
                if (!(obj6 instanceof u76)) {
                    x21.d();
                    return;
                }
                u76 u76Var2 = (u76) obj6;
                if (u49Var != u49Var3) {
                    return;
                }
                long j2 = u76Var2.c;
                int size4 = arrayList.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size4) {
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i6);
                    if (a59.b(((p76) obj).a, j2)) {
                        break;
                    } else {
                        i6++;
                    }
                }
                p76 p76Var4 = (p76) obj;
                if (p76Var4 == null) {
                    return;
                }
                boolean zG = cve.g(p76Var4);
                hb4 hb4Var = hb4.a;
                if (!zG) {
                    if (p76Var4.i) {
                        ac4Var.i1(hb4Var);
                        return;
                    } else {
                        if (nh8.d(cve.h(p76Var4, ac4Var.E1, new o76(i), true)) == 0.0f) {
                            return;
                        }
                        w76Var2.e(p76Var4, new o76(i), cve.h(p76Var4, ac4Var.E1, new o76(i), false));
                        p76Var4.i = true;
                        return;
                    }
                }
                int size5 = arrayList.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size5) {
                        obj2 = null;
                        break;
                    }
                    obj2 = arrayList.get(i7);
                    if (((p76) obj2).d) {
                        break;
                    } else {
                        i7++;
                    }
                }
                p76 p76Var5 = (p76) obj2;
                if (p76Var5 != null) {
                    u76Var2.c = p76Var5.a;
                    return;
                }
                if (p76Var4.i || !cve.g(p76Var4)) {
                    ac4Var.i1(hb4Var);
                } else {
                    cve.e(w76Var2.d(), p76Var4, ac4Var.E1, new o76(i), w76Var2.j, w76Var2.l);
                    float fE = ((usc) ijf.d(ac4Var, h63.t)).e();
                    long jV = w76Var2.d().v(ujf.c(fE, fE));
                    re0 re0Var = (re0) w76Var2.d().a;
                    woc wocVar = (woc) re0Var.b;
                    bp3[] bp3VarArr = wocVar.d;
                    x40.s(0, bp3VarArr.length, null, bp3VarArr);
                    wocVar.e = 0;
                    woc wocVar2 = (woc) re0Var.c;
                    bp3[] bp3VarArr2 = wocVar2.d;
                    x40.s(0, bp3VarArr2.length, null, bp3VarArr2);
                    wocVar2.e = 0;
                    re0Var.a = 0L;
                    ac4Var.i1(new kb4(ic4.a(jV), true));
                }
                w76Var2.a();
                return;
            }
            t76 t76Var = (t76) obj6;
            if (u49Var == u49Var2) {
                return;
            }
            int size6 = arrayList.size();
            int i8 = 0;
            while (true) {
                if (i8 >= size6) {
                    obj3 = null;
                    break;
                }
                obj3 = arrayList.get(i8);
                if (a59.b(((p76) obj3).a, t76Var.d)) {
                    break;
                } else {
                    i8++;
                }
            }
            p76 p76Var6 = (p76) obj3;
            if (p76Var6 == null) {
                int size7 = arrayList.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size7) {
                        obj5 = null;
                        break;
                    }
                    obj5 = arrayList.get(i9);
                    if (((p76) obj5).d) {
                        break;
                    } else {
                        i9++;
                    }
                }
                p76Var6 = (p76) obj5;
                if (p76Var6 == null) {
                    w76Var2.a();
                    return;
                }
                t76Var.d = p76Var6.a;
            }
            p76 p76Var7 = p76Var6;
            if (u49Var == u49Var3) {
                if (p76Var7.i) {
                    p76 p76Var8 = t76Var.c;
                    if (p76Var8 == null) {
                        oq3.n("AwaitTouchSlop.initialDown was not initialized");
                        return;
                    }
                    long j3 = t76Var.d;
                    zq zqVar = w76Var2.i;
                    if (zqVar == null) {
                        oq3.n("AwaitTouchSlop.touchSlopDetector was not initialized");
                        return;
                    }
                    w76Var2.b(p76Var8, j3, zqVar);
                } else if (cve.g(p76Var7)) {
                    int size8 = arrayList.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 >= size8) {
                            obj4 = null;
                            break;
                        }
                        Object obj7 = arrayList.get(i10);
                        if (((p76) obj7).d) {
                            obj4 = obj7;
                            break;
                        }
                        i10++;
                    }
                    p76 p76Var9 = (p76) obj4;
                    if (p76Var9 == null) {
                        w76Var2.a();
                    } else {
                        t76Var.d = p76Var9.a;
                    }
                } else {
                    usc uscVar = (usc) ijf.d(ac4Var, h63.t);
                    float f = ub4.a;
                    float f2 = uscVar.f();
                    zq zqVar2 = w76Var2.i;
                    if (zqVar2 == null) {
                        oq3.n("Touch slop detector not initialized.");
                        return;
                    }
                    long jG = zqVar2.G(f2, cve.h(p76Var7, ac4Var.E1, new o76(i), true), true);
                    if ((9223372034707292159L & jG) != 9205357640488583168L) {
                        p76Var7.i = true;
                        p76 p76Var10 = t76Var.c;
                        p76Var10.getClass();
                        w76Var2.f(p76Var10, p76Var7, new o76(i), jG);
                        w76Var2.e(p76Var7, new o76(i), jG);
                        long j4 = p76Var7.a;
                        u76 u76Var3 = w76Var2.c;
                        if (u76Var3 == null) {
                            u76Var3 = new u76();
                            u76Var3.c = Long.MAX_VALUE;
                            w76Var2.c = u76Var3;
                        }
                        u76Var3.c = j4;
                        w76Var2.f = u76Var3;
                    } else {
                        t76Var.e = true;
                    }
                }
            }
            if (u49Var == u49Var4 && t76Var.e) {
                if (!p76Var7.i) {
                    t76Var.e = false;
                    return;
                }
                p76 p76Var11 = t76Var.c;
                if (p76Var11 == null) {
                    oq3.n("AwaitTouchSlop.initialDown was not initialized");
                    return;
                }
                long j5 = t76Var.d;
                zq zqVar3 = w76Var2.i;
                if (zqVar3 != null) {
                    w76Var2.b(p76Var11, j5, zqVar3);
                } else {
                    oq3.n("AwaitTouchSlop.touchSlopDetector was not initialized");
                }
            }
        }
    }

    @Override // defpackage.e59
    public void z(t49 t49Var, u49 u49Var, long j) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        xa4 xa4Var;
        boolean z = true;
        this.M1 = true;
        if (this.I1 == null) {
            xd5 xd5Var = new xd5(this);
            a1(xd5Var);
            this.I1 = xd5Var;
        }
        if (this.G1) {
            oof oofVar = this.R1;
            if (oofVar == null) {
                xa4 xa4Var2 = this.N1;
                if (xa4Var2 == null) {
                    obj = oofVar;
                    xa4Var = xa4Var2;
                    xa4 xa4Var3 = new xa4();
                    xa4Var3.b = wa4.c;
                    xa4Var3.c = false;
                    this.N1 = xa4Var3;
                    xa4Var = xa4Var3;
                }
                obj = oofVar;
                xa4Var = xa4Var2;
                this.R1 = xa4Var;
                obj = xa4Var;
            }
            obj = oofVar;
            boolean z2 = obj instanceof xa4;
            u49 u49Var2 = u49.a;
            u49 u49Var3 = u49.b;
            if (z2) {
                xa4 xa4Var4 = (xa4) obj;
                if (!t49Var.a.isEmpty() && hzb.f(t49Var, false, false)) {
                    b59 b59Var = (b59) jv2.N(t49Var.a);
                    int i = vb4.a[xa4Var4.b.ordinal()];
                    wa4 wa4Var = wa4.b;
                    wa4 wa4Var2 = wa4.a;
                    wa4 wa4Var3 = i == 1 ? !s1() ? wa4Var2 : wa4Var : xa4Var4.b;
                    xa4Var4.b = wa4Var3;
                    if (u49Var == u49Var2 && wa4Var3 == wa4Var) {
                        b59Var.a();
                        xa4Var4.c = true;
                    }
                    if (u49Var == u49Var3) {
                        if (wa4Var3 == wa4Var2) {
                            h1(this, b59Var, b59Var.a, 0L, 12);
                            return;
                        }
                        if (xa4Var4.c) {
                            r1(b59Var, b59Var, 0L);
                            q1(0L, b59Var);
                            long j2 = b59Var.a;
                            ab4 ab4Var = this.O1;
                            if (ab4Var == null) {
                                ab4Var = new ab4();
                                ab4Var.b = Long.MAX_VALUE;
                                this.O1 = ab4Var;
                            }
                            ab4Var.b = j2;
                            this.R1 = ab4Var;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            boolean z3 = obj instanceof za4;
            u49 u49Var4 = u49.c;
            if (!z3) {
                if (obj instanceof ya4) {
                    ya4 ya4Var = (ya4) obj;
                    if (u49Var != u49Var4) {
                        return;
                    }
                    List list = t49Var.a;
                    int size = list.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        if (((b59) list.get(i2)).b()) {
                            z = false;
                            break;
                        }
                    }
                    int size2 = list.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        if (((b59) list.get(i3)).d) {
                            if (list.isEmpty()) {
                                break;
                            }
                            if (z) {
                                long j3 = ((b59) jv2.N(list)).c;
                                b59 b59Var2 = ya4Var.b;
                                b59Var2.getClass();
                                long jF = nh8.f(j3, b59Var2.c);
                                b59 b59Var3 = ya4Var.b;
                                if (b59Var3 != null) {
                                    h1(this, b59Var3, ya4Var.c, jF, 8);
                                    return;
                                } else {
                                    oq3.n("AwaitGesturePickup.initialDown was not initialized.");
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    f1();
                    return;
                }
                if (!(obj instanceof ab4)) {
                    x21.d();
                    return;
                }
                ab4 ab4Var2 = (ab4) obj;
                if (u49Var != u49Var3) {
                    return;
                }
                long j4 = ab4Var2.b;
                List list2 = t49Var.a;
                int size3 = list2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list2.get(i4);
                    if (a59.b(((b59) obj2).a, j4)) {
                        break;
                    } else {
                        i4++;
                    }
                }
                b59 b59Var4 = (b59) obj2;
                if (b59Var4 == null) {
                    return;
                }
                boolean zE = cqf.e(b59Var4);
                Object obj7 = hb4.a;
                if (!zE) {
                    if (b59Var4.b()) {
                        o1().m(obj7);
                        return;
                    } else {
                        if (nh8.d(cqf.g(b59Var4, true)) == 0.0f) {
                            return;
                        }
                        q1(cqf.g(b59Var4, false), b59Var4);
                        b59Var4.a();
                        return;
                    }
                }
                List list3 = t49Var.a;
                int size4 = list3.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size4) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list3.get(i5);
                    if (((b59) obj3).d) {
                        break;
                    } else {
                        i5++;
                    }
                }
                b59 b59Var5 = (b59) obj3;
                if (b59Var5 != null) {
                    ab4Var2.b = b59Var5.a;
                    return;
                }
                if (b59Var4.b() || !cqf.e(b59Var4)) {
                    o1().m(obj7);
                } else {
                    vjf.d(p1(), b59Var4, 0L);
                    float fE = ((usc) ijf.d(this, h63.t)).e();
                    long jV = p1().v(ujf.c(fE, fE));
                    re0 re0Var = (re0) p1().a;
                    woc wocVar = (woc) re0Var.b;
                    bp3[] bp3VarArr = wocVar.d;
                    x40.s(0, bp3VarArr.length, null, bp3VarArr);
                    wocVar.e = 0;
                    woc wocVar2 = (woc) re0Var.c;
                    bp3[] bp3VarArr2 = wocVar2.d;
                    x40.s(0, bp3VarArr2.length, null, bp3VarArr2);
                    wocVar2.e = 0;
                    re0Var.a = 0L;
                    o1().m(new kb4(ic4.a(jV), false));
                    this.M1 = false;
                }
                f1();
                return;
            }
            za4 za4Var = (za4) obj;
            if (u49Var == u49Var2) {
                return;
            }
            List list4 = t49Var.a;
            int size5 = list4.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size5) {
                    obj4 = null;
                    break;
                }
                obj4 = list4.get(i6);
                int i7 = size5;
                if (a59.b(((b59) obj4).a, za4Var.c)) {
                    break;
                }
                i6++;
                size5 = i7;
            }
            b59 b59Var6 = (b59) obj4;
            if (b59Var6 == null) {
                int size6 = list4.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list4.get(i8);
                    if (((b59) obj6).d) {
                        break;
                    } else {
                        i8++;
                    }
                }
                b59Var6 = (b59) obj6;
                if (b59Var6 == null) {
                    f1();
                    return;
                }
                za4Var.c = b59Var6.a;
            }
            if (u49Var == u49Var3) {
                if (b59Var6.b()) {
                    b59 b59Var7 = za4Var.b;
                    if (b59Var7 == null) {
                        oq3.n("AwaitTouchSlop.initialDown was not initialized");
                        return;
                    }
                    long j5 = za4Var.c;
                    zq zqVar = this.U1;
                    if (zqVar == null) {
                        oq3.n("AwaitTouchSlop.touchSlopDetector was not initialized");
                        return;
                    }
                    g1(b59Var7, j5, zqVar);
                } else if (cqf.e(b59Var6)) {
                    int size7 = list4.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size7) {
                            obj5 = null;
                            break;
                        }
                        Object obj8 = list4.get(i9);
                        if (((b59) obj8).d) {
                            obj5 = obj8;
                            break;
                        }
                        i9++;
                    }
                    b59 b59Var8 = (b59) obj5;
                    if (b59Var8 == null) {
                        f1();
                    } else {
                        za4Var.c = b59Var8.a;
                    }
                } else {
                    float fG = ub4.g((usc) ijf.d(this, h63.t), b59Var6.i);
                    zq zqVar2 = this.U1;
                    if (zqVar2 == null) {
                        oq3.n("Touch slop detector not initialized.");
                        return;
                    }
                    long jG = zqVar2.G(fG, cqf.g(b59Var6, true), true);
                    if ((9223372034707292159L & jG) != 9205357640488583168L) {
                        boolean zY = Y(b59Var6);
                        ydc ydcVarF = kv2.f(this, xd5.D1);
                        xd5 xd5Var2 = ydcVarF instanceof xd5 ? (xd5) ydcVarF : null;
                        wd5 wd5Var = xd5Var2 != null ? xd5Var2.C1 : null;
                        boolean z4 = wd5Var != null && wd5Var.Y(b59Var6);
                        if (zY || !z4) {
                            b59Var6.a();
                            b59 b59Var9 = za4Var.b;
                            b59Var9.getClass();
                            r1(b59Var9, b59Var6, jG);
                            q1(jG, b59Var6);
                            long j6 = b59Var6.a;
                            ab4 ab4Var3 = this.O1;
                            if (ab4Var3 == null) {
                                ab4Var3 = new ab4();
                                ab4Var3.b = Long.MAX_VALUE;
                                this.O1 = ab4Var3;
                            }
                            ab4Var3.b = j6;
                            this.R1 = ab4Var3;
                        } else {
                            za4Var.d = true;
                        }
                    } else {
                        za4Var.d = true;
                    }
                }
            }
            if (u49Var == u49Var4 && za4Var.d) {
                if (!b59Var6.b()) {
                    za4Var.d = false;
                    return;
                }
                b59 b59Var10 = za4Var.b;
                if (b59Var10 == null) {
                    oq3.n("AwaitTouchSlop.initialDown was not initialized");
                    return;
                }
                long j7 = za4Var.c;
                zq zqVar3 = this.U1;
                if (zqVar3 != null) {
                    g1(b59Var10, j7, zqVar3);
                } else {
                    oq3.n("AwaitTouchSlop.touchSlopDetector was not initialized");
                }
            }
        }
    }
}
