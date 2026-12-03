package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c34 extends plb implements ykb {
    public final ma5 b;
    public final ubb c;
    public b34 d = new b34(hbb.h().g());

    public c34(ma5 ma5Var, ubb ubbVar) {
        this.b = ma5Var;
        this.c = ubbVar;
    }

    @Override // defpackage.olb
    public final rlb c() {
        return this.d;
    }

    @Override // defpackage.ykb
    public final Object getValue() {
        Function1 function1E = hbb.h().e();
        if (function1E != null) {
            function1E.invoke(this);
        }
        abb abbVarH = hbb.h();
        return k((b34) hbb.g(this.d, abbVarH), abbVarH, true, this.b).f;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x009c A[EDGE_INSN: B:101:0x009c->B:31:0x009c BREAK  A[LOOP:1: B:16:0x0049->B:30:0x0099], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0099 A[Catch: all -> 0x0038, LOOP:1: B:16:0x0049->B:30:0x0099, LOOP_END, TryCatch #3 {all -> 0x0038, blocks: (B:8:0x0023, B:10:0x002f, B:13:0x003b, B:16:0x0049, B:18:0x0059, B:20:0x0065, B:22:0x006f, B:24:0x0087, B:26:0x008d, B:30:0x0099, B:31:0x009c), top: B:96:0x0023 }] */
    public final b34 k(b34 b34Var, abb abbVar, boolean z, ma5 ma5Var) {
        b34 b34Var2;
        ubb ubbVar;
        int i;
        if (b34Var.c(this, abbVar)) {
            if (z) {
                d78 d78VarA = vbb.a();
                Object[] objArr = d78VarA.a;
                int i2 = d78VarA.c;
                for (int i3 = 0; i3 < i2; i3++) {
                    ((pc5) objArr[i3]).b();
                }
                try {
                    c68 c68Var = b34Var.e;
                    yaa yaaVar = vbb.a;
                    ua6 ua6Var = (ua6) yaaVar.get();
                    if (ua6Var == null) {
                        ua6Var = new ua6();
                        yaaVar.G(ua6Var);
                    }
                    int i4 = ua6Var.a;
                    Object[] objArr2 = c68Var.b;
                    int[] iArr = c68Var.c;
                    long[] jArr = c68Var.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i5 = 0;
                        while (true) {
                            long j = jArr[i5];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i5 != length) {
                                    break;
                                    break;
                                }
                                i5++;
                            } else {
                                int i6 = 8;
                                int i7 = 8 - ((~(i5 - length)) >>> 31);
                                int i8 = 0;
                                while (i8 < i7) {
                                    if ((j & 255) < 128) {
                                        int i9 = (i5 << 3) + i8;
                                        olb olbVar = (olb) objArr2[i9];
                                        i = i6;
                                        ua6Var.a = i4 + iArr[i9];
                                        Function1 function1E = abbVar.e();
                                        if (function1E != null) {
                                            function1E.invoke(olbVar);
                                        }
                                    } else {
                                        i = i6;
                                    }
                                    j >>= i;
                                    i8++;
                                    i6 = i;
                                }
                                if (i7 != i6) {
                                    break;
                                }
                                if (i5 != length) {
                                    break;
                                }
                                i5++;
                            }
                        }
                    }
                    ua6Var.a = i4;
                } finally {
                    Object[] objArr3 = d78VarA.a;
                    int i10 = d78VarA.c;
                    for (int i11 = 0; i11 < i10; i11++) {
                        ((pc5) objArr3[i11]).a();
                    }
                }
            }
            return b34Var;
        }
        c68 c68Var2 = new c68();
        yaa yaaVar2 = vbb.a;
        ua6 ua6Var2 = (ua6) yaaVar2.get();
        if (ua6Var2 == null) {
            ua6Var2 = new ua6();
            yaaVar2.G(ua6Var2);
        }
        int i12 = ua6Var2.a;
        d78 d78VarA2 = vbb.a();
        Object[] objArr4 = d78VarA2.a;
        int i13 = d78VarA2.c;
        for (int i14 = 0; i14 < i13; i14++) {
            ((pc5) objArr4[i14]).b();
        }
        try {
            ua6Var2.a = i12 + 1;
            Object objU = xze.u(new uh(this, ua6Var2, c68Var2, i12, 3), ma5Var);
            ua6Var2.a = i12;
            Object[] objArr5 = d78VarA2.a;
            int i15 = d78VarA2.c;
            for (int i16 = 0; i16 < i15; i16++) {
                ((pc5) objArr5[i16]).a();
            }
            Object obj = hbb.c;
            synchronized (obj) {
                try {
                    abb abbVarH = hbb.h();
                    Object obj2 = b34Var.f;
                    if (obj2 == b34.h || (ubbVar = this.c) == null || !ubbVar.e(objU, obj2)) {
                        b34 b34Var3 = this.d;
                        synchronized (obj) {
                            rlb rlbVarK = hbb.k(b34Var3, this);
                            rlbVarK.a(b34Var3);
                            rlbVarK.a = abbVarH.g();
                            b34Var2 = (b34) rlbVarK;
                            b34Var2.e = c68Var2;
                            b34Var2.g = b34Var2.d(this, abbVarH);
                            b34Var2.f = objU;
                        }
                        return b34Var2;
                    }
                    b34Var.e = c68Var2;
                    b34Var.g = b34Var.d(this, abbVarH);
                    b34Var2 = b34Var;
                } catch (Throwable th) {
                    throw th;
                }
            }
            ua6 ua6Var3 = (ua6) vbb.a.get();
            if (ua6Var3 == null || ua6Var3.a != 0) {
                return b34Var2;
            }
            hbb.h().m();
            synchronized (obj) {
                abb abbVarH2 = hbb.h();
                b34Var2.c = abbVarH2.g();
                b34Var2.d = abbVarH2.h();
                return b34Var2;
            }
        } catch (Throwable th2) {
            Object[] objArr6 = d78VarA2.a;
            int i17 = d78VarA2.c;
            for (int i18 = 0; i18 < i17; i18++) {
                ((pc5) objArr6[i18]).a();
            }
            throw th2;
        }
    }

    @Override // defpackage.olb
    public final void l(rlb rlbVar) {
        this.d = (b34) rlbVar;
    }

    public final b34 m() {
        abb abbVarH = hbb.h();
        return k((b34) hbb.g(this.d, abbVarH), abbVarH, false, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        b34 b34Var = (b34) hbb.f(this.d);
        sb.append(b34Var.c(this, hbb.h()) ? String.valueOf(b34Var.f) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}
