package defpackage;

import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hbb {
    public static final gbb a;
    public static final yaa b = new yaa(9);
    public static final Object c = new Object();
    public static ebb d;
    public static long e;
    public static final zh1 f;
    public static final jn g;
    public static List h;
    public static List i;
    public static final kg5 j;
    public static final g90 k;

    static {
        char c2 = 0;
        a = new gbb(c2);
        ebb ebbVar = ebb.e;
        d = ebbVar;
        e = 2L;
        zh1 zh1Var = new zh1();
        int i2 = 16;
        zh1Var.c = new long[16];
        zh1Var.d = new int[16];
        int[] iArr = new int[16];
        int i3 = 0;
        while (i3 < 16) {
            int i4 = i3 + 1;
            iArr[i3] = i4;
            i3 = i4;
        }
        zh1Var.e = iArr;
        f = zh1Var;
        jn jnVar = new jn(c2, i2);
        jnVar.c = new int[16];
        jnVar.d = new gwc[16];
        g = jnVar;
        bn4 bn4Var = bn4.a;
        h = bn4Var;
        i = bn4Var;
        long j2 = e;
        e = 1 + j2;
        kg5 kg5Var = new kg5(j2, ebbVar, null, new bg3(29));
        d = d.i(kg5Var.b);
        j = kg5Var;
        k = new g90(0);
    }

    public static final ebb a(ebb ebbVar, long j2, long j3) {
        while (rg6.f(j2, j3) < 0) {
            ebbVar = ebbVar.i(j2);
            j2++;
        }
        return ebbVar;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0090 A[LOOP:1: B:30:0x0056->B:43:0x0090, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x0093 A[EDGE_INSN: B:58:0x0093->B:44:0x0093 BREAK  A[LOOP:1: B:30:0x0056->B:43:0x0090], SYNTHETIC] */
    public static final Object b(Function1 function1) {
        r68 r68Var;
        Object objU;
        kg5 kg5Var = j;
        synchronized (c) {
            try {
                r68Var = kg5Var.h;
                if (r68Var != null) {
                    k.addAndGet(1);
                }
                objU = u(kg5Var, function1);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (r68Var != null) {
            try {
                List list = h;
                uaa uaaVar = new uaa(r68Var);
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((bb5) list.get(i2)).invoke(uaaVar, kg5Var);
                }
                k.addAndGet(-1);
            } catch (Throwable th2) {
                k.addAndGet(-1);
                throw th2;
            }
        }
        synchronized (c) {
            d();
            if (r68Var != null) {
                Object[] objArr = r68Var.b;
                long[] jArr = r68Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j2 = jArr[i3];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((255 & j2) < 128) {
                                    p((olb) objArr[(i3 << 3) + i5]);
                                }
                                j2 >>= 8;
                            }
                            if (i4 != 8) {
                                break;
                            }
                            if (i3 != length) {
                                break;
                            }
                            i3++;
                        }
                    }
                }
            }
        }
        return objU;
    }

    public static final void c() {
        b(a);
    }

    public static final void d() {
        jn jnVar = g;
        int i2 = jnVar.b;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            gwc gwcVar = ((gwc[]) jnVar.d)[i3];
            Object obj = gwcVar != null ? gwcVar.get() : null;
            if (obj != null && o((olb) obj)) {
                if (i4 != i3) {
                    ((gwc[]) jnVar.d)[i4] = gwcVar;
                    int[] iArr = (int[]) jnVar.c;
                    iArr[i4] = iArr[i3];
                }
                i4++;
            }
            i3++;
        }
        for (int i5 = i4; i5 < i2; i5++) {
            ((gwc[]) jnVar.d)[i5] = null;
            ((int[]) jnVar.c)[i5] = 0;
        }
        if (i4 != i2) {
            jnVar.b = i4;
        }
    }

    public static final abb e(abb abbVar, Function1 function1, boolean z) {
        boolean z2 = abbVar instanceof w68;
        if (z2 || abbVar == null) {
            return new pdc(z2 ? (w68) abbVar : null, function1, null, false, z);
        }
        return new qdc(abbVar, function1, false, z);
    }

    public static final rlb f(rlb rlbVar) {
        rlb rlbVarR;
        abb abbVarH = h();
        rlb rlbVarR2 = r(rlbVar, abbVarH.g(), abbVarH.d());
        if (rlbVarR2 != null) {
            return rlbVarR2;
        }
        synchronized (c) {
            abb abbVarH2 = h();
            rlbVarR = r(rlbVar, abbVarH2.g(), abbVarH2.d());
        }
        if (rlbVarR != null) {
            return rlbVarR;
        }
        q();
        throw null;
    }

    public static final rlb g(rlb rlbVar, abb abbVar) {
        rlb rlbVarR;
        rlb rlbVarR2 = r(rlbVar, abbVar.g(), abbVar.d());
        if (rlbVarR2 != null) {
            return rlbVarR2;
        }
        synchronized (c) {
            rlbVarR = r(rlbVar, abbVar.g(), abbVar.d());
        }
        if (rlbVarR != null) {
            return rlbVarR;
        }
        q();
        throw null;
    }

    public static final abb h() {
        abb abbVar = (abb) b.get();
        return abbVar == null ? j : abbVar;
    }

    public static final Function1 i(Function1 function1, Function1 function2, boolean z) {
        if (!z) {
            function2 = null;
        }
        if (function1 == null || function2 == null || function1 == function2) {
            return function1 == null ? function2 : function1;
        }
        return new fbb(function1, function2, 0);
    }

    public static final Function1 j(Function1 function1, Function1 function2) {
        if (function1 == null || function2 == null || function1 == function2) {
            return function1 == null ? function2 : function1;
        }
        return new fbb(function1, function2, 1);
    }

    public static final rlb k(rlb rlbVar, olb olbVar) {
        long j2 = e;
        zh1 zh1Var = f;
        if (zh1Var.a > 0) {
            j2 = ((long[]) zh1Var.c)[0];
        }
        long j3 = j2 - 1;
        rlb rlbVar2 = null;
        rlb rlbVar3 = null;
        for (rlb rlbVarC = olbVar.c(); rlbVarC != null; rlbVarC = rlbVarC.b) {
            long j4 = rlbVarC.a;
            if (j4 != 0) {
                if (j4 != 0 && rg6.f(j4, j3) <= 0 && !ebb.e.f(j4)) {
                    if (rlbVar3 != null) {
                        if (rg6.f(rlbVarC.a, rlbVar3.a) >= 0) {
                            rlbVar2 = rlbVar3;
                            break;
                        }
                        break;
                    }
                    rlbVar3 = rlbVarC;
                }
            }
            rlbVar2 = rlbVarC;
            break;
        }
        if (rlbVar2 != null) {
            rlbVar2.a = Long.MAX_VALUE;
            return rlbVar2;
        }
        rlb rlbVarB = rlbVar.b(Long.MAX_VALUE);
        rlbVarB.b = olbVar.c();
        olbVar.l(rlbVarB);
        return rlbVarB;
    }

    public static final void l(abb abbVar, olb olbVar) {
        abbVar.t(abbVar.h() + 1);
        Function1 function1I = abbVar.i();
        if (function1I != null) {
            function1I.invoke(olbVar);
        }
    }

    public static final HashMap m(long j2, w68 w68Var, ebb ebbVar) {
        long[] jArr;
        ebb ebbVar2;
        long[] jArr2;
        int i2;
        int i3;
        rlb rlbVarR;
        r68 r68VarX = w68Var.x();
        if (r68VarX != null) {
            long jG = w68Var.g();
            ebb ebbVarH = w68Var.d().i(jG).h(w68Var.j);
            Object[] objArr = r68VarX.b;
            long[] jArr3 = r68VarX.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i4 = 0;
                HashMap map = null;
                while (true) {
                    long j3 = jArr3[i4];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((j3 & 255) < 128) {
                                olb olbVar = (olb) objArr[(i4 << 3) + i7];
                                rlb rlbVarC = olbVar.c();
                                jArr2 = jArr3;
                                i2 = i5;
                                i3 = i7;
                                rlb rlbVarR2 = r(rlbVarC, j2, ebbVar);
                                if (rlbVarR2 != null && (rlbVarR = r(rlbVarC, jG, ebbVarH)) != null && !rlbVarR2.equals(rlbVarR)) {
                                    rlb rlbVarR3 = r(rlbVarC, jG, w68Var.d());
                                    if (rlbVarR3 == null) {
                                        q();
                                        throw null;
                                    }
                                    rlb rlbVarF = olbVar.f(rlbVarR, rlbVarR2, rlbVarR3);
                                    if (rlbVarF == null) {
                                        return null;
                                    }
                                    if (map == null) {
                                        map = new HashMap();
                                    }
                                    map.put(rlbVarR2, rlbVarF);
                                    map = map;
                                }
                            } else {
                                jArr2 = jArr3;
                                i2 = i5;
                                i3 = i7;
                            }
                            j3 >>= i2;
                            i7 = i3 + 1;
                            i5 = i2;
                            jArr3 = jArr2;
                            ebbVarH = ebbVarH;
                        }
                        jArr = jArr3;
                        ebbVar2 = ebbVarH;
                        if (i6 != i5) {
                            return map;
                        }
                    } else {
                        jArr = jArr3;
                        ebbVar2 = ebbVarH;
                    }
                    if (i4 == length) {
                        return map;
                    }
                    i4++;
                    jArr3 = jArr;
                    ebbVarH = ebbVar2;
                }
            }
        }
        return null;
    }

    public static final rlb n(rlb rlbVar, plb plbVar, abb abbVar, rlb rlbVar2) {
        rlb rlbVarK;
        if (abbVar.f()) {
            abbVar.n(plbVar);
        }
        long jG = abbVar.g();
        if (rlbVar2.a == jG) {
            return rlbVar2;
        }
        synchronized (c) {
            rlbVarK = k(rlbVar, plbVar);
        }
        rlbVarK.a = jG;
        if (rlbVar2.a != 1) {
            abbVar.n(plbVar);
        }
        return rlbVarK;
    }

    public static final boolean o(olb olbVar) {
        rlb rlbVar;
        long j2 = e;
        zh1 zh1Var = f;
        if (zh1Var.a > 0) {
            j2 = ((long[]) zh1Var.c)[0];
        }
        rlb rlbVar2 = null;
        rlb rlbVarC = null;
        int i2 = 0;
        for (rlb rlbVarC2 = olbVar.c(); rlbVarC2 != null; rlbVarC2 = rlbVarC2.b) {
            long j3 = rlbVarC2.a;
            if (j3 != 0) {
                if (rg6.f(j3, j2) >= 0) {
                    i2++;
                } else if (rlbVar2 == null) {
                    i2++;
                    rlbVar2 = rlbVarC2;
                } else {
                    if (rg6.f(rlbVarC2.a, rlbVar2.a) < 0) {
                        rlbVar = rlbVar2;
                        rlbVar2 = rlbVarC2;
                    } else {
                        rlbVar = rlbVarC2;
                    }
                    if (rlbVarC == null) {
                        rlbVarC = olbVar.c();
                        rlb rlbVar3 = rlbVarC;
                        while (true) {
                            if (rlbVarC == null) {
                                rlbVarC = rlbVar3;
                                break;
                            }
                            if (rg6.f(rlbVarC.a, j2) >= 0) {
                                break;
                            }
                            if (rg6.f(rlbVar3.a, rlbVarC.a) < 0) {
                                rlbVar3 = rlbVarC;
                            }
                            rlbVarC = rlbVarC.b;
                        }
                    }
                    rlbVar2.a = 0L;
                    rlbVar2.a(rlbVarC);
                    rlbVar2 = rlbVar;
                }
            }
        }
        return i2 > 1;
    }

    public static final void p(olb olbVar) {
        if (o(olbVar)) {
            jn jnVar = g;
            int i2 = jnVar.b;
            int iIdentityHashCode = System.identityHashCode(olbVar);
            int i3 = -1;
            if (i2 > 0) {
                int i4 = jnVar.b - 1;
                int i5 = 0;
                while (true) {
                    if (i5 > i4) {
                        i3 = -(i5 + 1);
                        break;
                    }
                    int i6 = (i5 + i4) >>> 1;
                    int i7 = ((int[]) jnVar.c)[i6];
                    if (i7 < iIdentityHashCode) {
                        i5 = i6 + 1;
                    } else if (i7 > iIdentityHashCode) {
                        i4 = i6 - 1;
                    } else {
                        gwc gwcVar = ((gwc[]) jnVar.d)[i6];
                        if (olbVar == (gwcVar != null ? gwcVar.get() : null)) {
                            i3 = i6;
                            break;
                        }
                        int i8 = i6 - 1;
                        while (true) {
                            if (-1 >= i8 || ((int[]) jnVar.c)[i8] != iIdentityHashCode) {
                                i6++;
                                int i9 = jnVar.b;
                                while (true) {
                                    if (i6 >= i9) {
                                        i3 = -(jnVar.b + 1);
                                        break;
                                    }
                                    if (((int[]) jnVar.c)[i6] != iIdentityHashCode) {
                                        i3 = -(i6 + 1);
                                        break;
                                    }
                                    gwc gwcVar2 = ((gwc[]) jnVar.d)[i6];
                                    if ((gwcVar2 != null ? gwcVar2.get() : null) == olbVar) {
                                        i3 = i6;
                                        break;
                                    }
                                    i6++;
                                }
                            } else {
                                gwc gwcVar3 = ((gwc[]) jnVar.d)[i8];
                                if ((gwcVar3 != null ? gwcVar3.get() : null) == olbVar) {
                                    i3 = i8;
                                    break;
                                }
                                i8--;
                            }
                        }
                    }
                }
                if (i3 >= 0) {
                    return;
                }
            }
            int i10 = -(i3 + 1);
            gwc[] gwcVarArr = (gwc[]) jnVar.d;
            int length = gwcVarArr.length;
            if (i2 == length) {
                int i11 = length * 2;
                gwc[] gwcVarArr2 = new gwc[i11];
                int[] iArr = new int[i11];
                int i12 = i10 + 1;
                System.arraycopy(gwcVarArr, i10, gwcVarArr2, i12, i2 - i10);
                System.arraycopy((gwc[]) jnVar.d, 0, gwcVarArr2, 0, i10);
                x40.l(i12, i10, i2, (int[]) jnVar.c, iArr);
                x40.o(0, i10, 6, (int[]) jnVar.c, iArr);
                jnVar.d = gwcVarArr2;
                jnVar.c = iArr;
            } else {
                int i13 = i10 + 1;
                System.arraycopy(gwcVarArr, i10, gwcVarArr, i13, i2 - i10);
                int[] iArr2 = (int[]) jnVar.c;
                x40.l(i13, i10, i2, iArr2, iArr2);
            }
            ((gwc[]) jnVar.d)[i10] = new gwc(olbVar);
            ((int[]) jnVar.c)[i10] = iIdentityHashCode;
            jnVar.b++;
        }
    }

    public static final void q() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final rlb r(rlb rlbVar, long j2, ebb ebbVar) {
        rlb rlbVar2 = null;
        while (rlbVar != null) {
            long j3 = rlbVar.a;
            if (j3 != 0 && rg6.f(j3, j2) <= 0 && !ebbVar.f(j3) && (rlbVar2 == null || rg6.f(rlbVar2.a, rlbVar.a) < 0)) {
                rlbVar2 = rlbVar;
            }
            rlbVar = rlbVar.b;
        }
        if (rlbVar2 != null) {
            return rlbVar2;
        }
        return null;
    }

    public static final rlb s(rlb rlbVar, olb olbVar) {
        rlb rlbVarR;
        abb abbVarH = h();
        Function1 function1E = abbVarH.e();
        if (function1E != null) {
            function1E.invoke(olbVar);
        }
        rlb rlbVarR2 = r(rlbVar, abbVarH.g(), abbVarH.d());
        if (rlbVarR2 != null) {
            return rlbVarR2;
        }
        synchronized (c) {
            abb abbVarH2 = h();
            rlb rlbVarC = olbVar.c();
            rlbVarC.getClass();
            rlbVarR = r(rlbVarC, abbVarH2.g(), abbVarH2.d());
            if (rlbVarR == null) {
                q();
                throw null;
            }
        }
        return rlbVarR;
    }

    public static final void t(int i2) {
        zh1 zh1Var = f;
        int i3 = ((int[]) zh1Var.e)[i2];
        zh1Var.j(i3, zh1Var.a - 1);
        zh1Var.a--;
        long[] jArr = (long[]) zh1Var.c;
        long j2 = jArr[i3];
        int i4 = i3;
        while (i4 > 0) {
            int i5 = ((i4 + 1) >> 1) - 1;
            if (rg6.f(jArr[i5], j2) <= 0) {
                break;
            }
            zh1Var.j(i5, i4);
            i4 = i5;
        }
        long[] jArr2 = (long[]) zh1Var.c;
        int i6 = zh1Var.a >> 1;
        while (i3 < i6) {
            int i7 = (i3 + 1) << 1;
            int i8 = i7 - 1;
            if (i7 < zh1Var.a && rg6.f(jArr2[i7], jArr2[i8]) < 0) {
                if (rg6.f(jArr2[i7], jArr2[i3]) >= 0) {
                    break;
                }
                zh1Var.j(i7, i3);
                i3 = i7;
            } else {
                if (rg6.f(jArr2[i8], jArr2[i3]) >= 0) {
                    break;
                }
                zh1Var.j(i8, i3);
                i3 = i8;
            }
        }
        ((int[]) zh1Var.e)[i2] = zh1Var.b;
        zh1Var.b = i2;
    }

    public static final Object u(kg5 kg5Var, Function1 function1) {
        long j2 = kg5Var.b;
        Object objInvoke = function1.invoke(d.c(j2));
        long j3 = e;
        e = 1 + j3;
        ebb ebbVarC = d.c(j2);
        d = ebbVarC;
        kg5Var.b = j3;
        kg5Var.a = ebbVarC;
        kg5Var.g = 0;
        kg5Var.h = null;
        kg5Var.o();
        d = d.i(j3);
        return objInvoke;
    }

    public static final void v(abb abbVar) {
        long j2;
        if (d.f(abbVar.g())) {
            return;
        }
        StringBuilder sb = new StringBuilder("Snapshot is not open: snapshotId=");
        sb.append(abbVar.g());
        sb.append(", disposed=");
        sb.append(abbVar.c);
        sb.append(", applied=");
        w68 w68Var = abbVar instanceof w68 ? (w68) abbVar : null;
        sb.append(w68Var != null ? Boolean.valueOf(w68Var.m) : "read-only");
        sb.append(", lowestPin=");
        synchronized (c) {
            zh1 zh1Var = f;
            j2 = zh1Var.a > 0 ? ((long[]) zh1Var.c)[0] : -1L;
        }
        sb.append(j2);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final rlb w(rlb rlbVar, olb olbVar, abb abbVar) {
        rlb rlbVarR;
        if (abbVar.f()) {
            abbVar.n(olbVar);
        }
        long jG = abbVar.g();
        rlb rlbVarR2 = r(rlbVar, jG, abbVar.d());
        if (rlbVarR2 == null) {
            q();
            throw null;
        }
        if (rlbVarR2.a == abbVar.g()) {
            return rlbVarR2;
        }
        synchronized (c) {
            rlbVarR = r(olbVar.c(), jG, abbVar.d());
            if (rlbVarR == null) {
                q();
                throw null;
            }
            if (rlbVarR.a != jG) {
                rlb rlbVarK = k(rlbVarR, olbVar);
                rlbVarK.a(rlbVarR);
                rlbVarK.a = abbVar.g();
                rlbVarR = rlbVarK;
            }
        }
        if (rlbVarR2.a != 1) {
            abbVar.n(olbVar);
        }
        return rlbVarR;
    }
}
