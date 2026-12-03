package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hu7 {
    public final ur3 c;
    public final hxb d;
    public final gh3 e;
    public long f;
    public int g;
    public boolean h;
    public fu7 i;
    public final fu7[] j;
    public final fu7[] k;
    public fu7 l;
    public fu7 m;
    public int n;
    public Object o;
    public long p;
    public final z7c a = new z7c();
    public final a8c b = new a8c();
    public ArrayList q = new ArrayList();

    public hu7(ur3 ur3Var, hxb hxbVar, gh3 gh3Var, int i) {
        this.c = ur3Var;
        this.d = hxbVar;
        this.e = gh3Var;
        this.j = new fu7[i];
        this.k = new fu7[i];
    }

    public static boolean m(fu7[] fu7VarArr, long[] jArr, fu7 fu7Var, long j) {
        for (int i = 0; i < fu7VarArr.length; i++) {
            fu7 fu7Var2 = fu7VarArr[i];
            if (fu7Var2 != null) {
                for (fu7 fu7Var3 = fu7Var.m; fu7Var3 != null; fu7Var3 = fu7Var3.m) {
                    if (fu7Var3 == fu7Var2) {
                        return true;
                    }
                }
                if (fu7Var2 != fu7Var) {
                    continue;
                } else {
                    long j2 = jArr[i];
                    if (j2 == Long.MIN_VALUE || j2 >= j) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static mu7 t(b8c b8cVar, Object obj, long j, long j2, a8c a8cVar, z7c z7cVar) {
        b8cVar.g(obj, z7cVar);
        b8cVar.n(z7cVar.c, a8cVar);
        b8cVar.b(obj);
        int i = kc.c.a;
        if (i != 0) {
            if (i == 1) {
                z7cVar.f(0);
            }
            z7cVar.g(0);
        }
        b8cVar.g(obj, z7cVar);
        int iC = z7cVar.c(j);
        return iC == -1 ? new mu7(obj, j2, z7cVar.b(j)) : new mu7(obj, iC, z7cVar.e(iC), j2, -1);
    }

    public final fu7 a() {
        fu7 fu7Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            fu7[] fu7VarArr = this.j;
            if (i2 >= fu7VarArr.length) {
                break;
            }
            if (this.i.equals(fu7VarArr[i2])) {
                fu7VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            fu7[] fu7VarArr2 = this.k;
            int length = fu7VarArr2.length;
            fu7Var = this.i;
            if (i >= length) {
                break;
            }
            if (fu7Var.equals(fu7VarArr2[i])) {
                fu7VarArr2[i] = this.i.m;
            }
            i++;
        }
        fu7Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            fu7 fu7Var2 = this.i;
            this.o = fu7Var2.b;
            this.p = fu7Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        fu7 fu7Var = this.i;
        fu7Var.getClass();
        this.o = fu7Var.b;
        this.p = fu7Var.g.a.d;
        while (fu7Var != null) {
            fu7Var.i();
            fu7Var = fu7Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final fu7 c() {
        fu7 fu7Var = this.i;
        while (fu7Var != null) {
            for (fu7 fu7Var2 : this.k) {
                if (fu7Var == fu7Var2) {
                    return fu7Var;
                }
            }
            fu7Var = fu7Var.m;
        }
        return fu7Var;
    }

    public final fu7 d() {
        fu7 fu7Var = this.i;
        while (fu7Var != null) {
            for (fu7 fu7Var2 : this.j) {
                if (fu7Var == fu7Var2) {
                    return fu7Var;
                }
            }
            fu7Var = fu7Var.m;
        }
        return fu7Var;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0072  */
    public final gu7 e(b8c b8cVar, fu7 fu7Var, long j) {
        b8c b8cVar2;
        kc kcVar;
        gu7 gu7Var;
        Object obj;
        long j2;
        long j3;
        a8c a8cVar;
        long j4;
        long jMax;
        long jV;
        gu7 gu7Var2 = fu7Var.g;
        long j5 = (fu7Var.p + gu7Var2.e) - j;
        long j6 = 0;
        long jMax2 = -9223372036854775807L;
        if (!gu7Var2.g) {
            mu7 mu7Var = gu7Var2.a;
            Object obj2 = mu7Var.a;
            int i = mu7Var.e;
            z7c z7cVar = this.a;
            b8cVar.g(obj2, z7cVar);
            if (!mu7Var.c()) {
                if (i != -1) {
                    z7cVar.f(i);
                }
                int iE = z7cVar.e(i);
                z7cVar.g(i);
                kc kcVar2 = kc.c;
                if (iE != kcVar2.a(i).a) {
                    return i(b8cVar, mu7Var.a, mu7Var.e, iE, gu7Var2.e, mu7Var.d);
                }
                b8cVar.g(obj2, z7cVar);
                z7cVar.d(i);
                kcVar2.a(i).getClass();
                return j(b8cVar, mu7Var.a, 0L, -9223372036854775807L, gu7Var2.e, mu7Var.d);
            }
            int i2 = mu7Var.b;
            kc kcVar3 = kc.c;
            int i3 = kcVar3.a(i2).a;
            if (i3 != -1) {
                int iA = kcVar3.a(i2).a(mu7Var.c);
                if (iA < i3) {
                    return i(b8cVar, mu7Var.a, i2, iA, gu7Var2.d, mu7Var.d);
                }
                long jLongValue = gu7Var2.d;
                if (jLongValue == -9223372036854775807L) {
                    int i4 = z7cVar.c;
                    long j7 = z7cVar.d;
                    a8c a8cVar2 = this.b;
                    if (j7 == -9223372036854775807L) {
                        b8cVar.n(i4, a8cVar2);
                        if (a8cVar2.g && !a8cVar2.i) {
                            jMax2 = Math.max(0L, j5);
                        }
                    }
                    b8cVar2 = b8cVar;
                    kcVar = kcVar3;
                    long j8 = jMax2;
                    Pair pairJ = b8cVar2.j(a8cVar2, z7cVar, z7cVar.c, -9223372036854775807L, j8);
                    if (pairJ != null) {
                        jMax2 = j8;
                        jLongValue = ((Long) pairJ.second).longValue();
                    }
                } else {
                    b8cVar2 = b8cVar;
                    kcVar = kcVar3;
                }
                int i5 = mu7Var.b;
                b8cVar2.g(obj2, z7cVar);
                z7cVar.d(i5);
                kcVar.a(i5).getClass();
                return j(b8cVar2, mu7Var.a, Math.max(0L, jLongValue), jMax2, gu7Var2.d, mu7Var.d);
            }
            return null;
        }
        gu7 gu7Var3 = fu7Var.g;
        mu7 mu7Var2 = gu7Var3.a;
        long j9 = gu7Var3.d;
        int iB = b8cVar.b(mu7Var2.a);
        int i6 = this.g;
        boolean z = this.h;
        z7c z7cVar2 = this.a;
        a8c a8cVar3 = this.b;
        int iD = b8cVar.d(iB, z7cVar2, a8cVar3, i6, z);
        if (iD != -1) {
            int i7 = b8cVar.f(iD, z7cVar2, true).c;
            Object obj3 = z7cVar2.b;
            obj3.getClass();
            long j10 = mu7Var2.d;
            gu7Var = null;
            if (b8cVar.m(i7, a8cVar3, 0L).l == iD) {
                int i8 = z7cVar2.c;
                if (z7cVar2.d != -9223372036854775807L) {
                    jMax = -9223372036854775807L;
                } else {
                    b8cVar.n(i8, a8cVar3);
                    if (!a8cVar3.g || a8cVar3.i) {
                        jMax = -9223372036854775807L;
                    } else {
                        jMax = Math.max(0L, j5);
                    }
                }
                long j11 = jMax;
                Pair pairJ2 = b8cVar.j(a8cVar3, z7cVar2, i7, -9223372036854775807L, j11);
                if (pairJ2 != null) {
                    Object obj4 = pairJ2.first;
                    long jLongValue2 = ((Long) pairJ2.second).longValue();
                    fu7 fu7Var2 = fu7Var.m;
                    if (fu7Var2 == null || !fu7Var2.b.equals(obj4)) {
                        jV = v(obj4);
                        if (jV == -1) {
                            jV = this.f;
                            this.f = 1 + jV;
                        }
                    } else {
                        jV = fu7Var2.g.a.d;
                    }
                    j3 = j11;
                    a8cVar = a8cVar3;
                    obj = obj4;
                    j2 = jV;
                    j4 = jLongValue2;
                    j6 = -9223372036854775807L;
                }
            } else {
                obj = obj3;
                j2 = j10;
                j3 = -9223372036854775807L;
                a8cVar = a8cVar3;
                j4 = 0;
            }
            mu7 mu7VarT = t(b8cVar, obj, j4, j2, a8cVar, z7cVar2);
            long j12 = j4;
            if (j6 != -9223372036854775807L && j9 != -9223372036854775807L) {
                b8cVar.g(mu7Var2.a, z7cVar2).getClass();
                if (kc.c.a > 0) {
                    z7cVar2.g(0);
                }
            }
            return h(b8cVar, mu7VarT, j6, j12, j3);
        }
        gu7Var = null;
        return gu7Var;
    }

    public final fu7 f() {
        fu7[] fu7VarArr = this.j;
        if (fu7VarArr.length == 0) {
            return null;
        }
        fu7 fu7Var = fu7VarArr[0];
        for (fu7 fu7Var2 = this.i; fu7Var2 != null; fu7Var2 = fu7Var2.m) {
            for (fu7 fu7Var3 : fu7VarArr) {
                if (fu7Var2 == fu7Var3) {
                    fu7Var = fu7Var2;
                    break;
                }
            }
        }
        return fu7Var;
    }

    public final long g(b8c b8cVar, mu7 mu7Var) {
        Object obj = mu7Var.a;
        z7c z7cVar = this.a;
        b8cVar.g(obj, z7cVar);
        if (mu7Var.c()) {
            return z7cVar.a(mu7Var.b, mu7Var.c);
        }
        int i = mu7Var.e;
        if (i == -1) {
            return z7cVar.d;
        }
        z7cVar.d(i);
        return 0L;
    }

    public final gu7 h(b8c b8cVar, mu7 mu7Var, long j, long j2, long j3) {
        b8cVar.g(mu7Var.a, this.a);
        boolean zC = mu7Var.c();
        Object obj = mu7Var.a;
        return zC ? i(b8cVar, obj, mu7Var.b, mu7Var.c, j, mu7Var.d) : j(b8cVar, obj, j2, j3, j, mu7Var.d);
    }

    public final gu7 i(b8c b8cVar, Object obj, int i, int i2, long j, long j2) {
        mu7 mu7Var = new mu7(obj, i, i2, j2, -1);
        z7c z7cVar = this.a;
        long jA = b8cVar.g(obj, z7cVar).a(i, i2);
        if (i2 == z7cVar.e(i)) {
            kc kcVar = kc.c;
        }
        z7cVar.g(i);
        long jMax = 0;
        if (jA != -9223372036854775807L && 0 >= jA) {
            jMax = Math.max(0L, jA - 1);
        }
        return new gu7(mu7Var, jMax, -9223372036854775807L, j, jA, false, false, false, false);
    }

    public final gu7 j(b8c b8cVar, Object obj, long j, long j2, long j3, long j4) {
        z7c z7cVar = this.a;
        b8cVar.g(obj, z7cVar);
        int iB = z7cVar.b(j);
        if (iB != -1) {
            z7cVar.g(iB);
        }
        if (iB != -1) {
            z7cVar.g(iB);
        }
        mu7 mu7Var = new mu7(obj, j4, iB);
        boolean z = !mu7Var.c() && iB == -1;
        boolean zO = o(b8cVar, mu7Var);
        boolean zN = n(b8cVar, mu7Var, z);
        long jG = g(b8cVar, mu7Var);
        return new gu7(mu7Var, (jG == -9223372036854775807L || j < jG) ? j : Math.max(0L, jG - 1), j2, j3, jG, false, z, zO, zN);
    }

    public final fu7 k(int i) {
        return this.k[i];
    }

    public final gu7 l(b8c b8cVar, gu7 gu7Var) {
        mu7 mu7Var = gu7Var.a;
        int i = mu7Var.e;
        boolean z = !mu7Var.c() && i == -1;
        boolean zO = o(b8cVar, mu7Var);
        boolean zN = n(b8cVar, mu7Var, z);
        long jG = g(b8cVar, mu7Var);
        Object obj = mu7Var.a;
        z7c z7cVar = this.a;
        b8cVar.g(obj, z7cVar);
        if (mu7Var.c()) {
            z7cVar.g(mu7Var.b);
        } else if (i != -1) {
            z7cVar.g(i);
        }
        return new gu7(mu7Var, gu7Var.b, gu7Var.c, gu7Var.d, jG, false, z, zO, zN);
    }

    public final boolean n(b8c b8cVar, mu7 mu7Var, boolean z) {
        int iB = b8cVar.b(mu7Var.a);
        z7c z7cVar = this.a;
        int i = b8cVar.f(iB, z7cVar, false).c;
        a8c a8cVar = this.b;
        return !b8cVar.m(i, a8cVar, 0L).g && b8cVar.d(iB, z7cVar, a8cVar, this.g, this.h) == -1 && z;
    }

    public final boolean o(b8c b8cVar, mu7 mu7Var) {
        boolean z = !mu7Var.c() && mu7Var.e == -1;
        Object obj = mu7Var.a;
        if (z) {
            if (b8cVar.m(b8cVar.g(obj, this.a).c, this.b, 0L).m == b8cVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        fu7 fu7Var = this.m;
        if (fu7Var == null || fu7Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                fu7 fu7Var2 = (fu7) this.q.get(i);
                if (!fu7Var2.h()) {
                    this.m = fu7Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        fu7 fu7Var;
        x56 x56VarO = b66.o();
        for (fu7 fu7Var2 = this.i; fu7Var2 != null; fu7Var2 = fu7Var2.m) {
            x56VarO.b(fu7Var2.g.a);
        }
        fu7[] fu7VarArr = this.j;
        this.d.f(new l1(19, this, x56VarO, (fu7VarArr.length == 0 || (fu7Var = fu7VarArr[0]) == null) ? null : fu7Var.g.a));
    }

    public final void r(long j) {
        fu7 fu7Var = this.l;
        if (fu7Var != null) {
            crf.q(fu7Var.m == null);
            if (fu7Var.e) {
                fu7Var.a.r(j - fu7Var.p);
            }
        }
    }

    public final int s(fu7 fu7Var) {
        fu7[] fu7VarArr;
        fu7[] fu7VarArr2;
        fu7Var.getClass();
        if (fu7Var == this.l) {
            return 0;
        }
        this.l = fu7Var;
        int i = 0;
        while (true) {
            fu7Var = fu7Var.m;
            if (fu7Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                fu7VarArr = this.j;
                int length = fu7VarArr.length;
                fu7VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (fu7Var == fu7VarArr[i2]) {
                    fu7 fu7Var2 = this.i;
                    fu7VarArr[i2] = fu7Var2;
                    fu7VarArr2[i2] = fu7Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < fu7VarArr2.length; i3++) {
                if (fu7Var == fu7VarArr2[i3]) {
                    fu7VarArr2[i3] = fu7VarArr[i3];
                    i |= 2;
                }
            }
            fu7Var.i();
            this.n--;
        }
        fu7 fu7Var3 = this.l;
        fu7Var3.getClass();
        if (fu7Var3.m != null) {
            fu7Var3.b();
            fu7Var3.m = null;
            fu7Var3.c();
        }
        q();
        return i;
    }

    public final mu7 u(a39 a39Var, b8c b8cVar, Object obj, long j, boolean z, boolean z2) {
        long jV;
        int iB;
        z7c z7cVar = this.a;
        int i = b8cVar.g(obj, z7cVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 == null || (iB = b8cVar.b(obj2)) == -1 || b8cVar.f(iB, z7cVar, false).c != i) {
            fu7 fu7Var = this.i;
            while (true) {
                if (fu7Var == null) {
                    fu7 fu7Var2 = this.i;
                    while (true) {
                        if (fu7Var2 != null) {
                            int iB2 = b8cVar.b(fu7Var2.b);
                            if (iB2 != -1 && b8cVar.f(iB2, z7cVar, false).c == i) {
                                jV = fu7Var2.g.a.d;
                                break;
                            }
                            fu7Var2 = fu7Var2.m;
                        } else {
                            jV = v(obj);
                            if (jV != -1) {
                                break;
                            }
                            jV = this.f;
                            this.f = 1 + jV;
                            if (this.i != null) {
                                break;
                            }
                            this.o = obj;
                            this.p = jV;
                            break;
                        }
                    }
                } else {
                    if (fu7Var.b.equals(obj)) {
                        jV = fu7Var.g.a.d;
                        break;
                    }
                    fu7Var = fu7Var.m;
                }
            }
        } else {
            jV = this.p;
        }
        a8c a8cVar = this.b;
        if (!z && !z2) {
            mu7 mu7Var = a39Var.b;
            long j2 = jV;
            mu7 mu7VarT = t(b8cVar, obj, j, j2, a8cVar, z7cVar);
            if (mu7Var.c() && mu7Var.equals(mu7VarT)) {
                return mu7Var;
            }
            b8cVar.g(obj, z7cVar);
            return new mu7(obj, j2, z7cVar.b(j));
        }
        Object obj3 = obj;
        long j3 = jV;
        b8cVar.g(obj3, z7cVar);
        b8cVar.n(z7cVar.c, a8cVar);
        int iB3 = b8cVar.b(obj);
        boolean z4 = false;
        while (iB3 >= a8cVar.l) {
            b8cVar.f(iB3, z7cVar, true);
            boolean z5 = kc.c.a <= 0 ? z3 : true;
            z4 |= z5;
            a8c a8cVar2 = a8cVar;
            if (z7cVar.c(z7cVar.d) != -1) {
                obj3 = z7cVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || z7cVar.d != 0)) {
                a8cVar = a8cVar2;
                break;
            }
            iB3--;
            z3 = false;
            a8cVar = a8cVar2;
        }
        mu7 mu7VarT2 = t(b8cVar, obj3, j, j3, a8cVar, z7cVar);
        Object obj4 = mu7VarT2.a;
        int i2 = mu7VarT2.b;
        if (i2 != -1 && !z) {
            b8cVar.g(obj4, z7cVar);
            kc.c.a(i2).getClass();
            if (0 != j) {
                return new mu7(obj4, mu7VarT2.d, z7cVar.b(j));
            }
        }
        return mu7VarT2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            fu7 fu7Var = (fu7) this.q.get(i);
            if (fu7Var.b.equals(obj)) {
                return fu7Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(b8c b8cVar) {
        b8c b8cVar2;
        fu7 fu7Var;
        fu7 fu7Var2 = this.i;
        if (fu7Var2 == null) {
            return 0;
        }
        int iB = b8cVar.b(fu7Var2.b);
        while (true) {
            b8cVar2 = b8cVar;
            iB = b8cVar2.d(iB, this.a, this.b, this.g, this.h);
            while (true) {
                fu7Var = fu7Var2.m;
                if (fu7Var == null || fu7Var2.g.g) {
                    break;
                }
                fu7Var2 = fu7Var;
            }
            if (iB == -1 || fu7Var == null || b8cVar2.b(fu7Var.b) != iB) {
                break;
            }
            fu7Var2 = fu7Var;
            b8cVar = b8cVar2;
        }
        int iS = s(fu7Var2);
        fu7Var2.g = l(b8cVar2, fu7Var2.g);
        return iS;
    }

    public final int x(b8c b8cVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        gu7 gu7VarB;
        fu7 fu7Var = null;
        for (fu7 fu7Var2 = this.i; fu7Var2 != null; fu7Var2 = fu7Var2.m) {
            gu7 gu7Var = fu7Var2.g;
            mu7 mu7Var = gu7Var.a;
            if (fu7Var != null) {
                gu7 gu7VarE = e(b8cVar, fu7Var, j);
                if (gu7VarE != null) {
                    long j3 = gu7VarE.b;
                    long j4 = gu7Var.c;
                    j2 = -9223372036854775807L;
                    long j5 = gu7Var.b;
                    i = 0;
                    if (mu7Var.equals(gu7VarE.a)) {
                        if (j5 != j3) {
                            if (j4 != -9223372036854775807L) {
                                long j6 = gu7VarE.c;
                                if (j6 != -9223372036854775807L) {
                                    if (Math.abs((j3 - j6) - (j5 - j4)) >= 5000000) {
                                    }
                                }
                            }
                        }
                        gu7VarB = j5 != j3 ? gu7VarE.b(j5, j4) : gu7VarE;
                    }
                }
                return s(fu7Var);
            }
            gu7VarB = l(b8cVar, gu7Var);
            j2 = -9223372036854775807L;
            i = 0;
            long j7 = gu7Var.d;
            long j8 = gu7Var.e;
            gu7 gu7VarA = gu7VarB.a(j7);
            fu7Var2.g = gu7VarA;
            long j9 = gu7VarB.e;
            if (j8 != j9) {
                long j10 = j9 == j2 ? Long.MAX_VALUE : j9 + fu7Var2.p;
                int i2 = (gu7VarA.f || !m(this.j, jArr, fu7Var2, j10)) ? i : 1;
                boolean zM = m(this.k, jArr2, fu7Var2, j10);
                int iS = s(fu7Var2);
                if (iS != 0) {
                    return iS;
                }
                int i3 = (i2 == 0 || (j8 == j2 && mu7Var.e == -1)) ? i : 1;
                return zM ? i3 | 2 : i3;
            }
            fu7Var = fu7Var2;
        }
        return 0;
    }
}
