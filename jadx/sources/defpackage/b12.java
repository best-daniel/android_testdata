package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class b12 {
    public final cf3 a;
    public final clb b;
    public final clb c;
    public final rr1 d;
    public final d6 e;
    public List f;
    public boolean g;
    public ekb h;
    public yo2 i;
    public tb2 j;
    public gh3 k;
    public int l;
    public boolean m;
    public lr8 n;
    public String o;
    public ekb p;
    public final HashSet q;
    public boolean r;
    public ekb s;
    public ekb t;

    /* JADX WARN: Multi-variable type inference failed */
    public b12(cf3 cf3Var, String str, ez ezVar) {
        this.a = cf3Var;
        clb clbVarA = anf.a(new y02(str, null, 2097150));
        this.b = clbVarA;
        this.c = clbVarA;
        this.d = new rr1(cf3Var, ezVar);
        this.e = new d6(2, 0 == true ? 1 : 0, 4);
        this.f = bn4.a;
        this.l = 200;
        this.q = new HashSet();
    }

    /* JADX WARN: Code duplicated, block: B:98:0x0260 A[EDGE_INSN: B:98:0x0260->B:103:0x026d BREAK  A[LOOP:0: B:74:0x01f4->B:87:0x023a], PHI: r6
      0x0260: PHI (r6v17 int) = (r6v16 int), (r6v15 int), (r6v15 int) binds: [B:101:0x026a, B:94:0x0255, B:96:0x025d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [jf3] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v19 */
    public final void a(m12 m12Var) {
        boolean z;
        String string;
        m12Var.getClass();
        boolean z2 = m12Var instanceof k12;
        int i = 3;
        cf3 cf3Var = this.a;
        HashSet hashSet = this.q;
        int i2 = 1;
        int i3 = 0;
        ?? r8 = 0;
        ir1Var = null;
        ir1Var = null;
        ir1Var = null;
        ir1Var = null;
        mr1 ir1Var = null;
        if (z2) {
            this.m = false;
            c();
            if (((k12) m12Var).a) {
                hashSet.clear();
                q();
                o(y02.a(g(), null, null, null, null, null, false, null, 0, 0, 0, null, false, false, null, true, null, this.g ? g().q : null, null, null, false, null, 1982463));
                this.g = true;
                b();
                return;
            }
            this.g = false;
            if (g().n != null) {
                o(y02.a(g(), null, null, null, null, null, false, null, 0, 0, 0, null, false, false, null, false, null, null, null, null, false, null, 2031615));
                return;
            } else if (hashSet.isEmpty()) {
                o(y02.a(g(), null, null, null, null, null, false, null, 0, 0, 0, null, false, false, null, false, null, null, null, null, false, null, 1982463));
                return;
            } else {
                this.r = true;
                this.s = wye.e(cf3Var, null, null, new a12(this, r8, i), 3);
                return;
            }
        }
        if (m12Var instanceof f12) {
            b();
            f12 f12Var = (f12) m12Var;
            String str = f12Var.b;
            String str2 = f12Var.a;
            if (str2 != null) {
                int iHashCode = str2.hashCode();
                if (iHashCode != -309554118) {
                    if (iHashCode != 3565976) {
                        if (iHashCode == 1224578480 && str2.equals("thinking")) {
                            ir1Var = f12Var.c ? lr1.a : jr1.a;
                        }
                    } else if (str2.equals("tool")) {
                        ir1Var = new kr1(str != null ? str : "");
                    }
                } else if (str2.equals("retrying")) {
                    ir1Var = new ir1(str != null ? str : "");
                }
            }
            o(y02.a(g(), null, null, null, null, null, false, null, 0, 0, 0, null, false, false, null, false, null, ir1Var, null, null, false, null, 2031615));
            return;
        }
        if (m12Var instanceof j12) {
            c();
            this.m = false;
            lr8 lr8Var = this.n;
            u52 u52Var = (lr8Var == null || ((Number) lr8Var.a).intValue() != ((j12) m12Var).a) ? new u52() : (u52) lr8Var.b;
            j12 j12Var = (j12) m12Var;
            int i4 = j12Var.a;
            this.n = new lr8(Integer.valueOf(i4), u52Var);
            y02 y02VarG = g();
            String str3 = j12Var.b;
            StringBuilder sb = u52Var.c;
            StringBuilder sb2 = u52Var.b;
            StringBuilder sb3 = u52Var.a;
            sb3.append(str3);
            int iLastIndexOf = sb3.lastIndexOf("<");
            if (iLastIndexOf < 0 || sb3.indexOf(">", iLastIndexOf) >= 0) {
                iLastIndexOf = sb3.length();
            }
            if (iLastIndexOf > 0) {
                kp9 kp9Var = v52.e;
                String strSubstring = sb3.substring(0, iLastIndexOf);
                strSubstring.getClass();
                sb2.append(kp9Var.f(strSubstring, ""));
                sb3.delete(0, iLastIndexOf);
            }
            int length = sb2.length();
            ld5 ld5Var = new ld5(kp9.b(v52.f, sb2));
            int i5 = 0;
            while (true) {
                if (!ld5Var.hasNext()) {
                    int iLastIndexOf2 = sb2.lastIndexOf("[");
                    if (iLastIndexOf2 >= i5 && sb2.indexOf("]", iLastIndexOf2) < 0 && sb2.indexOf("\n", iLastIndexOf2) < 0) {
                        if (iLastIndexOf2 <= i5) {
                            length = iLastIndexOf2;
                            break;
                        }
                        length = iLastIndexOf2 - 1;
                        if (sb2.charAt(length) == ' ') {
                            break;
                        }
                        length = iLastIndexOf2;
                        break;
                    }
                    if (length <= i5) {
                        break;
                    }
                    iLastIndexOf2 = length - 1;
                    if (sb2.charAt(iLastIndexOf2) != ' ') {
                        break;
                    }
                    length = iLastIndexOf2;
                    break;
                }
                wq7 wq7Var = (wq7) ld5Var.next();
                Matcher matcher = wq7Var.a;
                int i6 = wq7Var.b().b + i2;
                if (i6 == length) {
                    String strGroup = matcher.group();
                    strGroup.getClass();
                    if (strGroup.length() == 0) {
                        g8a.j("Char sequence is empty.");
                        return;
                    } else if (strGroup.charAt(0) != ' ') {
                        String strGroup2 = matcher.group();
                        strGroup2.getClass();
                        if (sob.L(strGroup2) != ' ') {
                            length = wq7Var.b().a;
                            break;
                        }
                    } else {
                        continue;
                    }
                }
                i5 = i6;
                i2 = 1;
            }
            if (length > 0) {
                kp9 kp9Var2 = v52.f;
                String strSubstring2 = sb2.substring(0, length);
                strSubstring2.getClass();
                u52.a(sb, kp9Var2.f(strSubstring2, ""));
                sb2.delete(0, length);
            }
            StringBuilder sb4 = new StringBuilder(sb);
            u52.a(sb4, v52.f.f(sb2.toString() + ((Object) sb3), ""));
            o(y02.a(y02VarG, null, null, null, null, null, false, null, 0, 0, 0, null, false, false, new z02(i4, sob.k0(sb4.toString()).toString()), false, null, null, null, null, false, null, 2072575));
            return;
        }
        if (m12Var instanceof g12) {
            List list = this.f;
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    } else if (rg6.d(((w02) it.next()).a, ((g12) m12Var).b)) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            g12 g12Var = (g12) m12Var;
            String str4 = g12Var.b;
            String str5 = g12Var.e;
            if (rg6.d(str5, "chat") && !z) {
                hashSet.add(str4);
                q();
            }
            if (g().n == null) {
                return;
            }
            boolean zD = rg6.d(str5, "chat");
            String str6 = g12Var.c;
            if (zD) {
                string = g7f.b(str6);
            } else {
                kp9 kp9Var3 = v52.d;
                String strB = v7f.b(str6);
                string = !sob.z(strB, "  ", false) ? sob.k0(strB).toString() : sob.k0(v52.g.f(strB, " ")).toString();
            }
            if (string.length() == 0 && g12Var.f.isEmpty() && g12Var.g.isEmpty() && g12Var.h.isEmpty()) {
                d();
                return;
            }
            if (z) {
                d();
                return;
            }
            this.o = str4;
            ekb ekbVar = this.p;
            if (ekbVar != null) {
                ekbVar.cancel(null);
            }
            this.p = wye.e(cf3Var, null, null, new a12(this, r8, i3), 3);
            return;
        }
        if (!(m12Var instanceof h12)) {
            if (!(m12Var instanceof i12)) {
                if (m12Var instanceof l12) {
                    return;
                }
                x21.d();
                return;
            } else {
                w02 w02Var = g().r;
                if (rg6.d(w02Var != null ? w02Var.a : 0, ((i12) m12Var).a)) {
                    f();
                    return;
                }
                return;
            }
        }
        yo2 yo2Var = ((h12) m12Var).a;
        List list2 = this.f;
        if (!list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (rg6.d(((w02) it2.next()).a, yo2Var.b)) {
                    return;
                }
            }
        }
        if (g().r != null && rg6.d(this.i, yo2Var)) {
            ekb ekbVar2 = this.h;
            if (ekbVar2 != null) {
                ekbVar2.cancel(null);
            }
            this.h = wye.e(cf3Var, null, null, new a12(this, r8, 1), 3);
            return;
        }
        w02 w02VarG = g7f.g(yo2Var);
        if (w02VarG == null) {
            return;
        }
        ekb ekbVar3 = this.h;
        if (ekbVar3 != null) {
            ekbVar3.cancel(null);
        }
        this.h = wye.e(cf3Var, null, null, new a12(this, r8, 1), 3);
        w02 w02Var2 = g().r;
        if (w02Var2 != null && rg6.d(w02Var2.a, w02VarG.a)) {
            List list3 = w02Var2.n;
            int size = list3 != null ? list3.size() : 0;
            List list4 = w02VarG.n;
            if (size >= (list4 != null ? list4.size() : 0)) {
                return;
            }
        }
        w02 w02VarA = w02.a(w02VarG, null, null, null, null, null, null, null, null, null, null, null, null, null, j92.LIVE, null, null, -1, 119);
        this.i = yo2Var;
        o(y02.a(g(), null, null, null, null, jv2.f0(this.f, w02VarA), false, null, 0, 0, 0, null, false, false, null, false, null, null, w02VarA, null, false, null, 1966063));
        m();
    }

    public final void b() {
        ekb ekbVar = this.t;
        jf3 jf3Var = null;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        this.t = wye.e(this.a, null, null, new a12(this, jf3Var, 2), 3);
    }

    public final void c() {
        this.r = false;
        ekb ekbVar = this.s;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        this.s = null;
    }

    public final void d() {
        this.n = null;
        this.o = null;
        ekb ekbVar = this.p;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        this.p = null;
        if (g().n != null) {
            o(y02.a(g(), null, null, null, null, null, false, null, 0, 0, 0, null, false, false, null, false, null, null, null, null, false, null, 2088959));
        }
    }

    public final void e() {
        c();
        ekb ekbVar = this.t;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        this.t = null;
        this.g = false;
        o(y02.a(g(), null, null, null, null, null, false, null, 0, 0, 0, null, false, false, null, false, null, null, null, null, false, null, 1982463));
    }

    public final void f() {
        ekb ekbVar = this.h;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        this.h = null;
        this.i = null;
        if (g().r == null) {
            return;
        }
        o(y02.a(g(), null, null, null, null, this.f, false, null, 0, 0, 0, null, false, false, null, false, null, null, null, null, false, null, 1966063));
        m();
    }

    public final y02 g() {
        return (y02) this.b.getValue();
    }

    public final w02 h() {
        Object objPrevious;
        List list = this.f;
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            objPrevious = listIterator.previous();
            if (((w02) objPrevious).b()) {
                return (w02) objPrevious;
            }
        }
        objPrevious = null;
        return (w02) objPrevious;
    }

    public final String i() {
        vf2 vf2Var;
        String str;
        m92 m92Var = g().c;
        if (m92Var != null && m92Var.b.equals("character_direct") && !m92Var.i && (vf2Var = m92Var.d) != null && (str = vf2Var.f) != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        return g().a;
    }

    public final boolean j() {
        m92 m92Var = g().c;
        if (m92Var != null) {
            return m92Var.b.equals("character");
        }
        String str = g().d;
        return str == null || g().b == null || rg6.d(g().b, str);
    }

    public final void k(String str, boolean z) {
        str.getClass();
        if (!str.equals(g().b) || g().l == z) {
            return;
        }
        o(y02.a(g(), null, null, null, null, null, false, null, 0, 0, 0, null, z, false, null, false, null, null, null, null, false, null, 2095103));
        m();
    }

    public final void l(boolean z) {
        if (g().m == z) {
            return;
        }
        o(y02.a(g(), null, null, null, null, null, false, null, 0, 0, 0, null, false, z, null, false, null, null, null, null, false, null, 2093055));
        m();
    }

    public final void m() {
        String str;
        Map linkedHashMap;
        v02 v02Var;
        e02 e02Var;
        e02 e02Var2;
        y02 y02VarG = g();
        List list = y02VarG.e;
        m92 m92Var = y02VarG.c;
        if (m92Var != null) {
            str = m92Var.b;
        } else {
            str = j() ? "character" : "";
        }
        boolean z = m92Var != null ? m92Var.i : false;
        int i = y02VarG.j;
        Double d = y02VarG.k;
        boolean z2 = y02VarG.l;
        boolean z3 = y02VarG.m;
        list.getClass();
        boolean z4 = str.equals("direct") || str.equals("character") || str.equals("character_direct");
        if (z || !z4) {
            linkedHashMap = cn4.a;
        } else {
            linkedHashMap = new LinkedHashMap();
            Iterator it = list.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                v02Var = v02.USER;
                e02Var = c02.a;
                e02Var2 = b02.a;
                if (!zHasNext) {
                    break;
                }
                w02 w02Var = (w02) it.next();
                if (w02Var.b() && w02Var.b == v02Var && !rg6.d(w02Var.f, Boolean.FALSE) && rg6.d(w02Var.K, "pending")) {
                    String str2 = w02Var.a;
                    if (z3 && !z2) {
                        e02Var = e02Var2;
                    }
                    linkedHashMap.put(str2, e02Var);
                }
            }
            Iterator it2 = new uq7(list).iterator();
            w02 w02Var2 = null;
            w02 w02Var3 = null;
            while (true) {
                ListIterator listIterator = (ListIterator) ((iw9) it2).b;
                if (!listIterator.hasPrevious()) {
                    break;
                }
                w02 w02Var4 = (w02) listIterator.previous();
                if (w02Var4.b()) {
                    if (w02Var4.b != v02Var || rg6.d(w02Var4.f, Boolean.FALSE)) {
                        break;
                    }
                    if (w02Var3 == null) {
                        w02Var3 = w02Var4;
                    } else {
                        Integer num = w02Var4.i;
                        if ((num != null ? num.intValue() : Integer.MAX_VALUE) <= i) {
                            w02Var2 = w02Var4;
                            break;
                        }
                    }
                }
            }
            if (w02Var3 != null) {
                Integer num2 = w02Var3.i;
                String str3 = w02Var3.a;
                String str4 = w02Var3.K;
                if (!rg6.d(str4, "failed")) {
                    if (rg6.d(str4, "pending")) {
                        if (z3 && !z2) {
                            e02Var = e02Var2;
                        }
                        linkedHashMap.put(str3, e02Var);
                    } else if (num2 == null || num2.intValue() > i) {
                        linkedHashMap.put(str3, a02.a);
                    } else {
                        linkedHashMap.put(str3, new d02(d));
                    }
                    if (num2 != null) {
                        linkedHashMap.put(w02Var2.a, new d02(d));
                    }
                } else if (num2 != null && d != null && d.doubleValue() > w02Var3.d && w02Var2 != null) {
                    linkedHashMap.put(w02Var2.a, new d02(d));
                }
            }
        }
        if (linkedHashMap.equals(y02VarG.s)) {
            return;
        }
        o(y02.a(g(), null, null, null, null, null, false, null, 0, 0, 0, null, false, false, null, false, null, null, null, linkedHashMap, false, null, 1835007));
    }

    public final void n(String str) {
        str.getClass();
        if (rg6.d(g().u, str)) {
            return;
        }
        o(y02.a(g(), null, null, null, null, null, false, null, 0, 0, 0, null, false, false, null, false, null, null, null, null, false, str, 1048575));
    }

    public final void o(y02 y02Var) {
        boolean zBooleanValue;
        clb clbVar = this.b;
        y02 y02Var2 = (y02) clbVar.getValue();
        clbVar.k(null, y02Var);
        if (y02Var2.o == y02Var.o && rg6.d(y02Var2.p, y02Var.p) && rg6.d(y02Var2.q, y02Var.q)) {
            m92 m92Var = y02Var2.c;
            Boolean boolValueOf = m92Var != null ? Boolean.valueOf(m92Var.i) : null;
            m92 m92Var2 = y02Var.c;
            if (rg6.d(boolValueOf, m92Var2 != null ? Boolean.valueOf(m92Var2.i) : null)) {
                return;
            }
        }
        boolean z = g().o;
        mr1 mr1Var = g().q;
        Boolean bool = g().p;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            m92 m92Var3 = g().c;
            zBooleanValue = m92Var3 != null ? m92Var3.i : false;
        }
        this.d.c(new or1(z, mr1Var, zBooleanValue));
    }

    public final void p(h92 h92Var) {
        String str;
        tb2 tb2Var = this.j;
        if (tb2Var == null || (str = g().b) == null) {
            return;
        }
        gh3 gh3Var = this.k;
        if (gh3Var != null) {
            gh3Var.i();
        }
        this.k = tb2Var.s(new n08(str, vb2.c), h92Var, new pa2(tb2Var, str, this.l, 0), new y1(this, 25));
    }

    public final void q() {
        boolean z = !this.q.isEmpty();
        if (g().t != z) {
            o(y02.a(g(), null, null, null, null, null, false, null, 0, 0, 0, null, false, false, null, false, null, null, null, null, z, null, 1572863));
        }
    }

    public final void r() {
        gh3 gh3Var = this.k;
        if (gh3Var != null) {
            gh3Var.i();
        }
        this.k = null;
        this.j = null;
        this.f = bn4.a;
        this.i = null;
        ekb ekbVar = this.h;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        this.h = null;
        this.g = false;
        d();
        this.q.clear();
        c();
        ekb ekbVar2 = this.t;
        if (ekbVar2 != null) {
            ekbVar2.cancel(null);
        }
        this.t = null;
        this.m = false;
        o(new y02(g().a, g().u, 1048574));
    }

    public final void s(m92 m92Var) {
        if (!m92Var.a.equals(g().b) || rg6.d(g().c, m92Var)) {
            return;
        }
        o(y02.a(g(), null, null, m92Var, null, null, false, null, 0, 0, 0, null, false, false, null, false, null, null, null, null, false, null, 2097147));
        m();
    }
}
