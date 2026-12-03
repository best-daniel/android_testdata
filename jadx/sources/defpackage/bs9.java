package defpackage;

import androidx.compose.runtime.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bs9 {
    public final xh3 a;
    public final y68 b;
    public final y68 c;
    public final y68 d;
    public final y68 e;
    public int f;
    public final mbb g;
    public final y68 h;
    public Map i;
    public final HashMap j;
    public final HashMap k;
    public ekb l;
    public int m;
    public f05 n;
    public f05 o;
    public f05 p;
    public long q;
    public String r;
    public String s;
    public Function1 t;
    public ma5 u;
    public Function3 v;

    public bs9(xh3 xh3Var) {
        xh3Var.getClass();
        this.a = xh3Var;
        bn4 bn4Var = bn4.a;
        this.b = j.f(bn4Var);
        this.c = j.f(null);
        this.d = j.f(null);
        this.e = j.f(bn4Var);
        this.g = j.b(0.0f);
        this.h = j.f(null);
        this.i = cn4.a;
        this.j = new HashMap();
        this.k = new HashMap();
        uk3 uk3Var = t18.a;
        this.n = uhd.f();
        this.o = uhd.f();
        this.p = uhd.f();
        this.t = new pg9(3);
        this.u = new gd8(18);
        this.v = new v91(3, null, 4);
    }

    public final boolean a(int i, String str) {
        int i2;
        str.getClass();
        List list = (List) ((tbb) this.c).getValue();
        if (list == null) {
            list = (List) ((tbb) this.b).getValue();
        }
        int iIndexOf = list.indexOf(str);
        int i3 = this.m;
        return iIndexOf >= i3 && (i2 = iIndexOf + i) >= i3 && i2 < list.size();
    }

    public final void b(float f) {
        String str;
        List list;
        int iIndexOf;
        as9 as9VarD = d();
        if (as9VarD != null && (iIndexOf = (list = as9VarD.b).indexOf((str = as9VarD.a))) >= 0) {
            Float f2 = (Float) this.i.get(str);
            float fFloatValue = f2 != null ? f2.floatValue() : 0.0f;
            float fJ = j(str, list);
            Iterator it = list.iterator();
            int i = 0;
            float f3 = 0.0f;
            float f4 = 0.0f;
            int i2 = 0;
            while (it.hasNext()) {
                int i3 = i2 + 1;
                Float f5 = (Float) this.i.get((String) it.next());
                float fFloatValue2 = f5 != null ? f5.floatValue() : 0.0f;
                if (i2 < this.m) {
                    f3 += fFloatValue2;
                }
                f4 += fFloatValue2;
                i2 = i3;
            }
            float fMin = Math.min(Math.max(f + fJ, f3), Math.max(f3, f4 - fFloatValue));
            this.g.m(fMin - fJ);
            float f6 = fFloatValue + fMin;
            mo9 mo9Var = new mo9();
            mo9Var.a = iIndexOf;
            Iterator it2 = list.iterator();
            float f7 = 0.0f;
            while (it2.hasNext()) {
                int i4 = i + 1;
                Float f8 = (Float) this.i.get((String) it2.next());
                float fFloatValue3 = f8 != null ? f8.floatValue() : 0.0f;
                float f9 = (fFloatValue3 / 2.0f) + f7;
                if (i > iIndexOf && f6 > f9) {
                    mo9Var.a++;
                } else if (i < iIndexOf && i >= this.m && fMin < f9) {
                    mo9Var.a--;
                }
                f7 += fFloatValue3;
                i = i4;
            }
            if (mo9Var.a == this.f) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!rg6.d((String) obj, str)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList2.add(Math.min(mo9Var.a, arrayList2.size()), str);
            f(null, new fc9(2, this, mo9Var, arrayList2));
            String str2 = this.s;
            if (str2 != null) {
                this.t.invoke(str2);
            }
        }
    }

    public final void c(boolean z) {
        as9 as9VarD = d();
        if (as9VarD == null) {
            return;
        }
        List list = as9VarD.b;
        String str = as9VarD.a;
        List list2 = z ? (List) ((tbb) this.e).getValue() : list;
        f(str, new wr9(2, this, list2));
        ot2 ot2Var = (ot2) this.k.get(str);
        if (ot2Var != null) {
            ot2Var.e(Float.valueOf(0.0f), this.o, new gdc(c28.k(), this.q), ot2Var.f());
        }
        i();
        if (rg6.d(list2, list)) {
            return;
        }
        g(str, list2);
    }

    public final as9 d() {
        return (as9) ((tbb) this.d).getValue();
    }

    public final String e(float f) {
        List<String> list;
        if (d() != null) {
            list = (List) ((tbb) this.e).getValue();
        } else {
            list = (List) ((tbb) this.c).getValue();
            if (list == null) {
                list = (List) ((tbb) this.b).getValue();
            }
        }
        int i = 0;
        float f2 = 0.0f;
        for (String str : list) {
            int i2 = i + 1;
            Float f3 = (Float) this.i.get(str);
            float fFloatValue = (f3 != null ? f3.floatValue() : 0.0f) + f2;
            if (f >= f2 && f < fFloatValue) {
                if (i >= this.m) {
                    return str;
                }
                return null;
            }
            i = i2;
            f2 = fFloatValue;
        }
        return null;
    }

    public final void f(String str, ma5 ma5Var) {
        List<String> list;
        ot2 ot2Var;
        HashMap mapH = h();
        ma5Var.invoke();
        as9 as9VarD = d();
        String str2 = as9VarD != null ? as9VarD.a : null;
        gdc gdcVar = new gdc(c28.k(), this.q);
        if (d() != null) {
            list = (List) ((tbb) this.e).getValue();
        } else {
            list = (List) ((tbb) this.c).getValue();
            if (list == null) {
                list = (List) ((tbb) this.b).getValue();
            }
        }
        float f = 0.0f;
        for (String str3 : list) {
            Float f2 = (Float) this.i.get(str3);
            float fFloatValue = (f2 != null ? f2.floatValue() : 0.0f) + f;
            if (!rg6.d(str3, str2) && (ot2Var = (ot2) this.j.get(str3)) != null) {
                Float f3 = (Float) mapH.get(str3);
                float fFloatValue2 = (f3 != null ? f3.floatValue() : f) - f;
                if (fFloatValue2 != 0.0f || ot2Var.b()) {
                    ot2Var.e(Float.valueOf(0.0f), rg6.d(str3, str) ? this.o : this.p, gdcVar, Float.valueOf(fFloatValue2));
                }
            }
            f = fFloatValue;
        }
        i();
    }

    public final void g(String str, List list) {
        int iIndexOf = list.indexOf(str);
        if (iIndexOf < 0) {
            return;
        }
        wye.e(this.a, null, null, new er5(this, str, iIndexOf > 0 ? (String) list.get(iIndexOf - 1) : "", list, (jf3) null, 18), 3);
    }

    public final HashMap h() {
        List<String> list;
        HashMap map = new HashMap(this.i.size());
        if (d() != null) {
            list = (List) ((tbb) this.e).getValue();
        } else {
            list = (List) ((tbb) this.c).getValue();
            if (list == null) {
                list = (List) ((tbb) this.b).getValue();
            }
        }
        float fFloatValue = 0.0f;
        for (String str : list) {
            ot2 ot2Var = (ot2) this.j.get(str);
            map.put(str, Float.valueOf((ot2Var != null ? ((Number) ot2Var.f()).floatValue() : 0.0f) + fFloatValue));
            Float f = (Float) this.i.get(str);
            fFloatValue += f != null ? f.floatValue() : 0.0f;
        }
        as9 as9VarD = d();
        if (as9VarD == null) {
            return map;
        }
        String str2 = as9VarD.a;
        map.put(str2, Float.valueOf(this.g.k() + j(str2, as9VarD.b)));
        return map;
    }

    public final void i() {
        ekb ekbVar = this.l;
        if (ekbVar == null || !ekbVar.isActive()) {
            this.l = wye.e(this.a, null, null, new l9(this, null), 3);
        }
    }

    public final float j(String str, List list) {
        Iterator it = list.iterator();
        float fFloatValue = 0.0f;
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (rg6.d(str2, str)) {
                break;
            }
            Float f = (Float) this.i.get(str2);
            fFloatValue += f != null ? f.floatValue() : 0.0f;
        }
        return fFloatValue;
    }
}
