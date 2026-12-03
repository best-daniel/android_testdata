package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h79 implements tz6 {
    public final int a;
    public final i46 b;
    public final Function1 c;
    public bd3 d;
    public pqb e;
    public yw6 f;
    public boolean g;
    public boolean h;
    public boolean i;
    public Object j;
    public boolean k;
    public g79 l;
    public boolean m;
    public long n;
    public long o;
    public long p = z08.a();
    public boolean q;
    public final /* synthetic */ m30 r;

    public h79(m30 m30Var, int i, i46 i46Var, Function1 function1) {
        this.r = m30Var;
        this.a = i;
        this.b = i46Var;
        this.c = function1;
    }

    @Override // defpackage.tz6
    public final void a() {
        this.m = true;
    }

    public final void b() {
        yw6 yw6Var = this.f;
        if (yw6Var != null) {
            switch (yw6Var.a) {
                case 0:
                    break;
                default:
                    rw6 rw6VarB = yw6Var.b();
                    if ((rw6VarB != null ? rw6VarB.f : null) != null) {
                        yw6Var.b.g(yw6Var.c);
                    }
                    break;
            }
        }
        this.f = null;
        pqb pqbVar = this.e;
        if (pqbVar != null) {
            pqbVar.a();
        }
        this.e = null;
        this.l = null;
    }

    public final boolean c(rrb rrbVar) {
        boolean zD;
        if (!this.r.b) {
            return false;
        }
        if (this.m) {
            Trace.beginSection("compose:lazy:prefetch:execute:urgent");
            try {
                zD = d(rrbVar);
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } else {
            zD = d(rrbVar);
        }
        Trace.setCounter("compose:lazy:prefetch:execute:item", -1L);
        return zD;
    }

    @Override // defpackage.tz6
    public final void cancel() {
        if (this.h) {
            return;
        }
        this.h = true;
        b();
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01ec  */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v9 */
    public final boolean d(rrb rrbVar) {
        ?? r12;
        pqb pqbVarE;
        int i = this.a;
        long j = i;
        Trace.setCounter("compose:lazy:prefetch:execute:item", j);
        iz6 iz6Var = (iz6) ((hz6) this.r.c).b.invoke();
        if (!this.h) {
            int iA = iz6Var.a();
            if (i >= 0 && i < iA) {
                Object objB = iz6Var.b(i);
                Object obj = this.j;
                if (obj != null && !rg6.d(objB, obj)) {
                    b();
                    return false;
                }
                Object objC = iz6Var.c(i);
                i46 i46Var = this.b;
                al0 al0Var = (al0) i46Var.c;
                if (i46Var.b != objC || al0Var == null) {
                    q68 q68Var = (q68) i46Var.d;
                    Object objG = q68Var.g(objC);
                    Object obj2 = objG;
                    if (objG == null) {
                        al0 al0Var2 = new al0();
                        al0Var2.e = -1;
                        q68Var.m(objC, al0Var2);
                        obj2 = al0Var2;
                    }
                    al0Var = (al0) obj2;
                    i46Var.b = objC;
                    i46Var.c = al0Var;
                }
                e();
                long jA = rrbVar.a();
                this.n = jA;
                this.p = z08.a();
                this.o = 0L;
                Trace.setCounter("compose:lazy:prefetch:available_time_nanos", jA);
                if (!e()) {
                    if (g(this.n, al0Var.a + al0Var.b)) {
                        Trace.beginSection("compose:lazy:prefetch:compose");
                        try {
                            f(objB, objC, al0Var);
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    }
                    if (!e()) {
                        return true;
                    }
                }
                if (this.f != null) {
                    if (!g(this.n, al0Var.c)) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:apply");
                    try {
                        yw6 yw6Var = this.f;
                        if (yw6Var == null) {
                            throw new IllegalArgumentException("Nothing to apply!");
                        }
                        switch (yw6Var.a) {
                            case 0:
                                pqbVarE = yw6Var.b.e(yw6Var.c);
                                break;
                            default:
                                zw6 zw6Var = yw6Var.b;
                                rw6 rw6VarB = yw6Var.b();
                                if (rw6VarB != null) {
                                    zw6Var.c(rw6VarB, false);
                                }
                                pqbVarE = zw6Var.e(yw6Var.c);
                                break;
                        }
                        this.e = pqbVarE;
                        this.f = null;
                        this.i = true;
                        Trace.endSection();
                        h();
                        al0Var.c = al0.a(this.o, al0Var.c);
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                if (!this.k) {
                    if (this.n <= r13) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                    try {
                        pqb pqbVar = this.e;
                        if (pqbVar == null) {
                            throw qq6.k("Should precompose before resolving nested prefetch states");
                        }
                        oo9 oo9Var = new oo9();
                        pqbVar.d(new fa0(oo9Var, 2));
                        List list = (List) oo9Var.a;
                        this.l = list != null ? new g79(this, list) : null;
                        this.k = true;
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
                g79 g79Var = this.l;
                if (g79Var != null) {
                    int i2 = al0Var.e;
                    boolean z = this.m;
                    List[] listArr = g79Var.b;
                    int i3 = g79Var.c;
                    List list2 = g79Var.a;
                    if (i3 < list2.size()) {
                        if (g79Var.f.h) {
                            r86.c("Should not execute nested prefetch on canceled request");
                        }
                        Trace.beginSection("compose:lazy:prefetch:update_nested_prefetch_count");
                        try {
                            int size = list2.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                ((uz6) list2.get(i4)).d = i2;
                            }
                            Trace.endSection();
                            Trace.beginSection("compose:lazy:prefetch:nested");
                            while (g79Var.c < list2.size()) {
                                try {
                                    if (listArr[g79Var.c] == null) {
                                        if (rrbVar.a() <= r13) {
                                            Trace.endSection();
                                            return true;
                                        }
                                        int i5 = g79Var.c;
                                        uz6 uz6Var = (uz6) list2.get(i5);
                                        Function1 function1 = uz6Var.a;
                                        sz6 sz6Var = new sz6(uz6Var, uz6Var.d);
                                        function1.invoke(sz6Var);
                                        ArrayList arrayList = sz6Var.b;
                                        uz6Var.f = arrayList.size();
                                        listArr[i5] = arrayList;
                                    }
                                    List list3 = listArr[g79Var.c];
                                    list3.getClass();
                                    while (g79Var.d < list3.size()) {
                                        h79 h79Var = (h79) list3.get(g79Var.d);
                                        if (z) {
                                            h79 h79Var2 = h79Var != null ? h79Var : null;
                                            if (h79Var2 != null) {
                                                r12 = 1;
                                                h79Var2.m = true;
                                            } else {
                                                r12 = 1;
                                            }
                                        } else {
                                            r12 = 1;
                                        }
                                        g79Var.e = r12;
                                        if (h79Var.c(rrbVar)) {
                                            Trace.endSection();
                                            return r12;
                                        }
                                        g79Var.d += r12;
                                    }
                                    g79Var.d = 0;
                                    g79Var.c++;
                                } catch (Throwable th4) {
                                    Trace.endSection();
                                    throw th4;
                                }
                            }
                            Trace.endSection();
                        } catch (Throwable th5) {
                            Trace.endSection();
                            throw th5;
                        }
                    }
                }
                g79 g79Var2 = this.l;
                if (g79Var2 != null && g79Var2.e) {
                    h();
                    Trace.setCounter("compose:lazy:prefetch:execute:item", j);
                    g79 g79Var3 = this.l;
                    if (g79Var3 != null) {
                        g79Var3.e = false;
                    }
                }
                bd3 bd3Var = this.d;
                if (!this.g && bd3Var != null) {
                    if (!g(this.n, al0Var.d)) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:measure");
                    try {
                        long j2 = bd3Var.a;
                        if (this.h) {
                            r86.a("Callers should check whether the request is still valid before calling performMeasure()");
                        }
                        if (this.g) {
                            r86.a("Request was already measured!");
                        }
                        this.g = true;
                        pqb pqbVar2 = this.e;
                        if (pqbVar2 == null) {
                            throw qq6.k("performComposition() must be called before performMeasure()");
                        }
                        int iB = pqbVar2.b();
                        for (int i6 = 0; i6 < iB; i6++) {
                            pqbVar2.e(i6, j2);
                        }
                        Trace.endSection();
                        h();
                        al0Var.d = al0.a(this.o, al0Var.d);
                        Function1 function2 = this.c;
                        if (function2 != null) {
                            function2.invoke(this);
                        }
                    } catch (Throwable th6) {
                        Trace.endSection();
                        throw th6;
                    }
                }
                g79 g79Var4 = this.l;
                if (this.g && this.k && g79Var4 != null) {
                    List list4 = g79Var4.a;
                    int size2 = list4.size();
                    int iMin = Integer.MAX_VALUE;
                    for (int i7 = 0; i7 < size2; i7++) {
                        iMin = Math.min(iMin, ((uz6) list4.get(i7)).e);
                    }
                    if (iMin == Integer.MAX_VALUE) {
                        iMin = 0;
                    }
                    int i8 = al0Var.e;
                    al0Var.e = i8 == -1 ? iMin : ((i8 * 3) + iMin) / 4;
                    int size3 = list4.size();
                    int iMin2 = Integer.MAX_VALUE;
                    for (int i9 = 0; i9 < size3; i9++) {
                        iMin2 = Math.min(iMin2, ((uz6) list4.get(i9)).f);
                    }
                    if (iMin2 == Integer.MAX_VALUE) {
                        iMin2 = 0;
                    }
                    if (iMin2 < iMin) {
                        al0Var.d = 0L;
                    }
                }
                return false;
            }
        }
        b();
        return false;
    }

    public final boolean e() {
        yw6 yw6Var;
        return this.i || ((yw6Var = this.f) != null && yw6Var.c());
    }

    public final void f(Object obj, Object obj2, al0 al0Var) {
        yw6 yw6Var;
        yw6 yw6Var2 = this.f;
        int i = 0;
        if (yw6Var2 == null) {
            m30 m30Var = this.r;
            bb5 bb5VarA = ((hz6) m30Var.c).a(this.a, obj, obj2);
            zw6 zw6VarA = ((rqb) m30Var.d).a();
            if (zw6VarA.a.I()) {
                zw6VarA.l(obj, bb5VarA, true);
                yw6Var = new yw6(zw6VarA, obj, 1);
            } else {
                yw6Var = new yw6(zw6VarA, obj, i);
            }
            yw6Var2 = yw6Var;
            this.f = yw6Var2;
            this.j = obj;
        }
        this.q = false;
        while (!yw6Var2.c() && !this.q) {
            q00 q00Var = new q00(14, this, al0Var);
            switch (yw6Var2.a) {
                case 0:
                    break;
                default:
                    rw6 rw6VarB = yw6Var2.b();
                    qv8 qv8Var = rw6VarB != null ? rw6VarB.f : null;
                    if (qv8Var == null || qv8Var.c()) {
                        break;
                    } else {
                        abb abbVarP = xze.p();
                        Function1 function1E = abbVarP != null ? abbVarP.e() : null;
                        abb abbVarT = xze.t(abbVarP);
                        try {
                            qv8Var.e(q00Var);
                            xze.v(abbVarP, abbVarT, function1E);
                            break;
                        } catch (Throwable th) {
                            try {
                                rw6VarB.getClass();
                                throw th;
                            } catch (Throwable th2) {
                                xze.v(abbVarP, abbVarT, function1E);
                                throw th2;
                            }
                        }
                    }
                    break;
            }
        }
        h();
        boolean z = this.q;
        long j = this.o;
        if (z) {
            al0Var.b = al0.a(j, al0Var.b);
        } else {
            al0Var.a = al0.a(j, al0Var.a);
        }
    }

    public final boolean g(long j, long j2) {
        if (this.m) {
            j2 = 0;
        }
        return j > j2;
    }

    public final void h() {
        long j;
        long jA = z08.a();
        long j2 = this.p;
        int i = z08.b;
        long jI = 0;
        if (((j2 - 1) | 1) == Long.MAX_VALUE) {
            if (jA == j2) {
                uue uueVar = ye4.b;
            } else {
                jI = ye4.j(j2 < 0 ? ye4.d : ye4.c);
            }
        } else if ((1 | (jA - 1)) == Long.MAX_VALUE) {
            jI = jA < 0 ? ye4.d : ye4.c;
        } else {
            long j3 = jA - j2;
            long j4 = (j3 ^ jA) & (~(j3 ^ j2));
            df4 df4Var = df4.NANOSECONDS;
            if (j4 < 0) {
                df4 df4Var2 = df4.MILLISECONDS;
                if (df4Var.compareTo(df4Var2) < 0) {
                    long j5 = (jA / 1000000) - (j2 / 1000000);
                    long j6 = (jA % 1000000) - (j2 % 1000000);
                    uue uueVar2 = ye4.b;
                    jI = ye4.g(uof.i(j5, df4Var2), uof.i(j6, df4Var));
                } else {
                    jI = ye4.j(j3 < 0 ? ye4.d : ye4.c);
                }
            } else {
                jI = uof.i(j3, df4Var);
            }
        }
        long j7 = jI >> 1;
        uue uueVar3 = ye4.b;
        if ((1 & ((int) jI)) == 0) {
            j = j7;
        } else if (j7 > 9223372036854L) {
            j = Long.MAX_VALUE;
        } else {
            j = j7 < -9223372036854L ? Long.MIN_VALUE : j7 * 1000000;
        }
        this.o = j;
        long j8 = this.n - j;
        this.n = j8;
        this.p = jA;
        Trace.setCounter("compose:lazy:prefetch:available_time_nanos", j8);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HandleAndRequestImpl { index = ");
        sb.append(this.a);
        sb.append(", constraints = ");
        sb.append(this.d);
        sb.append(", isComposed = ");
        sb.append(e());
        sb.append(", isMeasured = ");
        sb.append(this.g);
        sb.append(", isCanceled = ");
        return hh3.m(sb, this.h, " }");
    }
}
