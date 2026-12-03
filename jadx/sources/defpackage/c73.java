package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c73 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ p73 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c73(p73 p73Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = p73Var;
    }

    private final Object h(Object obj) {
        int i = this.b;
        if (i == 0) {
            mwc.g(obj);
            p73 p73Var = this.c;
            am9 am9Var = p73Var.e;
            m60 m60Var = new m60(p73Var, 18);
            this.b = 1;
            Object objCollect = am9Var.a.collect(m60Var, this);
            zh3 zh3Var = zh3.a;
            if (objCollect == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        rr3.d();
        return null;
    }

    private final Object p(Object obj) {
        Object objM;
        int i = this.b;
        iic iicVar = iic.a;
        if (i != 0) {
            if (i == 1) {
                mwc.g(obj);
                return iicVar;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        Map map = r93.a;
        fa2 fa2Var = this.c.a.v0;
        this.b = 1;
        if (fa2Var.u) {
            objM = iicVar;
        } else {
            fa2Var.u = true;
            for (Object obj2 : fa2Var.x.values()) {
                obj2.getClass();
                ((lo2) obj2).a();
            }
            objM = fa2Var.m(this);
        }
        zh3 zh3Var = zh3.a;
        return objM == zh3Var ? zh3Var : iicVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        p73 p73Var = this.c;
        switch (i) {
            case 0:
                return new c73(p73Var, jf3Var, 0);
            case 1:
                return new c73(p73Var, jf3Var, 1);
            case 2:
                return new c73(p73Var, jf3Var, 2);
            case 3:
                return new c73(p73Var, jf3Var, 3);
            case 4:
                return new c73(p73Var, jf3Var, 4);
            case 5:
                return new c73(p73Var, jf3Var, 5);
            case 6:
                return new c73(p73Var, jf3Var, 6);
            case 7:
                return new c73(p73Var, jf3Var, 7);
            case 8:
                return new c73(p73Var, jf3Var, 8);
            case 9:
                return new c73(p73Var, jf3Var, 9);
            case 10:
                return new c73(p73Var, jf3Var, 10);
            case 11:
                return new c73(p73Var, jf3Var, 11);
            case 12:
                return new c73(p73Var, jf3Var, 12);
            case 13:
                return new c73(p73Var, jf3Var, 13);
            case 14:
                return new c73(p73Var, jf3Var, 14);
            case 15:
                return new c73(p73Var, jf3Var, 15);
            case 16:
                return new c73(p73Var, jf3Var, 16);
            case 17:
                return new c73(p73Var, jf3Var, 17);
            case 18:
                return new c73(p73Var, jf3Var, 18);
            case 19:
                return new c73(p73Var, jf3Var, 19);
            case 20:
                return new c73(p73Var, jf3Var, 20);
            default:
                return new c73(p73Var, jf3Var, 21);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        zh3 zh3Var = zh3.a;
        iic iicVar = iic.a;
        xh3 xh3Var = (xh3) obj;
        jf3 jf3Var = (jf3) obj2;
        switch (i) {
            case 0:
                return ((c73) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
            case 1:
                return ((c73) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
            case 2:
                return ((c73) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
            case 3:
                return ((c73) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
            case 4:
                ((c73) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return zh3Var;
            case 5:
                ((c73) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return zh3Var;
            case 6:
                ((c73) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return zh3Var;
            case 7:
                ((c73) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return zh3Var;
            case 8:
                ((c73) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return zh3Var;
            case 9:
                ((c73) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return zh3Var;
            case 10:
                ((c73) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return zh3Var;
            case 11:
                ((c73) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return zh3Var;
            case 12:
                return ((c73) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
            case 13:
                return ((c73) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
            case 14:
                return ((c73) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
            case 15:
                ((c73) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return zh3Var;
            case 16:
                ((c73) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return zh3Var;
            case 17:
                ((c73) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return zh3Var;
            case 18:
                ((c73) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return zh3Var;
            case 19:
                ((c73) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return zh3Var;
            case 20:
                return ((c73) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
            default:
                return ((c73) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:220:0x0398  */
    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        u67 u67Var;
        d2b d2bVar;
        Object value;
        h73 h73VarA;
        yj3 yj3VarB;
        Object ev9Var;
        int i = this.a;
        int i2 = 3;
        int i3 = 4;
        int i4 = 2;
        iic iicVar = iic.a;
        p73 p73Var = this.c;
        zh3 zh3Var = zh3.a;
        switch (i) {
            case 0:
                int i5 = this.b;
                if (i5 == 0) {
                    mwc.g(obj);
                    vwa vwaVar = p73Var.w;
                    this.b = 1;
                    if (vwaVar.v(this) == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i5 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                c2b c2bVar = d2b.Companion;
                exa exaVar = p73Var.a.W0;
                String str = p73Var.c;
                exaVar.getClass();
                str.getClass();
                zw9 zw9VarB = exaVar.b(str);
                if (zw9VarB != null) {
                    u67Var = (u67) zw9VarB.b;
                    if (!u67Var.b) {
                        u67Var = null;
                    }
                } else {
                    u67Var = null;
                }
                zmb zmbVar = u67Var != null ? (zmb) u67Var.f : null;
                String str2 = p73Var.q.a;
                c2bVar.getClass();
                if (zmbVar != null && rg6.d(zmbVar.a, str2) && zmbVar.b == 2) {
                    try {
                        jp6.Companion.getClass();
                        ev9Var = (d2b) ep6.b.b(zob.i(zmbVar.c), c2bVar.serializer());
                    } catch (Throwable th) {
                        ev9Var = new ev9(th);
                    }
                    d2bVar = (d2b) (ev9Var instanceof ev9 ? null : ev9Var);
                    if (d2bVar == null) {
                        d2bVar = new d2b();
                    }
                    break;
                } else {
                    d2bVar = new d2b();
                }
                p73Var.r = d2bVar;
                clb clbVar = p73Var.d;
                do {
                    value = clbVar.getValue();
                    h73VarA = (h73) value;
                    d2b d2bVar2 = p73Var.r;
                    h73VarA.getClass();
                    d2bVar2.getClass();
                    zw9 zw9Var = h73VarA.n;
                    if (zw9Var != null) {
                        List list = (List) zw9Var.c;
                        g73 g73VarA = (g73) zw9Var.b;
                        Map map = e2b.a;
                        g73VarA.getClass();
                        b19 b19Var = d2bVar2.a;
                        if (b19Var != null) {
                            g73VarA = g73.a(g73VarA, null, null, false, b19Var.a, b19Var.b, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, 0.0d, 0.0d, 0.0d, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -25, -1);
                        }
                        g73 g73VarA2 = g73VarA;
                        e19 e19Var = d2bVar2.b;
                        if (e19Var != null) {
                            g73VarA2 = g73.a(g73VarA2, null, null, false, null, 0, e19Var.a, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, 0.0d, 0.0d, 0.0d, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -33, -1);
                        }
                        g73 g73VarA3 = g73VarA2;
                        ld3 ld3Var = d2bVar2.c;
                        if (ld3Var != null) {
                            g73VarA3 = g73.a(g73VarA3, null, null, false, null, 0, null, ld3Var.a, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, 0.0d, 0.0d, 0.0d, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -65, -1);
                        }
                        g73 g73VarA4 = g73VarA3;
                        bk3 bk3Var = d2bVar2.d;
                        if (bk3Var != null && (yj3VarB = bk3Var.a) != null) {
                            tj3 tj3Var = d2bVar2.e;
                            if (tj3Var != null) {
                                yj3VarB = yj3.b(yj3VarB, tj3Var.a, tj3Var.b, tj3Var.c, tj3Var.d, tj3Var.e, tj3Var.f);
                            }
                            g73VarA4 = g73.a(g73VarA4, null, null, false, null, 0, null, null, null, null, yj3VarB, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, 0.0d, 0.0d, 0.0d, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -513, -1);
                        }
                        g73 g73VarA5 = g73VarA4;
                        cp4 cp4Var = d2bVar2.f;
                        if (cp4Var != null) {
                            g73VarA5 = g73.a(g73VarA5, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, 0.0d, 0.0d, 0.0d, cp4Var.a, cp4Var.b, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -805306369, -1);
                        }
                        g73 g73VarA6 = g73VarA5;
                        ml6 ml6Var = d2bVar2.g;
                        if (ml6Var != null) {
                            g73VarA6 = g73.a(g73VarA6, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, 0.0d, 0.0d, 0.0d, null, false, ml6Var.a, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1073741825, -1);
                        }
                        g73 g73VarA7 = g73VarA6;
                        bm6 bm6Var = d2bVar2.h;
                        if (bm6Var != null) {
                            g73VarA7 = g73.a(g73VarA7, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, 0.0d, 0.0d, 0.0d, null, false, null, bm6Var.a, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Integer.MAX_VALUE, -1);
                        }
                        g73 g73VarA8 = g73VarA7;
                        vq1 vq1Var = d2bVar2.i;
                        if (vq1Var != null) {
                            g73VarA8 = g73.a(g73VarA8, null, null, false, null, 0, null, null, null, null, null, null, vq1Var.a, null, null, null, null, null, null, null, null, null, null, 0, null, null, 0.0d, 0.0d, 0.0d, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -2049, -1);
                        }
                        g73 g73VarA9 = g73VarA8;
                        mc9 mc9Var = d2bVar2.j;
                        if (mc9Var != null) {
                            g73VarA9 = g73.a(g73VarA9, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, 0.0d, 0.0d, 0.0d, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, mc9Var.b, mc9Var.c, mc9Var.g, mc9Var.d, mc9Var.f, mc9Var.e, null, null, null, null, null, -1, -132120577);
                        }
                        g73 g73VarA10 = g73VarA9;
                        yq1 yq1Var = d2bVar2.k;
                        if (yq1Var != null) {
                            g73VarA10 = g73.a(g73VarA10, null, null, false, null, 0, null, null, null, null, null, null, null, yq1Var.p, null, yq1Var.a, yq1Var.b, yq1Var.c, yq1Var.d, yq1Var.e, yq1Var.f, yq1Var.i, yq1Var.j, yq1Var.k, null, yq1Var.l, yq1Var.m, yq1Var.n, yq1Var.o, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, yq1Var.g, yq1Var.h, -260034561, 1073741823);
                        }
                        g73 g73VarA11 = g73VarA10;
                        zqa zqaVar = d2bVar2.l;
                        if (zqaVar != null) {
                            g73VarA11 = g73.a(g73VarA11, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, 0.0d, 0.0d, 0.0d, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, zqaVar.a, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -32769);
                        }
                        g73 g73VarA12 = g73VarA11;
                        nv7 nv7Var = d2bVar2.m;
                        if (nv7Var != null) {
                            g73VarA12 = g73.a(g73VarA12, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, 0.0d, 0.0d, 0.0d, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, nv7Var.a, null, null, null, null, null, null, null, null, null, null, null, -1, -1048577);
                        }
                        Iterator it = list.iterator();
                        g73 g73Var = g73VarA12;
                        while (it.hasNext()) {
                            g73Var = (g73) ((Function1) it.next()).invoke(g73Var);
                        }
                        h73VarA = h73.a(h73VarA, null, null, null, false, false, false, false, null, false, null, null, g73Var, null, null, null, 0, 118783);
                    }
                } while (!clbVar.a(value, h73VarA));
                p73Var.s.S(iicVar);
                return iicVar;
            case 1:
                int i6 = this.b;
                if (i6 == 0) {
                    mwc.g(obj);
                    this.b = 1;
                    if (zmf.d(600L, this) == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i6 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                by9 by9Var = p73Var.a.a0;
                if (!by9Var.C) {
                    return iicVar;
                }
                by9Var.C = false;
                by9Var.a();
                return iicVar;
            case 2:
                int i7 = this.b;
                if (i7 == 0) {
                    mwc.g(obj);
                    z29 z29Var = p73Var.a.R0;
                    this.b = 1;
                    return z29Var.q(this) == zh3Var ? zh3Var : iicVar;
                }
                if (i7 == 1) {
                    mwc.g(obj);
                    return iicVar;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                int i8 = this.b;
                if (i8 == 0) {
                    mwc.g(obj);
                    by9 by9Var2 = p73Var.a.a0;
                    this.b = 1;
                    return by9Var2.c(uy7.a, this) == zh3Var ? zh3Var : iicVar;
                }
                if (i8 == 1) {
                    mwc.g(obj);
                    return iicVar;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                int i9 = this.b;
                if (i9 != 0) {
                    if (i9 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        mwc.g(obj);
                    }
                    return null;
                }
                mwc.g(obj);
                am9 am9Var = (am9) p73Var.a.h0.c;
                m60 m60Var = new m60(p73Var, i4);
                this.b = 1;
                if (am9Var.a.collect(m60Var, this) == zh3Var) {
                    return zh3Var;
                }
                rr3.d();
                return null;
            case 5:
                int i10 = this.b;
                if (i10 != 0) {
                    if (i10 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        mwc.g(obj);
                    }
                    return null;
                }
                mwc.g(obj);
                am9 am9Var2 = p73Var.a.m0.c;
                m60 m60Var2 = new m60(p73Var, i2);
                this.b = 1;
                if (am9Var2.a.collect(m60Var2, this) == zh3Var) {
                    return zh3Var;
                }
                rr3.d();
                return null;
            case 6:
                int i11 = this.b;
                if (i11 != 0) {
                    if (i11 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        mwc.g(obj);
                    }
                    return null;
                }
                mwc.g(obj);
                am9 am9Var3 = p73Var.a.l0.e;
                m60 m60Var3 = new m60(p73Var, i3);
                this.b = 1;
                if (am9Var3.a.collect(m60Var3, this) == zh3Var) {
                    return zh3Var;
                }
                rr3.d();
                return null;
            case 7:
                int i12 = this.b;
                if (i12 != 0) {
                    if (i12 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        mwc.g(obj);
                    }
                    return null;
                }
                mwc.g(obj);
                am9 am9Var4 = p73Var.a.l0.g;
                m60 m60Var4 = new m60(p73Var, 5);
                this.b = 1;
                if (am9Var4.a.collect(m60Var4, this) == zh3Var) {
                    return zh3Var;
                }
                rr3.d();
                return null;
            case 8:
                int i13 = this.b;
                if (i13 != 0) {
                    if (i13 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        mwc.g(obj);
                    }
                    return null;
                }
                mwc.g(obj);
                am9 am9Var5 = p73Var.C.a.d;
                m60 m60Var5 = new m60(p73Var, 6);
                this.b = 1;
                if (am9Var5.a.collect(m60Var5, this) == zh3Var) {
                    return zh3Var;
                }
                rr3.d();
                return null;
            case 9:
                int i14 = this.b;
                if (i14 != 0) {
                    if (i14 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        mwc.g(obj);
                    }
                    return null;
                }
                mwc.g(obj);
                am9 am9Var6 = p73Var.a.e0.j;
                m60 m60Var6 = new m60(p73Var, 7);
                this.b = 1;
                if (am9Var6.a.collect(m60Var6, this) == zh3Var) {
                    return zh3Var;
                }
                rr3.d();
                return null;
            case 10:
                int i15 = this.b;
                if (i15 != 0) {
                    if (i15 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        mwc.g(obj);
                    }
                    return null;
                }
                mwc.g(obj);
                am9 am9Var7 = p73Var.a.G0.e;
                m60 m60Var7 = new m60(p73Var, 9);
                this.b = 1;
                if (am9Var7.a.collect(m60Var7, this) == zh3Var) {
                    return zh3Var;
                }
                rr3.d();
                return null;
            case 11:
                int i16 = this.b;
                if (i16 != 0) {
                    if (i16 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        mwc.g(obj);
                    }
                    return null;
                }
                mwc.g(obj);
                am9 am9Var8 = p73Var.a.F;
                m60 m60Var8 = new m60(p73Var, 10);
                this.b = 1;
                if (am9Var8.a.collect(m60Var8, this) == zh3Var) {
                    return zh3Var;
                }
                rr3.d();
                return null;
            case 12:
                int i17 = this.b;
                if (i17 != 0) {
                    if (i17 == 1) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                u25 u25VarB = k1f.b(new j60(p73Var.e, 2));
                m60 m60Var9 = new m60(p73Var, 11);
                this.b = 1;
                return u25VarB.collect(m60Var9, this) == zh3Var ? zh3Var : iicVar;
            case 13:
                int i18 = this.b;
                if (i18 != 0) {
                    if (i18 == 1) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                u25 u25VarB2 = k1f.b(new j60(p73Var.e, 3));
                m60 m60Var10 = new m60(p73Var, 12);
                this.b = 1;
                return u25VarB2.collect(m60Var10, this) == zh3Var ? zh3Var : iicVar;
            case 14:
                int i19 = this.b;
                if (i19 != 0) {
                    if (i19 == 1) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                u25 u25VarB3 = k1f.b(new j60(p73Var.e, 4));
                m60 m60Var11 = new m60(p73Var, 13);
                this.b = 1;
                return u25VarB3.collect(m60Var11, this) == zh3Var ? zh3Var : iicVar;
            case 15:
                int i20 = this.b;
                if (i20 != 0) {
                    if (i20 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        mwc.g(obj);
                    }
                    return null;
                }
                mwc.g(obj);
                am9 am9Var9 = p73Var.e;
                m60 m60Var12 = new m60(p73Var, 14);
                this.b = 1;
                if (am9Var9.a.collect(m60Var12, this) == zh3Var) {
                    return zh3Var;
                }
                rr3.d();
                return null;
            case 16:
                int i21 = this.b;
                if (i21 != 0) {
                    if (i21 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        mwc.g(obj);
                    }
                    return null;
                }
                mwc.g(obj);
                am9 am9Var10 = p73Var.a.z0.j;
                m60 m60Var13 = new m60(p73Var, 15);
                this.b = 1;
                if (am9Var10.a.collect(m60Var13, this) == zh3Var) {
                    return zh3Var;
                }
                rr3.d();
                return null;
            case 17:
                int i22 = this.b;
                if (i22 != 0) {
                    if (i22 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        mwc.g(obj);
                    }
                    return null;
                }
                mwc.g(obj);
                am9 am9Var11 = p73Var.a.x0.p;
                m60 m60Var14 = new m60(p73Var, 16);
                this.b = 1;
                if (am9Var11.a.collect(m60Var14, this) == zh3Var) {
                    return zh3Var;
                }
                rr3.d();
                return null;
            case 18:
                int i23 = this.b;
                if (i23 != 0) {
                    if (i23 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        mwc.g(obj);
                    }
                    return null;
                }
                mwc.g(obj);
                am9 am9Var12 = p73Var.a.D0.d;
                m60 m60Var15 = new m60(p73Var, 17);
                this.b = 1;
                if (am9Var12.a.collect(m60Var15, this) == zh3Var) {
                    return zh3Var;
                }
                rr3.d();
                return null;
            case 19:
                return h(obj);
            case 20:
                return p(obj);
            default:
                int i24 = this.b;
                if (i24 == 0) {
                    mwc.g(obj);
                    this.b = 1;
                    return nb3.f(p73Var, this) == zh3Var ? zh3Var : iicVar;
                }
                if (i24 == 1) {
                    mwc.g(obj);
                    return iicVar;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
