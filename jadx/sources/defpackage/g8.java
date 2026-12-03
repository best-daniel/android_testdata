package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class g8 {
    public static final List t = kv2.n(Double.valueOf(1.0d), Double.valueOf(2.0d), Double.valueOf(5.0d), Double.valueOf(15.0d), Double.valueOf(30.0d));
    public static final Set u = x40.O(new z8[]{z8.e, z8.f, z8.g});
    public final String a;
    public final vz9 b;
    public final xh3 c;
    public final mz d;
    public final p1 e;
    public final List f;
    public final clb g;
    public final am9 h;
    public iq8 i;
    public cs5 j;
    public c08 k;
    public final d6 l;
    public final Object m;
    public final ArrayList n;
    public final HashMap o;
    public xx3 p;
    public ekb q;
    public final ArrayList r;
    public final HashMap s;

    public g8(String str, List list, vz9 vz9Var, xh3 xh3Var, mz mzVar, p1 p1Var) {
        Object ev9Var;
        List list2;
        Object value;
        x7 x7Var;
        str.getClass();
        vz9Var.getClass();
        xh3Var.getClass();
        List list3 = t;
        list3.getClass();
        this.a = str;
        this.b = vz9Var;
        this.c = xh3Var;
        this.d = mzVar;
        this.e = p1Var;
        this.f = list3;
        clb clbVarA = anf.a(new x7(null, null, null, new gj8((String) null, false, (String) null, (String) null, false, false, (String) null, (String) null, (String) null, false, (String) null, (String) null, false, false, false, false, false, false, false, (String) null, (ArrayList) null, 4194303), null, null, false, bn4.a, null, null, null, false));
        this.g = clbVarA;
        this.h = qj1.c(clbVarA);
        this.l = new d6(2, false ? 1 : 0, 1);
        this.m = new Object();
        this.n = new ArrayList(list);
        this.o = new HashMap();
        this.r = new ArrayList();
        this.s = new HashMap();
        k8 k8VarA = fy0.a(str, vz9Var);
        String strD = ((v8) vz9Var.b).d.d(i());
        if (strD != null) {
            try {
                jp6.Companion.getClass();
                ao6 ao6Var = ep6.b;
                KSerializer kSerializerSerializer = a9.Companion.serializer();
                kSerializerSerializer.getClass();
                ev9Var = (List) ao6Var.b(strD, new k40(kSerializerSerializer, 0));
            } catch (Throwable th) {
                ev9Var = new ev9(th);
            }
            list2 = (List) (ev9Var instanceof ev9 ? null : ev9Var);
        } else {
            list2 = null;
        }
        clb clbVar = this.g;
        do {
            value = clbVar.getValue();
            x7 x7VarA = (x7) value;
            if (k8VarA != null) {
                Integer numValueOf = Integer.valueOf(k8VarA.c);
                Long l = k8VarA.b;
                u7 u7Var = k8VarA.d;
                gj8 gj8Var = k8VarA.e;
                String str2 = k8VarA.f;
                String str3 = k8VarA.g;
                x7VarA = x7.a(x7VarA, numValueOf, l, u7Var, gj8Var, str2, str3.length() == 0 ? null : str3, false, null, null, null, null, 4032);
            }
            x7Var = x7VarA;
        } while (!clbVar.a(value, list2 != null ? x7.a(x7Var, null, null, null, null, null, null, false, list2, null, null, null, 3967) : x7Var));
        j();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0047 A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:4:0x000a, B:6:0x0018, B:8:0x0022, B:24:0x004f, B:25:0x0051, B:27:0x005c, B:31:0x0062, B:33:0x006c, B:34:0x006e, B:37:0x0077, B:39:0x008d, B:11:0x0029, B:14:0x002f, B:16:0x0035, B:22:0x0047), top: B:49:0x000a }] */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
    
        if (r19.c > r3.intValue()) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(defpackage.k8 r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g8.a(k8):void");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(z8 z8Var, kf3 kf3Var) {
        y7 y7Var;
        i13 i13VarB;
        erb erbVar;
        List listH;
        if (kf3Var instanceof y7) {
            y7Var = (y7) kf3Var;
            int i = y7Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                y7Var.d = i - Integer.MIN_VALUE;
            } else {
                y7Var = new y7(this, kf3Var);
            }
        } else {
            y7Var = new y7(this, kf3Var);
        }
        Object obj = y7Var.b;
        zh3 zh3Var = zh3.a;
        int i2 = y7Var.d;
        if (i2 == 0) {
            mwc.g(obj);
            List listH2 = h();
            if (listH2 == null || !listH2.isEmpty()) {
                Iterator it = listH2.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (((a9) it.next()).a != z8Var);
            }
            return brb.a;
        }
        if (i2 != 1) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z8Var = y7Var.a;
        mwc.g(obj);
        do {
            synchronized (this.m) {
                try {
                    if (!e() && ((listH = h()) == null || !listH.isEmpty())) {
                        Iterator it2 = listH.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                i13VarB = null;
                                break;
                            }
                            if (((a9) it2.next()).a == z8Var) {
                                i13VarB = zif.b();
                                this.r.add(i13VarB);
                                break;
                            }
                        }
                    } else {
                        i13VarB = null;
                        break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (i13VarB == null) {
                if (e()) {
                    return crb.a;
                }
                synchronized (this.m) {
                    erbVar = (erb) this.s.get(z8Var);
                }
                return erbVar == null ? brb.a : erbVar;
            }
            y7Var.a = z8Var;
            y7Var.d = 1;
        } while (i13VarB.w(y7Var) != zh3Var);
        return zh3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object c(r7 r7Var, kf3 kf3Var) {
        z7 z7Var;
        Object value;
        Iterator it;
        r7 r7Var2;
        if (kf3Var instanceof z7) {
            z7Var = (z7) kf3Var;
            int i = z7Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                z7Var.e = i - Integer.MIN_VALUE;
            } else {
                z7Var = new z7(this, kf3Var);
            }
        } else {
            z7Var = new z7(this, kf3Var);
        }
        Object obj = z7Var.c;
        zh3 zh3Var = zh3.a;
        int i2 = z7Var.e;
        if (i2 == 0) {
            mwc.g(obj);
            synchronized (this.m) {
                if (e()) {
                    return iic.a;
                }
                clb clbVar = this.g;
                do {
                    value = clbVar.getValue();
                } while (!clbVar.a(value, x7.a((x7) value, null, null, null, null, null, null, false, bn4.a, null, null, null, 1919)));
                Collection collectionValues = this.o.values();
                collectionValues.getClass();
                List listV0 = jv2.v0(collectionValues);
                this.o.clear();
                xx3 xx3Var = this.p;
                this.p = null;
                this.q = null;
                ((v8) this.b.b).d.f(i(), null);
                ((v8) this.b.b).d.f("account.state." + this.a, null);
                List listV1 = jv2.v0(this.n);
                for (Object obj2 : listV0) {
                    obj2.getClass();
                    ((dm6) obj2).cancel(null);
                }
                if (xx3Var != null) {
                    xx3Var.cancel(null);
                }
                o();
                it = listV1.iterator();
                r7Var2 = r7Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Iterator it2 = z7Var.b;
            r7 r7Var3 = z7Var.a;
            mwc.g(obj);
            it = it2;
            r7Var2 = r7Var3;
        }
        while (it.hasNext()) {
            l8 l8Var = (l8) it.next();
            z7Var.a = r7Var2;
            z7Var.b = it;
            z7Var.e = 1;
            if (l8Var.a(r7Var2, z7Var) == zh3Var) {
                return zh3Var;
            }
        }
        return iic.a;
    }

    public final String d() {
        Object objPrevious;
        String str;
        List listH = h();
        ListIterator listIterator = listH.listIterator(listH.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((a9) objPrevious).a != z8.g);
        a9 a9Var = (a9) objPrevious;
        if (a9Var != null && (str = a9Var.b) != null) {
            return str;
        }
        String str2 = ((x7) this.h.a.getValue()).k;
        return str2 == null ? g().g : str2;
    }

    public final boolean e() {
        return ((x7) this.h.a.getValue()).l;
    }

    public final u7 f() {
        return ((x7) this.h.a.getValue()).c;
    }

    public final gj8 g() {
        return ((x7) this.h.a.getValue()).d;
    }

    public final List h() {
        return ((x7) this.h.a.getValue()).h;
    }

    public final String i() {
        return ch0.i("account.submissions.", this.a);
    }

    public final void j() {
        synchronized (this.m) {
            if (this.q == null && !h().isEmpty()) {
                this.q = r(new p1(this, null, 2));
            }
        }
    }

    public final void k() {
        List listH = h();
        boolean zIsEmpty = listH.isEmpty();
        vz9 vz9Var = this.b;
        if (zIsEmpty) {
            ((v8) vz9Var.b).d.f(i(), null);
            return;
        }
        String strI = i();
        jp6.Companion.getClass();
        ao6 ao6Var = ep6.b;
        KSerializer kSerializerSerializer = a9.Companion.serializer();
        kSerializerSerializer.getClass();
        ((v8) vz9Var.b).d.f(strI, ao6Var.d(new k40(kSerializerSerializer, 0), listH));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(kf3 kf3Var) {
        b8 b8Var;
        if (kf3Var instanceof b8) {
            b8Var = (b8) kf3Var;
            int i = b8Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                b8Var.c = i - Integer.MIN_VALUE;
            } else {
                b8Var = new b8(this, kf3Var);
            }
        } else {
            b8Var = new b8(this, kf3Var);
        }
        Object objInvoke = b8Var.a;
        zh3 zh3Var = zh3.a;
        int i2 = b8Var.c;
        if (i2 == 0) {
            mwc.g(objInvoke);
            g20 g20Var = h20.b;
            String strD = ((v8) this.b.b).d.d("language.reported");
            g20Var.getClass();
            h20 h20VarA = g20.a(strD);
            String strD2 = ((v8) this.b.b).d.d("language.reported_choice");
            if (strD2 == null) {
                strD2 = "";
            }
            boolean z = g20.a(strD2) != null;
            ike ikeVar = i20.b;
            h20 h20Var = h20.d;
            ikeVar.getClass();
            i20 i20Var = (h20Var != null || z) ? i20.APP_SETTING : i20.DEVICE_LANGUAGE;
            mz mzVar = this.d;
            b8Var.c = 1;
            objInvoke = mzVar.invoke(h20VarA, i20Var, b8Var);
            if (objInvoke == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objInvoke);
        }
        k8 k8Var = (k8) objInvoke;
        if (k8Var != null) {
            vz9 vz9Var = this.b;
            h20.b.getClass();
            ((v8) vz9Var.b).d.f("language.reported", h20.c.a);
            vz9 vz9Var2 = this.b;
            h20 h20Var2 = h20.d;
            ((v8) vz9Var2.b).d.f("language.reported_choice", h20Var2 != null ? h20Var2.a : "");
        }
        return k8Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(kf3 kf3Var) {
        c8 c8Var;
        xx3 xx3VarA;
        wx3 wx3Var;
        k8 k8Var;
        if (kf3Var instanceof c8) {
            c8Var = (c8) kf3Var;
            int i = c8Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8Var.d = i - Integer.MIN_VALUE;
            } else {
                c8Var = new c8(this, kf3Var);
            }
        } else {
            c8Var = new c8(this, kf3Var);
        }
        Object objW = c8Var.b;
        zh3 zh3Var = zh3.a;
        int i2 = c8Var.d;
        jf3 jf3Var = null;
        if (i2 == 0) {
            mwc.g(objW);
            synchronized (this.m) {
                xx3VarA = this.p;
                if (xx3VarA == null) {
                    xx3VarA = wye.a(this.c, null, null, new d8(this, jf3Var, 0), 3);
                    this.p = xx3VarA;
                }
            }
            try {
                c8Var.a = xx3VarA;
                c8Var.d = 1;
                objW = xx3VarA.w(c8Var);
                if (objW == zh3Var) {
                    return zh3Var;
                }
                wx3Var = xx3VarA;
            } catch (CancellationException e) {
                e = e;
                wx3Var = xx3VarA;
                if (!qkf.g(this.c) && !e()) {
                    throw e;
                }
                k8Var = null;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wx3Var = c8Var.a;
            try {
                mwc.g(objW);
            } catch (CancellationException e2) {
                e = e2;
                if (!qkf.g(this.c)) {
                }
                k8Var = null;
            }
        }
        k8Var = (k8) objW;
        synchronized (this.m) {
            if (this.p == wx3Var) {
                this.p = null;
            }
        }
        if (e() || k8Var == null) {
            return null;
        }
        a(k8Var);
        return k8Var;
    }

    public final void n(erb erbVar) {
        Object value;
        x7 x7Var;
        synchronized (this.m) {
            a9 a9Var = (a9) jv2.P(h());
            if (a9Var == null) {
                return;
            }
            this.s.put(a9Var.a, erbVar);
            clb clbVar = this.g;
            do {
                value = clbVar.getValue();
                x7Var = (x7) value;
            } while (!clbVar.a(value, x7.a(x7Var, null, null, null, null, null, null, false, jv2.J(x7Var.h, 1), null, null, null, 3967)));
            k();
            o();
            c08 c08Var = this.k;
            if (c08Var != null) {
                c08Var.invoke(this);
            }
        }
    }

    public final void o() {
        List listV0;
        synchronized (this.m) {
            listV0 = jv2.v0(this.r);
            this.r.clear();
        }
        Iterator it = listV0.iterator();
        while (it.hasNext()) {
            ((i13) ((h13) it.next())).S(iic.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0043 -> B:18:0x0044). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x01c1 -> B:18:0x0044). Please report as a decompilation issue!!! */
    public final Object p(kf3 kf3Var) throws Throwable {
        e8 e8Var;
        int i;
        a9 a9Var;
        Object value;
        Object value2;
        Object value3;
        if (kf3Var instanceof e8) {
            e8Var = (e8) kf3Var;
            int i2 = e8Var.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e8Var.e = i2 - Integer.MIN_VALUE;
            } else {
                e8Var = new e8(this, kf3Var);
            }
        } else {
            e8Var = new e8(this, kf3Var);
        }
        Object objInvoke = e8Var.c;
        zh3 zh3Var = zh3.a;
        int i3 = e8Var.e;
        jf3 jf3Var = null;
        int i4 = 0;
        int i5 = 2;
        if (i3 == 0) {
            mwc.g(objInvoke);
            i = 0;
        } else if (i3 == 1) {
            i = e8Var.a;
            a9Var = e8Var.b;
            mwc.g(objInvoke);
            arb arbVar = (arb) objInvoke;
            if (!e() || !rg6.d(jv2.P(h()), a9Var)) {
                return iic.a;
            }
            if (arbVar instanceof xqb) {
                k8 k8Var = ((xqb) arbVar).a;
                if (k8Var != null) {
                    a(k8Var);
                }
                synchronized (this.m) {
                    try {
                        int iOrdinal = a9Var.a.ordinal();
                        if (iOrdinal == 0) {
                            clb clbVar = this.g;
                            do {
                                value = clbVar.getValue();
                            } while (!clbVar.a(value, x7.a((x7) value, null, null, null, null, null, null, false, null, a9Var.b, null, null, 3839)));
                        } else if (iOrdinal == 1) {
                            clb clbVar2 = this.g;
                            do {
                                value2 = clbVar2.getValue();
                            } while (!clbVar2.a(value2, x7.a((x7) value2, null, null, null, null, null, null, false, null, null, a9Var.b, null, 3583)));
                        } else if (iOrdinal != 2 && iOrdinal != 3) {
                            if (iOrdinal != 4) {
                                throw new NoWhenBranchMatchedException();
                            }
                            clb clbVar3 = this.g;
                            do {
                                value3 = clbVar3.getValue();
                            } while (!clbVar3.a(value3, x7.a((x7) value3, null, null, null, null, null, null, false, null, null, null, a9Var.b, 3071)));
                            throw th;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                n(brb.a);
            } else {
                if (!(arbVar instanceof yqb)) {
                    if (!rg6.d(arbVar, zqb.a)) {
                        x21.d();
                        return null;
                    }
                    if (u.contains(a9Var.a)) {
                        n(new drb("transport"));
                        cs5 cs5Var = this.j;
                        if (cs5Var != null) {
                            cs5Var.invoke(a9Var, "transport");
                        }
                    } else {
                        List list = this.f;
                        double dC = ((jl9.a.c() * 0.4d) + 0.8d) * ((Number) list.get(Math.min(i, list.size() - 1))).doubleValue();
                        i++;
                        d6 d6Var = this.l;
                        Double d = new Double(dC);
                        e8Var.b = null;
                        e8Var.a = i;
                        e8Var.e = 2;
                        if (d6Var.invoke(d, e8Var) != zh3Var) {
                        }
                    }
                    return zh3Var;
                }
                yqb yqbVar = (yqb) arbVar;
                n(new drb(yqbVar.a));
                cs5 cs5Var2 = this.j;
                if (cs5Var2 != null) {
                    cs5Var2.invoke(a9Var, yqbVar.a);
                }
                if (rg6.d(yqbVar.a, "account_suspended")) {
                    r(new f8(i5, jf3Var, i4));
                }
            }
            i = 0;
        } else {
            if (i3 != 2) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = e8Var.a;
            mwc.g(objInvoke);
        }
        if (e()) {
            return iic.a;
        }
        a9Var = (a9) jv2.P(h());
        if (a9Var == null) {
            return iic.a;
        }
        p1 p1Var = this.e;
        e8Var.b = a9Var;
        e8Var.a = i;
        e8Var.e = 1;
        objInvoke = p1Var.invoke(a9Var, e8Var);
        if (objInvoke != zh3Var) {
            arb arbVar2 = (arb) objInvoke;
            if (!e()) {
            }
            return iic.a;
        }
        return zh3Var;
    }

    public final void q(a9 a9Var) {
        Object value;
        x7 x7Var;
        synchronized (this.m) {
            if (e()) {
                return;
            }
            clb clbVar = this.g;
            do {
                value = clbVar.getValue();
                x7Var = (x7) value;
            } while (!clbVar.a(value, x7.a(x7Var, null, null, null, null, null, null, false, jv2.f0(x7Var.h, a9Var), null, null, null, 3967)));
            k();
            j();
        }
    }

    public final ekb r(bb5 bb5Var) {
        UUID uuidRandomUUID = UUID.randomUUID();
        ekb ekbVarE = wye.e(this.c, null, null, new r1(this, bb5Var, uuidRandomUUID, null, 1), 3);
        synchronized (this.m) {
            if (!ekbVarE.Q()) {
                this.o.put(uuidRandomUUID, ekbVarE);
            }
        }
        return ekbVarE;
    }
}
