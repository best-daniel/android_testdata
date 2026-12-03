package defpackage;

import androidx.compose.runtime.j;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hn2 {
    public static final DayOfWeek z = DayOfWeek.SUNDAY;
    public final f22 a;
    public final xh3 b;
    public fm2 c;
    public final y68 d;
    public final y68 e;
    public final q58 f;
    public final y68 g;
    public final y68 h;
    public final y68 i;
    public final y68 j;
    public final y68 k;
    public final y68 l;
    public final y68 m;
    public final y68 n;
    public int o;
    public int p;
    public final y68 q;
    public final y68 r;
    public final y68 s;
    public ekb t;
    public ekb u;
    public int v;
    public boolean w;
    public int x;
    public an2 y;

    public hn2(f22 f22Var, xh3 xh3Var, fm2 fm2Var) {
        xh3Var.getClass();
        this.a = f22Var;
        this.b = xh3Var;
        this.c = fm2Var;
        this.d = j.f("");
        bn4 bn4Var = bn4.a;
        this.e = j.f(bn4Var);
        this.f = j.c(0);
        this.g = j.f(bn4Var);
        this.h = j.f("");
        Boolean bool = Boolean.FALSE;
        this.i = j.f(bool);
        Instant instantOfEpochMilli = Instant.ofEpochMilli(System.currentTimeMillis());
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        zoneIdSystemDefault.getClass();
        LocalDate localDate = instantOfEpochMilli.atZone(zoneIdSystemDefault).toLocalDate();
        localDate.getClass();
        LocalDate localDateWithDayOfMonth = localDate.withDayOfMonth(1);
        localDateWithDayOfMonth.getClass();
        this.j = j.f(localDateWithDayOfMonth);
        this.k = j.f(null);
        this.l = j.f(cn4.a);
        this.m = j.f(null);
        this.n = j.f(null);
        this.o = 150;
        this.p = 150;
        this.q = j.f(Boolean.TRUE);
        this.r = j.f(bool);
        this.s = j.f(null);
        i();
    }

    public final boolean a(String str, wb2 wb2Var) {
        List list = wb2Var.a;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (rg6.d(((w02) it.next()).a, str)) {
                this.v++;
                ekb ekbVar = this.u;
                if (ekbVar != null) {
                    ekbVar.cancel(null);
                }
                ((tbb) this.n).setValue(str);
                this.o = 150;
                this.p = 150;
                this.y = null;
                c(wb2Var);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, kf3 kf3Var) {
        cn2 cn2Var;
        if (kf3Var instanceof cn2) {
            cn2Var = (cn2) kf3Var;
            int i = cn2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cn2Var.e = i - Integer.MIN_VALUE;
            } else {
                cn2Var = new cn2(this, kf3Var);
            }
        } else {
            cn2Var = new cn2(this, kf3Var);
        }
        Object objK = cn2Var.c;
        int i2 = cn2Var.e;
        if (i2 == 0) {
            mwc.g(objK);
            cn2Var.a = this;
            cn2Var.b = str;
            cn2Var.e = 1;
            objK = this.a.k(str, 150, 150, cn2Var);
            zh3 zh3Var = zh3.a;
            if (objK == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = cn2Var.b;
            this = cn2Var.a;
            mwc.g(objK);
        }
        return Boolean.valueOf(this.a(str, (wb2) objK));
    }

    public final void c(wb2 wb2Var) {
        ((tbb) this.g).setValue(s9f.d(wb2Var.a, null, this.c));
        this.w = wb2Var.b;
        ((tbb) this.q).setValue(Boolean.valueOf(wb2Var.c));
        ((tbb) this.r).setValue(Boolean.TRUE);
        an2 an2Var = this.y;
        if (an2Var != null) {
            this.y = null;
            int i = this.x + 1;
            this.x = i;
            zm2 zm2Var = an2Var instanceof zm2 ? (zm2) an2Var : null;
            ((tbb) this.s).setValue(new bn2(zm2Var != null ? zm2Var.a : null, i));
        }
    }

    public final LocalDate d() {
        return (LocalDate) ((tbb) this.j).getValue();
    }

    public final boolean e() {
        return ((Boolean) ((tbb) this.i).getValue()).booleanValue();
    }

    public final int f() {
        return ((obb) this.f).k();
    }

    public final List g() {
        return (List) ((tbb) this.e).getValue();
    }

    public final List h() {
        return (List) ((tbb) this.g).getValue();
    }

    public final void i() {
        int i = this.v + 1;
        this.v = i;
        String str = (String) ((tbb) this.n).getValue();
        int i2 = this.o;
        int i3 = this.p;
        ekb ekbVar = this.u;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        this.u = wye.e(this.b, null, null, new en2(this, str, i2, i3, i, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(boolean z2, kf3 kf3Var) {
        fn2 fn2Var;
        String str;
        String str2;
        if (kf3Var instanceof fn2) {
            fn2Var = (fn2) kf3Var;
            int i = fn2Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                fn2Var.f = i - Integer.MIN_VALUE;
            } else {
                fn2Var = new fn2(this, kf3Var);
            }
        } else {
            fn2Var = new fn2(this, kf3Var);
        }
        Object obj = fn2Var.d;
        int i2 = fn2Var.f;
        y68 y68Var = this.d;
        if (i2 == 0) {
            mwc.g(obj);
            String str3 = (String) jv2.Q(f(), g());
            str = (String) ((tbb) y68Var).getValue();
            fn2Var.b = str3;
            fn2Var.c = str;
            fn2Var.a = z2;
            fn2Var.f = 1;
            Object objF = this.a.f(str, fn2Var);
            zh3 zh3Var = zh3.a;
            if (objF == zh3Var) {
                return zh3Var;
            }
            str2 = str3;
            obj = objF;
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z2 = fn2Var.a;
            str = fn2Var.c;
            str2 = fn2Var.b;
            mwc.g(obj);
        }
        List list = (List) obj;
        boolean zD = rg6.d(str, (String) ((tbb) y68Var).getValue());
        iic iicVar = iic.a;
        if (!zD) {
            return iicVar;
        }
        ((tbb) this.e).setValue(list);
        ((tbb) this.h).setValue(sob.k0(str).toString());
        q58 q58Var = this.f;
        if (!z2) {
            int iIndexOf = str2 == null ? -1 : g().indexOf(str2);
            ((obb) q58Var).m(iIndexOf >= 0 ? iIndexOf : 0);
            i();
            return iicVar;
        }
        ((obb) q58Var).m(0);
        String str4 = (String) jv2.P(g());
        if (str4 == null) {
            i();
            return iicVar;
        }
        this.y = new zm2(str4);
        ((tbb) this.n).setValue(str4);
        this.o = 150;
        this.p = 150;
        i();
        return iicVar;
    }

    public final void k(boolean z2) {
        y68 y68Var = this.i;
        boolean z3 = z2 && !((Boolean) ((tbb) y68Var).getValue()).booleanValue();
        ((tbb) y68Var).setValue(Boolean.valueOf(z2));
        if (z3) {
            wye.e(this.b, null, null, new gk1(this, null, 21), 3);
        }
    }

    public final void l(String str) {
        tbb tbbVar = (tbb) this.d;
        if (rg6.d(tbbVar.getValue(), str)) {
            return;
        }
        tbbVar.setValue(str);
        ekb ekbVar = this.t;
        jf3 jf3Var = null;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        this.t = wye.e(this.b, null, null, new dn2(this, jf3Var, 1), 3);
    }

    public final void m(LocalDate localDate) {
        ((tbb) this.k).setValue(localDate);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(String str, mw1 mw1Var, kf3 kf3Var) {
        gn2 gn2Var;
        if (kf3Var instanceof gn2) {
            gn2Var = (gn2) kf3Var;
            int i = gn2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                gn2Var.e = i - Integer.MIN_VALUE;
            } else {
                gn2Var = new gn2(this, kf3Var);
            }
        } else {
            gn2Var = new gn2(this, kf3Var);
        }
        Object objK = gn2Var.c;
        int i2 = gn2Var.e;
        if (i2 == 0) {
            mwc.g(objK);
            gn2Var.a = str;
            gn2Var.b = mw1Var;
            gn2Var.e = 1;
            objK = this.a.k(str, 150, 150, gn2Var);
            zh3 zh3Var = zh3.a;
            if (objK == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mw1Var = gn2Var.b;
            str = gn2Var.a;
            mwc.g(objK);
        }
        wb2 wb2Var = (wb2) objK;
        if (!((Boolean) mw1Var.invoke()).booleanValue() || !a(str, wb2Var)) {
            return Boolean.FALSE;
        }
        int i3 = this.x + 1;
        this.x = i3;
        ((tbb) this.s).setValue(new bn2(str, i3));
        return Boolean.TRUE;
    }
}
