package defpackage;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class f22 {
    public final clb a;
    public final clb b;
    public tb2 c;
    public eq2 d;
    public gh3 e;
    public gh3 f;
    public gh3 g;
    public boolean h;
    public boolean i;
    public int j;
    public jec k;

    public f22() {
        clb clbVarA = anf.a(new z12(0, 31));
        this.a = clbVarA;
        this.b = clbVarA;
    }

    public static y12 g(f22 f22Var) {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        zoneIdSystemDefault.getClass();
        List list = f22Var.e().d;
        h20.b.getClass();
        h20 h20Var = h20.c;
        jec jecVar = f22Var.k;
        if (jecVar != null && ((Number) jecVar.a).intValue() == f22Var.j && jecVar.b == h20Var) {
            return (y12) jecVar.c;
        }
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            zt1 zt1Var = ((au1) obj).a;
            if (zt1Var == zt1.c || zt1Var == zt1.d) {
                arrayList.add(obj);
            }
        }
        cp6 cp6VarD = s5f.d(arrayList, zoneIdSystemDefault, new tq0(26));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            zt1 zt1Var2 = ((au1) obj2).a;
            if (zt1Var2 == zt1.a || zt1Var2 == zt1.b) {
                arrayList2.add(obj2);
            }
        }
        y12 y12Var = new y12(cp6VarD, s5f.d(arrayList2, zoneIdSystemDefault, new tq0(27)));
        f22Var.k = new jec(Integer.valueOf(f22Var.j), h20Var, y12Var);
        return y12Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable a(boolean z, kf3 kf3Var) {
        a22 a22Var;
        Serializable ev9Var;
        String str;
        if (kf3Var instanceof a22) {
            a22Var = (a22) kf3Var;
            int i = a22Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                a22Var.c = i - Integer.MIN_VALUE;
            } else {
                a22Var = new a22(this, kf3Var);
            }
        } else {
            a22Var = new a22(this, kf3Var);
        }
        Object objW = a22Var.a;
        int i2 = a22Var.c;
        try {
            if (i2 == 0) {
                mwc.g(objW);
                tb2 tb2Var = this.c;
                if (tb2Var == null || (str = e().e) == null) {
                    return null;
                }
                a22Var.c = 1;
                objW = tb2Var.w(new o62(z ? "min(at)" : "max(at)", str, 4), a22Var);
                zh3 zh3Var = zh3.a;
                if (objW == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(objW);
            }
            ev9Var = (Double) objW;
        } catch (Throwable th) {
            ev9Var = new ev9(th);
        }
        xze.o(a22Var.getContext());
        if (ev9Var instanceof ev9) {
            return null;
        }
        return ev9Var;
    }

    public final void b() {
        eq2 eq2Var;
        if (!this.h || e().b || (eq2Var = this.d) == null) {
            return;
        }
        eq2Var.d();
    }

    public final void c() {
        this.h = true;
        b();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Serializable d(LocalDate localDate, ZoneId zoneId, kf3 kf3Var) {
        b22 b22Var;
        Serializable ev9Var;
        String str;
        if (kf3Var instanceof b22) {
            b22Var = (b22) kf3Var;
            int i = b22Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                b22Var.c = i - Integer.MIN_VALUE;
            } else {
                b22Var = new b22(this, kf3Var);
            }
        } else {
            b22Var = new b22(this, kf3Var);
        }
        b22 b22Var2 = b22Var;
        Object objW = b22Var2.a;
        int i2 = b22Var2.c;
        try {
            if (i2 == 0) {
                mwc.g(objW);
                tb2 tb2Var = this.c;
                if (tb2Var == null || (str = e().e) == null) {
                    return null;
                }
                double epochSecond = localDate.atStartOfDay(zoneId).toEpochSecond();
                double epochSecond2 = localDate.plusDays(1L).atStartOfDay(zoneId).toEpochSecond();
                b22Var2.c = 1;
                objW = tb2Var.w(new la2(str, epochSecond, epochSecond2, 0), b22Var2);
                zh3 zh3Var = zh3.a;
                if (objW == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(objW);
            }
            ev9Var = (String) objW;
        } catch (Throwable th) {
            ev9Var = new ev9(th);
        }
        xze.o(b22Var2.getContext());
        if (ev9Var instanceof ev9) {
            return null;
        }
        return ev9Var;
    }

    public final z12 e() {
        return (z12) this.a.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(String str, kf3 kf3Var) {
        c22 c22Var;
        Object ev9Var;
        String str2;
        if (kf3Var instanceof c22) {
            c22Var = (c22) kf3Var;
            int i = c22Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22Var.c = i - Integer.MIN_VALUE;
            } else {
                c22Var = new c22(this, kf3Var);
            }
        } else {
            c22Var = new c22(this, kf3Var);
        }
        Object objH = c22Var.a;
        int i2 = c22Var.c;
        bn4 bn4Var = bn4.a;
        try {
            if (i2 == 0) {
                mwc.g(objH);
                tb2 tb2Var = this.c;
                if (tb2Var == null || (str2 = e().e) == null) {
                    return bn4Var;
                }
                c22Var.c = 1;
                objH = tb2Var.H(str2, str, c22Var);
                zh3 zh3Var = zh3.a;
                if (objH == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(objH);
            }
            ev9Var = (List) objH;
        } catch (Throwable th) {
            ev9Var = new ev9(th);
        }
        xze.o(c22Var.getContext());
        return ev9Var instanceof ev9 ? bn4Var : ev9Var;
    }

    public final void h() {
        String str;
        tb2 tb2Var = this.c;
        if (tb2Var == null || (str = e().e) == null) {
            return;
        }
        this.g = tb2Var.s(new n08(str, x40.O(new String[]{"messages", "removed_files"})), h92.a, new ja2(tb2Var, str, 3), new x12(this, 2));
    }

    public final void i() {
        gh3 gh3Var = this.e;
        if (gh3Var != null) {
            gh3Var.i();
        }
        this.e = null;
        gh3 gh3Var2 = this.f;
        if (gh3Var2 != null) {
            gh3Var2.i();
        }
        this.f = null;
        gh3 gh3Var3 = this.g;
        if (gh3Var3 != null) {
            gh3Var3.i();
        }
        this.g = null;
        eq2 eq2Var = this.d;
        if (eq2Var != null) {
            eq2Var.l = null;
        }
        this.d = null;
        this.c = null;
        this.j++;
        this.a.k(null, new z12(e().a + 1, 30));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable j(kf3 kf3Var) {
        d22 d22Var;
        Object ev9Var;
        Object ev9Var2;
        String str;
        if (kf3Var instanceof d22) {
            d22Var = (d22) kf3Var;
            int i = d22Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                d22Var.c = i - Integer.MIN_VALUE;
            } else {
                d22Var = new d22(this, kf3Var);
            }
        } else {
            d22Var = new d22(this, kf3Var);
        }
        Object objW = d22Var.a;
        int i2 = d22Var.c;
        try {
            if (i2 == 0) {
                mwc.g(objW);
                tb2 tb2Var = this.c;
                if (tb2Var != null && (str = e().e) != null) {
                    d22Var.c = 1;
                    objW = tb2Var.w(new ty(str, 21), d22Var);
                    zh3 zh3Var = zh3.a;
                    if (objW == zh3Var) {
                        return zh3Var;
                    }
                }
                return cn4.a;
            }
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objW);
            ev9Var = (Map) objW;
        } catch (Throwable th) {
            ev9Var = new ev9(th);
        }
        xze.o(d22Var.getContext());
        if (ev9Var instanceof ev9) {
            ev9Var = null;
        }
        Map map = (Map) ev9Var;
        if (map != null) {
            HashMap map2 = new HashMap();
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                int iIntValue = ((Number) entry.getValue()).intValue();
                List listX = sob.X(str2, new char[]{'-'}, 6);
                ArrayList arrayList = new ArrayList();
                Iterator it = listX.iterator();
                while (it.hasNext()) {
                    Integer numW = zob.w((String) it.next());
                    if (numW != null) {
                        arrayList.add(numW);
                    }
                }
                if (arrayList.size() == 3) {
                    try {
                        ev9Var2 = LocalDate.of(((Number) arrayList.get(0)).intValue(), ((Number) arrayList.get(1)).intValue(), ((Number) arrayList.get(2)).intValue());
                    } catch (Throwable th2) {
                        ev9Var2 = new ev9(th2);
                    }
                    if (ev9Var2 instanceof ev9) {
                        ev9Var2 = null;
                    }
                    LocalDate localDate = (LocalDate) ev9Var2;
                    if (localDate != null) {
                        map2.put(localDate, new Integer(iIntValue));
                    }
                }
            }
            return map2;
        }
        return cn4.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object k(String str, int i, int i2, kf3 kf3Var) {
        e22 e22Var;
        String str2;
        Throwable th;
        wb2 wb2Var;
        Object ev9Var;
        if (kf3Var instanceof e22) {
            e22Var = (e22) kf3Var;
            int i3 = e22Var.d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                e22Var.d = i3 - Integer.MIN_VALUE;
            } else {
                e22Var = new e22(this, kf3Var);
            }
        } else {
            e22Var = new e22(this, kf3Var);
        }
        e22 e22Var2 = e22Var;
        Object objW = e22Var2.b;
        int i4 = e22Var2.d;
        if (i4 == 0) {
            mwc.g(objW);
            wb2 wb2Var2 = new wb2(bn4.a, false, true);
            tb2 tb2Var = this.c;
            if (tb2Var == null || (str2 = e().e) == null) {
                return wb2Var2;
            }
            try {
                e22Var2.a = wb2Var2;
                e22Var2.d = 1;
                try {
                    objW = tb2Var.w(new b72(str, i, i2, tb2Var, str2), e22Var2);
                    zh3 zh3Var = zh3.a;
                    if (objW == zh3Var) {
                        return zh3Var;
                    }
                    wb2Var = wb2Var2;
                } catch (Throwable th2) {
                    th = th2;
                    wb2Var = wb2Var2;
                    ev9Var = new ev9(th);
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            if (i4 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wb2Var = e22Var2.a;
            try {
                mwc.g(objW);
            } catch (Throwable th4) {
                th = th4;
                ev9Var = new ev9(th);
            }
        }
        ev9Var = (wb2) objW;
        xze.o(e22Var2.getContext());
        return ev9Var instanceof ev9 ? wb2Var : ev9Var;
    }
}
