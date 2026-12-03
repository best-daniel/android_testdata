package defpackage;

import androidx.compose.runtime.j;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class f82 {
    public boolean A;
    public int B;
    public boolean C;
    public Integer D;
    public int E;
    public Integer F;
    public boolean G;
    public e82 H;
    public lr8 I;
    public boolean J;
    public ekb K;
    public final y68 L;
    public final p07 a;
    public final xh3 b;
    public float c;
    public ma5 d;
    public ma5 e;
    public ma5 f;
    public uv6 g;
    public uv6 h;
    public final y68 i;
    public s32 j;
    public b20 k;
    public b92 l;
    public Set m;
    public Function1 n;
    public c92 o;
    public ma5 p;
    public List q;
    public Map r;
    public boolean s;
    public boolean t;
    public final HashSet u;
    public Integer v;
    public s7b w;
    public ekb x;
    public b82 y;
    public s42 z;

    public f82(p07 p07Var, xh3 xh3Var) {
        p07Var.getClass();
        xh3Var.getClass();
        this.a = p07Var;
        this.b = xh3Var;
        this.c = 1.0f;
        this.d = new bm1(28);
        this.e = new bm1(29);
        this.f = new y72(0);
        Boolean bool = Boolean.FALSE;
        this.i = j.f(bool);
        this.m = fn4.a;
        this.n = new i62(2);
        this.p = new y72(1);
        this.q = bn4.a;
        this.r = cn4.a;
        this.u = new HashSet();
        this.z = a92.a;
        this.L = j.f(bool);
    }

    public static float a(k07 k07Var) {
        List list = k07Var.k;
        if (list.isEmpty()) {
            return 0.0f;
        }
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((l07) it.next()).q;
        }
        return (i / list.size()) + k07Var.r;
    }

    public final void b() {
        s7b s7bVar = this.w;
        if (s7bVar == null) {
            return;
        }
        String str = (String) s7bVar.c;
        if (this.q.contains(str)) {
            jf3 jf3Var = null;
            this.w = null;
            this.E = 0;
            this.F = null;
            this.G = false;
            if (s7bVar.b) {
                n(new a82(str, (d92) s7bVar.d), a92.a);
                return;
            }
            this.y = null;
            ekb ekbVar = this.x;
            if (ekbVar != null) {
                ekbVar.cancel(null);
            }
            this.x = null;
            boolean zIsEmpty = this.a.g().k.isEmpty();
            if (zIsEmpty) {
                i(0, str);
                ((tbb) this.L).setValue(Boolean.TRUE);
            }
            wye.e(this.b, null, null, new lj1(this, zIsEmpty, s7bVar, jf3Var, 4), 3);
        }
    }

    public final void c(k07 k07Var, r42 r42Var) {
        float f;
        float fFloatValue;
        s32 s32Var = this.j;
        if (s32Var == null) {
            return;
        }
        y68 y68Var = s32Var.f;
        int i = k07Var.m;
        int i2 = k07Var.m;
        float f2 = i - k07Var.l;
        float fFloatValue2 = ((Number) this.e.invoke()).floatValue();
        List list = k07Var.k;
        boolean z = true;
        if (list.isEmpty()) {
            fFloatValue = ((Number) this.d.invoke()).floatValue() + fFloatValue2;
            f = 0.0f;
        } else {
            float fA = a(k07Var);
            l07 l07Var = (l07) jv2.N(list);
            l07 l07Var2 = (l07) jv2.W(list);
            int i3 = k07Var.n - 1;
            int i4 = l07Var2.a;
            int i5 = l07Var2.q;
            float fFloatValue3 = (i4 == i3 ? (i2 - l07Var2.p) - i5 : ((i2 - l07Var2.p) - i5) - ((i3 - i4) * fA)) - ((Number) this.d.invoke()).floatValue();
            int i6 = l07Var.a;
            int i7 = l07Var.p;
            float f3 = (i6 == 0 ? i2 - i7 : (i2 - i7) + (i6 * fA)) + fFloatValue2;
            f = fFloatValue3;
            fFloatValue = f3;
        }
        float f4 = this.c;
        double d = f / f4;
        double d2 = fFloatValue / f4;
        double d3 = f2 / f4;
        if (d3 <= 0.0d) {
            return;
        }
        double d4 = d2 - d3;
        boolean z2 = Math.abs(d4) <= 0.5d;
        if (((Boolean) ((tbb) y68Var).getValue()).booleanValue() != z2) {
            ((tbb) y68Var).setValue(Boolean.valueOf(z2));
        }
        if (d4 <= 15.0d) {
            s32Var.b(false);
        } else if (r42Var != r42.d) {
            s32Var.b(true);
        }
        t32 t32Var = s32Var.e;
        if (t32Var != null) {
            s32Var.e = null;
            if (s32Var.a()) {
                ((tbb) s32Var.d).setValue(t32Var);
            }
        }
        boolean z3 = s32Var.a() && d4 >= 0.9d * d3;
        tbb tbbVar = (tbb) s32Var.c;
        if (((Boolean) tbbVar.getValue()).booleanValue() != z3) {
            tbbVar.setValue(Boolean.valueOf(z3));
        }
        boolean z4 = d2 - d <= d3;
        boolean z5 = r42Var == r42.a || r42Var == r42.b;
        if (((Number) s32Var.a.invoke()).doubleValue() + d < 0.0d || (!z4 && !z5)) {
            z = false;
        }
        s32Var.c(z);
    }

    public final void d() {
        e82 e82Var = this.H;
        if (e82Var == null) {
            return;
        }
        this.H = null;
        if (e82Var.equals(c82.a)) {
            String str = (String) jv2.X(this.q);
            if (str != null) {
                i(0, str);
                return;
            }
            return;
        }
        if (!(e82Var instanceof d82)) {
            x21.d();
            return;
        }
        d82 d82Var = (d82) e82Var;
        String str2 = d82Var.a;
        if (j(str2) >= 0) {
            i(-d82Var.b, str2);
        }
    }

    public final Integer e(int i) {
        uv6 uv6Var;
        uv6 uv6Var2 = this.g;
        if (uv6Var2 != null) {
            if (!uv6Var2.r()) {
                uv6Var2 = null;
            }
            if (uv6Var2 != null && (uv6Var = this.h) != null) {
                if (!uv6Var.r()) {
                    uv6Var = null;
                }
                if (uv6Var != null) {
                    fn9 fn9VarN = uv6Var2.N(uv6Var, false);
                    float f = fn9VarN.b;
                    if (f >= ((Number) this.d.invoke()).floatValue()) {
                        double d = ((double) this.c) * 8.0d;
                        int iFloatValue = (int) (((double) (f - ((Number) this.d.invoke()).floatValue())) - d);
                        int iM = (int) ((((double) fn9VarN.d) + d) - ((double) (((int) (uv6Var2.m() & 4294967295L)) - i)));
                        Integer num = this.F;
                        return Integer.valueOf(Math.max(Math.max(0, Math.min(num != null ? num.intValue() : iFloatValue, iFloatValue)), Math.min(iM, iFloatValue)));
                    }
                }
            }
        }
        return null;
    }

    public final void f(k07 k07Var) {
        r42 r42Var;
        k07Var.getClass();
        if (this.s) {
            boolean z = this.y instanceof a82;
            r42 r42Var2 = r42.b;
            r42 r42Var3 = r42.a;
            if (z || this.A) {
                r42Var = r42Var2;
            } else if (this.a.i.a() && this.y == null) {
                r42Var = r42Var3;
            } else {
                r42Var = this.C ? r42.c : r42.d;
            }
            this.C = false;
            if (r42Var == r42Var3 || r42Var == r42Var2) {
                this.E = 0;
                this.F = null;
                this.G = false;
            }
            c(k07Var, r42Var);
            if (((Boolean) ((tbb) this.i).getValue()).booleanValue()) {
                h(k07Var);
            }
            b();
        }
    }

    public final Float g(k07 k07Var, b82 b82Var, boolean z) {
        float fFloatValue;
        Object next;
        float fA;
        Float fValueOf = Float.valueOf(0.0f);
        Integer numE = null;
        if (!rg6.d(b82Var, z72.a)) {
            if (!(b82Var instanceof a82)) {
                x21.d();
                return null;
            }
            a82 a82Var = (a82) b82Var;
            Float fK = k(k07Var, a82Var.a, a82Var.b);
            if (fK != null) {
                fFloatValue = fK.floatValue();
                p07 p07Var = this.a;
                if (fFloatValue > 0.0f) {
                }
            }
            return null;
        }
        List list = k07Var.k;
        int i = k07Var.m;
        l07 l07Var = (l07) jv2.P(list);
        if (l07Var != null) {
            Iterator it = k07Var.k.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((l07) next).a != 0);
            l07 l07Var2 = (l07) next;
            if (l07Var2 != null) {
                fA = i - l07Var2.p;
            } else {
                fA = (a(k07Var) * l07Var.a) + (i - l07Var.p);
            }
            fFloatValue = i - fA;
            if (z && fFloatValue < 0.0f) {
                numE = e(((Number) this.f.invoke()).intValue());
            }
            if (numE != null && numE.intValue() < (-fFloatValue)) {
                this.G = true;
                fFloatValue = -numE.intValue();
            }
            p07 p07Var2 = this.a;
            return ((fFloatValue > 0.0f || p07Var2.d()) && (fFloatValue >= 0.0f || p07Var2.b())) ? Float.valueOf(fFloatValue) : fValueOf;
        }
        return null;
    }

    public final void h(k07 k07Var) {
        tm2 tm2Var;
        k07Var.getClass();
        int i = k07Var.m;
        if (this.s) {
            float fFloatValue = ((Number) this.d.invoke()).floatValue();
            float fFloatValue2 = (i - k07Var.l) - ((Number) this.e.invoke()).floatValue();
            Integer numValueOf = null;
            for (l07 l07Var : k07Var.k) {
                Object obj = l07Var.l;
                String str = obj instanceof String ? (String) obj : null;
                if (str != null && (tm2Var = (tm2) this.r.get(str)) != null) {
                    Integer num = tm2Var.y;
                    Integer numValueOf2 = tm2Var.c;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        numValueOf2 = Integer.valueOf(Math.max(numValueOf2 != null ? numValueOf2.intValue() : iIntValue, iIntValue));
                    }
                    if (numValueOf2 != null) {
                        int iIntValue2 = numValueOf2.intValue();
                        int i2 = l07Var.p;
                        if (i - i2 > fFloatValue && (i - i2) - l07Var.q < fFloatValue2) {
                            numValueOf = Integer.valueOf(Math.max(numValueOf != null ? numValueOf.intValue() : iIntValue2, iIntValue2));
                        }
                    }
                }
            }
            Integer num2 = this.v;
            if (numValueOf != null) {
                if (num2 == null || numValueOf.intValue() > num2.intValue()) {
                    this.v = numValueOf;
                    this.n.invoke(numValueOf);
                }
            }
        }
    }

    public final void i(int i, String str) {
        int iJ = j(str);
        if (iJ < 0) {
            return;
        }
        this.I = new lr8(str, Integer.valueOf(i));
        this.a.i(iJ, i);
    }

    public final int j(String str) {
        int iIndexOf = this.q.indexOf(str);
        if (iIndexOf < 0) {
            return -1;
        }
        return (this.q.size() - 1) - iIndexOf;
    }

    public final Float k(k07 k07Var, String str, d92 d92Var) {
        Object next;
        float fA;
        float f;
        float fFloatValue;
        int iJ = j(str);
        if (iJ >= 0) {
            List list = k07Var.k;
            int i = k07Var.m;
            l07 l07Var = (l07) jv2.P(list);
            if (l07Var != null) {
                l07 l07Var2 = (l07) jv2.W(list);
                float fFloatValue2 = i - k07Var.l;
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((l07) next).a != iJ);
                l07 l07Var3 = (l07) next;
                if (l07Var3 != null) {
                    fA = l07Var3.q;
                    f = (i - l07Var3.p) - fA;
                } else {
                    fA = a(k07Var);
                    int i2 = l07Var.a;
                    if (iJ < i2) {
                        f = (((i2 - iJ) - 1) * fA) + (i - l07Var.p);
                    } else {
                        f = ((i - l07Var2.p) - l07Var2.q) - ((iJ - l07Var2.a) * fA);
                    }
                }
                int iOrdinal = d92Var.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        fFloatValue2 = (((fFloatValue2 - ((Number) this.d.invoke()).floatValue()) - ((Number) this.e.invoke()).floatValue()) / 2.0f) + ((Number) this.d.invoke()).floatValue();
                        fA /= 2.0f;
                    } else if (iOrdinal != 2) {
                        x21.d();
                        return null;
                    }
                    fFloatValue = fFloatValue2 - fA;
                } else {
                    fFloatValue = ((Number) this.d.invoke()).floatValue();
                }
                return Float.valueOf(fFloatValue - f);
            }
        }
        return null;
    }

    public final boolean l(k07 k07Var, String str) {
        Object next;
        int iJ = j(str);
        if (iJ > 0) {
            float fFloatValue = ((k07Var.m - k07Var.l) - ((Number) this.d.invoke()).floatValue()) - ((Number) this.e.invoke()).floatValue();
            float fA = a(k07Var);
            float f = 0.0f;
            for (int i = 0; i < iJ; i++) {
                Iterator it = k07Var.k.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((l07) next).a != i);
                l07 l07Var = (l07) next;
                f += l07Var != null ? l07Var.q : fA;
            }
            if (f >= fFloatValue) {
                return true;
            }
        }
        return false;
    }

    public final void m(int i) {
        Object next;
        List list;
        Object obj;
        if (i == 0) {
            return;
        }
        lr8 lr8Var = this.I;
        if (lr8Var == null) {
            Iterator it = this.a.g().k.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    list = this.q;
                    obj = ((l07) next).l;
                }
            } while (!jv2.I(list, obj instanceof String ? (String) obj : null));
            l07 l07Var = (l07) next;
            lr8Var = l07Var != null ? new lr8((String) l07Var.l, Integer.valueOf(-l07Var.p)) : null;
            if (lr8Var == null) {
                return;
            }
        }
        i(((Number) lr8Var.b).intValue() + i, (String) lr8Var.a);
    }

    public final void n(b82 b82Var, s42 s42Var) {
        this.y = b82Var;
        this.z = s42Var;
        ekb ekbVar = this.x;
        if (ekbVar == null || !ekbVar.isActive()) {
            this.x = wye.e(this.b, null, null, new db(this, (jf3) null, 22), 3);
        }
    }
}
