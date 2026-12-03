package defpackage;

import io.jsonwebtoken.JwtParser;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h72 {
    public static final Set s = x40.O(new Character[]{'\\', '`', '*', '_', '~', '[', ']', '<', '>'});
    public static final Set t = x40.O(new Character[]{Character.valueOf(JwtParser.SEPARATOR_CHAR), ',', ';', ':', '!', '?', '\'', '\"'});
    public static final Set u = x40.O(new Character[]{'<', '>', '(', ')', '[', ']'});
    public final g52 a;
    public final Map b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;
    public final ArrayList h;
    public String i;
    public boolean j;
    public final y52 k;
    public final ArrayList l;
    public boolean m;
    public final ArrayList n;
    public final ArrayList o;
    public boolean p;
    public final ArrayList q;
    public final HashSet r;

    public h72(g52 g52Var, Map map, boolean z) {
        map.getClass();
        this.a = g52Var;
        this.b = map;
        this.c = z;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.k = new y52(0);
        this.l = new ArrayList();
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.q = new ArrayList();
        this.r = new HashSet();
    }

    public final void a() {
        f();
        e();
        g();
        h();
        ArrayList arrayList = this.o;
        if (!arrayList.isEmpty()) {
            this.d.add(new a52(jv2.v0(arrayList)));
            arrayList.clear();
        }
        b();
    }

    public final void b() {
        ArrayList arrayList = this.q;
        if (arrayList.isEmpty()) {
            return;
        }
        this.d.add(new y42(jv2.v0(arrayList)));
        arrayList.clear();
    }

    public final void c() {
        ArrayList arrayList = this.l;
        String strV = jv2.V(arrayList, "\n", null, null, null, 62);
        g52 g52Var = this.a;
        g52 g52Var2 = g52.b;
        if (g52Var != g52Var2) {
            g52Var2 = g52.a;
        }
        ArrayList arrayListT = mnf.t(strV, g52Var2, this.b, true);
        if (!arrayListT.isEmpty()) {
            this.d.add(new b52(arrayListT, bn4.a));
        }
        arrayList.clear();
    }

    public final void d() {
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!sob.K((String) obj)) {
                    this.d.add(new c52(jv2.V(arrayList, "\n", null, null, null, 62), this.i));
                    break;
                }
            }
        }
        arrayList.clear();
        this.i = null;
    }

    public final void e() {
        ArrayList arrayList = this.f;
        if (arrayList.isEmpty()) {
            return;
        }
        this.d.add(new h52(jv2.v0(arrayList)));
        arrayList.clear();
    }

    public final void f() {
        ArrayList arrayList = this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        this.d.add(new i52(i(arrayList)));
        arrayList.clear();
    }

    public final void g() {
        ArrayList arrayList = this.g;
        if (arrayList.isEmpty()) {
            return;
        }
        this.d.add(new k52(i(arrayList)));
        arrayList.clear();
    }

    public final void h() {
        Integer numValueOf;
        q72 q72Var;
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(kv2.d(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(d8f.d((String) obj));
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            List list = (List) obj2;
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((String) it.next()).length() > 0) {
                        arrayList3.add(obj2);
                        break;
                    }
                }
            }
        }
        boolean z = arrayList3.size() >= 2 && d8f.g((List) arrayList3.get(1)) && !d8f.g((List) arrayList3.get(0));
        List listE0 = bn4.a;
        List list2 = z ? (List) arrayList3.get(0) : listE0;
        List list3 = z ? (List) arrayList3.get(1) : listE0;
        List listJ = jv2.J(arrayList3, z ? 2 : 0);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : listJ) {
            if (!d8f.g((List) obj3)) {
                arrayList4.add(obj3);
            }
        }
        int size3 = list2.size();
        Iterator it2 = arrayList4.iterator();
        r72 r72Var = null;
        if (it2.hasNext()) {
            numValueOf = Integer.valueOf(((List) it2.next()).size());
            while (it2.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((List) it2.next()).size());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
        } else {
            numValueOf = null;
        }
        int iMax = Math.max(size3, numValueOf != null ? numValueOf.intValue() : 0);
        if (iMax > 0) {
            sa6 sa6VarM = pj1.m(0, iMax);
            ArrayList arrayList5 = new ArrayList(kv2.d(sa6VarM, 10));
            Iterator it3 = sa6VarM.iterator();
            while (((ra6) it3).d) {
                int iNextInt = ((xp1) it3).nextInt();
                int size4 = list3.size();
                q72 q72Var2 = q72.a;
                if (iNextInt < size4) {
                    boolean zT = zob.t((String) list3.get(iNextInt), ":", false);
                    boolean zK = zob.k((String) list3.get(iNextInt), ":", false);
                    if (zT && zK) {
                        q72Var = q72.b;
                    } else if (zK) {
                        q72Var = q72.c;
                    }
                    q72Var2 = q72Var;
                }
                arrayList5.add(q72Var2);
            }
            if (z) {
                int size5 = iMax - list2.size();
                ArrayList arrayList6 = new ArrayList(size5);
                for (int i3 = 0; i3 < size5; i3++) {
                    arrayList6.add("");
                }
                listE0 = jv2.e0(list2, arrayList6);
            }
            ArrayList arrayList7 = new ArrayList(kv2.d(arrayList4, 10));
            int size6 = arrayList4.size();
            int i4 = 0;
            while (i4 < size6) {
                Object obj4 = arrayList4.get(i4);
                i4++;
                List list4 = (List) obj4;
                int size7 = iMax - list4.size();
                ArrayList arrayList8 = new ArrayList(size7);
                for (int i5 = 0; i5 < size7; i5++) {
                    arrayList8.add("");
                }
                arrayList7.add(jv2.e0(list4, arrayList8));
            }
            r72Var = new r72(listE0, arrayList7, arrayList5);
        }
        if (r72Var != null) {
            this.d.add(new m52(r72Var));
        }
        arrayList.clear();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x005b  */
    /* JADX WARN: Code duplicated, block: B:26:0x005e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0063 A[SYNTHETIC] */
    public final String i(ArrayList arrayList) {
        boolean z;
        String str;
        int iOrdinal = this.a.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                StringBuilder sb = new StringBuilder();
                Iterator it = arrayList.iterator();
                int i = 0;
                while (it.hasNext()) {
                    int i2 = i + 1;
                    String strC = (String) it.next();
                    if (zob.k(strC, "\\", false)) {
                        strC = sob.C(1, strC);
                    } else {
                        if (!zob.k(strC, "  ", false)) {
                            z = false;
                        }
                        sb.append(sob.l0(strC, ' '));
                        if (i >= arrayList.size() - 1) {
                            if (z) {
                                str = "\n";
                            } else {
                                str = " ";
                            }
                            sb.append(str);
                        }
                        i = i2;
                    }
                    z = true;
                    sb.append(sob.l0(strC, ' '));
                    if (i >= arrayList.size() - 1) {
                        if (z) {
                            str = "\n";
                        } else {
                            str = " ";
                        }
                        sb.append(str);
                    }
                    i = i2;
                }
                return sb.toString();
            }
            if (iOrdinal != 2) {
                x21.d();
                return null;
            }
        }
        return jv2.V(arrayList, "\n", null, null, null, 62);
    }
}
