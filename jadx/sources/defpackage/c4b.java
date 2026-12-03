package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public class c4b extends i4 implements v68, u25, pb5 {
    public Object[] X;
    public long Y;
    public long Z;
    public final int e;
    public final int f;
    public final d21 g;
    public int y1;
    public int z1;

    public c4b(int i, int i2, d21 d21Var) {
        this.e = i;
        this.f = i2;
        this.g = d21Var;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007f A[Catch: all -> 0x0036, TRY_ENTER, TryCatch #0 {all -> 0x0036, blocks: (B:15:0x002f, B:32:0x0075, B:35:0x007f, B:39:0x0092, B:42:0x0099, B:43:0x009d, B:44:0x009e, B:22:0x0047), top: B:51:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0092 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:15:0x002f, B:32:0x0075, B:35:0x007f, B:39:0x0092, B:42:0x0099, B:43:0x009d, B:44:0x009e, B:22:0x0047), top: B:51:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v4, types: [x25] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r4v1, types: [i4] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4, types: [c4b] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [x25] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v2, types: [j4] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [d4b] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [d4b] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00ac -> B:16:0x0032). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:35:0x007f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static void m(defpackage.c4b r8, defpackage.x25 r9, defpackage.jf3 r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof defpackage.b4b
            if (r0 == 0) goto L13
            r0 = r10
            b4b r0 = (defpackage.b4b) r0
            int r1 = r0.g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.g = r1
            goto L18
        L13:
            b4b r0 = new b4b
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.e
            int r1 = r0.g
            r2 = 3
            r3 = 2
            if (r1 == 0) goto L5a
            r8 = 1
            if (r1 == r8) goto L4b
            if (r1 == r3) goto L3f
            if (r1 != r2) goto L39
            dm6 r8 = r0.d
            d4b r9 = r0.c
            x25 r1 = r0.b
            c4b r4 = r0.a
            defpackage.mwc.g(r10)     // Catch: java.lang.Throwable -> L36
        L32:
            r10 = r1
            r1 = r8
            r8 = r4
            goto L72
        L36:
            r8 = move-exception
            goto Lb2
        L39:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r8)
            return
        L3f:
            dm6 r8 = r0.d
            d4b r9 = r0.c
            x25 r1 = r0.b
            c4b r4 = r0.a
            defpackage.mwc.g(r10)     // Catch: java.lang.Throwable -> L36
            goto L75
        L4b:
            d4b r9 = r0.c
            x25 r8 = r0.b
            c4b r1 = r0.a
            defpackage.mwc.g(r10)     // Catch: java.lang.Throwable -> L57
            r10 = r8
            r8 = r1
            goto L66
        L57:
            r8 = move-exception
            r4 = r1
            goto Lb2
        L5a:
            defpackage.mwc.g(r10)
            j4 r10 = r8.g()
            d4b r10 = (defpackage.d4b) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L66:
            lh3 r1 = r0.getContext()     // Catch: java.lang.Throwable -> Laf
            pt2 r4 = defpackage.pt2.f     // Catch: java.lang.Throwable -> Laf
            jh3 r1 = r1.get(r4)     // Catch: java.lang.Throwable -> Laf
            dm6 r1 = (defpackage.dm6) r1     // Catch: java.lang.Throwable -> Laf
        L72:
            r4 = r8
            r8 = r1
            r1 = r10
        L75:
            java.lang.Object r10 = r4.u(r9)     // Catch: java.lang.Throwable -> L36
            ee r5 = defpackage.hmf.a     // Catch: java.lang.Throwable -> L36
            zh3 r6 = defpackage.zh3.a
            if (r10 != r5) goto L90
            r0.a = r4     // Catch: java.lang.Throwable -> L36
            r0.b = r1     // Catch: java.lang.Throwable -> L36
            r0.c = r9     // Catch: java.lang.Throwable -> L36
            r0.d = r8     // Catch: java.lang.Throwable -> L36
            r0.g = r3     // Catch: java.lang.Throwable -> L36
            java.lang.Object r10 = r4.k(r9, r0)     // Catch: java.lang.Throwable -> L36
            if (r10 != r6) goto L75
            goto Lae
        L90:
            if (r8 == 0) goto L9e
            boolean r5 = r8.isActive()     // Catch: java.lang.Throwable -> L36
            if (r5 == 0) goto L99
            goto L9e
        L99:
            java.util.concurrent.CancellationException r8 = r8.getCancellationException()     // Catch: java.lang.Throwable -> L36
            throw r8     // Catch: java.lang.Throwable -> L36
        L9e:
            r0.a = r4     // Catch: java.lang.Throwable -> L36
            r0.b = r1     // Catch: java.lang.Throwable -> L36
            r0.c = r9     // Catch: java.lang.Throwable -> L36
            r0.d = r8     // Catch: java.lang.Throwable -> L36
            r0.g = r2     // Catch: java.lang.Throwable -> L36
            java.lang.Object r10 = r1.emit(r10, r0)     // Catch: java.lang.Throwable -> L36
            if (r10 != r6) goto L32
        Lae:
            return
        Laf:
            r10 = move-exception
            r4 = r8
            r8 = r10
        Lb2:
            r4.j(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c4b.m(c4b, x25, jf3):void");
    }

    @Override // defpackage.pb5
    public final u25 b(lh3 lh3Var, int i, d21 d21Var) {
        return hmf.e(this, lh3Var, i, d21Var);
    }

    @Override // defpackage.v68
    public final void c() throws Throwable {
        c4b c4bVar;
        synchronized (this) {
            try {
                c4bVar = this;
                try {
                    c4bVar.v(q() + ((long) this.y1), this.Z, q() + ((long) this.y1), q() + ((long) this.y1) + ((long) this.z1));
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                c4bVar = this;
            }
        }
    }

    @Override // defpackage.u25
    public final Object collect(x25 x25Var, jf3 jf3Var) throws Throwable {
        m(this, x25Var, jf3Var);
        return zh3.a;
    }

    @Override // defpackage.v68
    public final boolean d(Object obj) {
        int i;
        boolean z;
        jf3[] jf3VarArrP = he0.b;
        synchronized (this) {
            if (s(obj)) {
                jf3VarArrP = p(jf3VarArrP);
                z = true;
            } else {
                z = false;
            }
        }
        for (jf3 jf3Var : jf3VarArrP) {
            if (jf3Var != null) {
                jf3Var.resumeWith(iic.a);
            }
        }
        return z;
    }

    @Override // defpackage.v68, defpackage.x25
    public final Object emit(Object obj, jf3 jf3Var) {
        c4b c4bVar;
        Throwable th;
        jf3[] jf3VarArrP;
        a4b a4bVar;
        if (d(obj)) {
            return iic.a;
        }
        ji1 ji1Var = new ji1(1, kxe.j(jf3Var));
        ji1Var.u();
        jf3[] jf3VarArrP2 = he0.b;
        synchronized (this) {
            try {
                if (s(obj)) {
                    try {
                        ji1Var.resumeWith(iic.a);
                        jf3VarArrP = p(jf3VarArrP2);
                        a4bVar = null;
                        c4bVar = this;
                    } catch (Throwable th2) {
                        th = th2;
                        c4bVar = this;
                        throw th;
                    }
                } else {
                    try {
                        c4bVar = this;
                        try {
                            a4b a4bVar2 = new a4b(c4bVar, q() + ((long) (this.y1 + this.z1)), obj, ji1Var);
                            c4bVar.o(a4bVar2);
                            c4bVar.z1++;
                            if (c4bVar.f == 0) {
                                jf3VarArrP2 = c4bVar.p(jf3VarArrP2);
                            }
                            jf3VarArrP = jf3VarArrP2;
                            a4bVar = a4bVar2;
                        } catch (Throwable th3) {
                            th = th3;
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th4) {
                        c4bVar = this;
                        th = th4;
                        throw th;
                    }
                }
                if (a4bVar != null) {
                    ji1Var.x(new fi1(a4bVar, 2));
                }
                for (jf3 jf3Var2 : jf3VarArrP) {
                    if (jf3Var2 != null) {
                        jf3Var2.resumeWith(iic.a);
                    }
                }
                Object objS = ji1Var.s();
                zh3 zh3Var = zh3.a;
                if (objS != zh3Var) {
                    objS = iic.a;
                }
                return objS == zh3Var ? objS : iic.a;
            } catch (Throwable th5) {
                th = th5;
                c4bVar = this;
            }
        }
    }

    @Override // defpackage.i4
    public final j4 h() {
        d4b d4bVar = new d4b();
        d4bVar.a = -1L;
        return d4bVar;
    }

    @Override // defpackage.i4
    public final j4[] i() {
        return new d4b[2];
    }

    public final Object k(d4b d4bVar, b4b b4bVar) {
        ji1 ji1Var = new ji1(1, kxe.j(b4bVar));
        ji1Var.u();
        synchronized (this) {
            try {
                if (t(d4bVar) < 0) {
                    d4bVar.b = ji1Var;
                } else {
                    ji1Var.resumeWith(iic.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objS = ji1Var.s();
        return objS == zh3.a ? objS : iic.a;
    }

    public final void l() {
        if (this.f != 0 || this.z1 > 1) {
            Object[] objArr = this.X;
            objArr.getClass();
            while (this.z1 > 0) {
                long jQ = q();
                int i = this.y1;
                int i2 = this.z1;
                if (objArr[((int) ((jQ + ((long) (i + i2))) - 1)) & (objArr.length - 1)] != hmf.a) {
                    return;
                }
                this.z1 = i2 - 1;
                hmf.g(objArr, q() + ((long) (this.y1 + this.z1)), null);
            }
        }
    }

    public final void n() {
        j4[] j4VarArr;
        Object[] objArr = this.X;
        objArr.getClass();
        hmf.g(objArr, q(), null);
        this.y1--;
        long jQ = q() + 1;
        if (this.Y < jQ) {
            this.Y = jQ;
        }
        if (this.Z < jQ) {
            if (this.b != 0 && (j4VarArr = this.a) != null) {
                for (j4 j4Var : j4VarArr) {
                    if (j4Var != null) {
                        d4b d4bVar = (d4b) j4Var;
                        long j = d4bVar.a;
                        if (0 <= j && j < jQ) {
                            d4bVar.a = jQ;
                        }
                    }
                }
            }
            this.Z = jQ;
        }
    }

    public final void o(Object obj) {
        int i = this.y1 + this.z1;
        Object[] objArrR = this.X;
        if (objArrR == null) {
            objArrR = r(null, 0, 2);
        } else if (i >= objArrR.length) {
            objArrR = r(objArrR, i, objArrR.length * 2);
        }
        hmf.g(objArrR, q() + ((long) i), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [jf3[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final jf3[] p(jf3[] jf3VarArr) {
        j4[] j4VarArr;
        d4b d4bVar;
        ji1 ji1Var;
        int length = jf3VarArr.length;
        if (this.b != 0 && (j4VarArr = this.a) != null) {
            int length2 = j4VarArr.length;
            int i = 0;
            while (i < length2) {
                j4 j4Var = j4VarArr[i];
                if (j4Var == null || (ji1Var = (d4bVar = (d4b) j4Var).b) == null || t(d4bVar) < 0) {
                    jf3VarArr = jf3VarArr;
                } else {
                    if (length >= jf3VarArr.length) {
                        jf3VarArr = jf3VarArr;
                        jf3VarArr = jf3VarArr;
                        jf3VarArr = Arrays.copyOf((Object[]) jf3VarArr, Math.max(2, jf3VarArr.length * 2));
                    }
                    jf3VarArr = jf3VarArr;
                    jf3VarArr = jf3VarArr;
                    ((jf3[]) jf3VarArr)[length] = ji1Var;
                    d4bVar.b = null;
                    length++;
                }
                i++;
                jf3VarArr = jf3VarArr;
            }
            jf3VarArr = jf3VarArr;
        }
        return (jf3[]) jf3VarArr;
    }

    public final long q() {
        return Math.min(this.Z, this.Y);
    }

    public final Object[] r(Object[] objArr, int i, int i2) {
        if (i2 <= 0) {
            oq3.j("Buffer size overflow");
            return null;
        }
        Object[] objArr2 = new Object[i2];
        this.X = objArr2;
        if (objArr != null) {
            long jQ = q();
            for (int i3 = 0; i3 < i; i3++) {
                long j = ((long) i3) + jQ;
                hmf.g(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:27:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x0061  */
    public final boolean s(Object obj) {
        int i;
        long jQ;
        long j;
        int i2 = this.b;
        int i3 = this.e;
        if (i2 != 0) {
            int i4 = this.y1;
            int i5 = this.f;
            if (i4 < i5 || this.Z > this.Y) {
                o(obj);
                i = this.y1 + 1;
                this.y1 = i;
                if (i > i5) {
                    n();
                }
                jQ = q() + ((long) this.y1);
                j = this.Y;
                if (((int) (jQ - j)) > i3) {
                    v(1 + j, this.Z, q() + ((long) this.y1), q() + ((long) this.y1) + ((long) this.z1));
                }
            } else {
                int iOrdinal = this.g.ordinal();
                if (iOrdinal == 0) {
                    return false;
                }
                if (iOrdinal == 1) {
                    o(obj);
                    i = this.y1 + 1;
                    this.y1 = i;
                    if (i > i5) {
                        n();
                    }
                    jQ = q() + ((long) this.y1);
                    j = this.Y;
                    if (((int) (jQ - j)) > i3) {
                        v(1 + j, this.Z, q() + ((long) this.y1), q() + ((long) this.y1) + ((long) this.z1));
                    }
                } else if (iOrdinal != 2) {
                    x21.d();
                    return false;
                }
            }
        } else if (i3 != 0) {
            o(obj);
            int i6 = this.y1 + 1;
            this.y1 = i6;
            if (i6 > i3) {
                n();
            }
            this.Z = q() + ((long) this.y1);
            return true;
        }
        return true;
    }

    public final long t(d4b d4bVar) {
        long j = d4bVar.a;
        if (j >= q() + ((long) this.y1) && (this.f > 0 || j > q() || this.z1 == 0)) {
            return -1L;
        }
        return j;
    }

    public final Object u(d4b d4bVar) {
        Object obj;
        jf3[] jf3VarArrW = he0.b;
        synchronized (this) {
            try {
                long jT = t(d4bVar);
                if (jT < 0) {
                    obj = hmf.a;
                } else {
                    long j = d4bVar.a;
                    Object[] objArr = this.X;
                    objArr.getClass();
                    Object obj2 = objArr[((int) jT) & (objArr.length - 1)];
                    if (obj2 instanceof a4b) {
                        obj2 = ((a4b) obj2).c;
                    }
                    d4bVar.a = jT + 1;
                    Object obj3 = obj2;
                    jf3VarArrW = w(j);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (jf3 jf3Var : jf3VarArrW) {
            if (jf3Var != null) {
                jf3Var.resumeWith(iic.a);
            }
        }
        return obj;
    }

    public final void v(long j, long j2, long j3, long j4) {
        long jMin = Math.min(j2, j);
        for (long jQ = q(); jQ < jMin; jQ++) {
            Object[] objArr = this.X;
            objArr.getClass();
            hmf.g(objArr, jQ, null);
        }
        this.Y = j;
        this.Z = j2;
        this.y1 = (int) (j3 - jMin);
        this.z1 = (int) (j4 - j3);
    }

    public final jf3[] w(long j) {
        int i;
        long j2;
        long j3;
        jf3[] jf3VarArr;
        j4[] j4VarArr;
        long j4 = this.Z;
        jf3[] jf3VarArr2 = he0.b;
        if (j <= j4) {
            long jQ = q();
            long j5 = ((long) this.y1) + jQ;
            int i2 = this.f;
            if (i2 == 0 && this.z1 > 0) {
                j5++;
            }
            int i3 = 0;
            if (this.b != 0 && (j4VarArr = this.a) != null) {
                for (j4 j4Var : j4VarArr) {
                    if (j4Var != null) {
                        long j6 = ((d4b) j4Var).a;
                        if (0 <= j6 && j6 < j5) {
                            j5 = j6;
                        }
                    }
                }
            }
            if (j5 > this.Z) {
                long jQ2 = q() + ((long) this.y1);
                int i4 = this.b;
                int iMin = this.z1;
                if (i4 > 0) {
                    iMin = Math.min(iMin, i2 - ((int) (jQ2 - j5)));
                }
                long j7 = ((long) this.z1) + jQ2;
                ee eeVar = hmf.a;
                if (iMin > 0) {
                    jf3[] jf3VarArr3 = new jf3[iMin];
                    j3 = 1;
                    Object[] objArr = this.X;
                    objArr.getClass();
                    int i5 = i2;
                    long j8 = jQ2;
                    while (true) {
                        if (jQ2 >= j7) {
                            j2 = j5;
                            i = i5;
                            break;
                        }
                        j2 = j5;
                        Object obj = objArr[((int) jQ2) & (objArr.length - 1)];
                        if (obj != eeVar) {
                            obj.getClass();
                            a4b a4bVar = (a4b) obj;
                            int i6 = i3 + 1;
                            i = i5;
                            jf3VarArr3[i3] = a4bVar.d;
                            hmf.g(objArr, jQ2, eeVar);
                            hmf.g(objArr, j8, a4bVar.c);
                            j8++;
                            if (i6 >= iMin) {
                                break;
                            }
                            i3 = i6;
                        } else {
                            i = i5;
                        }
                        jQ2++;
                        j5 = j2;
                        i5 = i;
                    }
                    jQ2 = j8;
                    jf3VarArr = jf3VarArr3;
                } else {
                    i = i2;
                    j2 = j5;
                    j3 = 1;
                    jf3VarArr = jf3VarArr2;
                }
                long jMax = Math.max(this.Y, Math.max(jQ, jQ2 - ((long) this.e)));
                if (i == 0 && jMax < j7) {
                    Object[] objArr2 = this.X;
                    objArr2.getClass();
                    if (rg6.d(objArr2[((int) jMax) & (objArr2.length - 1)], eeVar)) {
                        jQ2 += j3;
                        jMax += j3;
                    }
                }
                long j9 = jQ2;
                v(jMax, this.b == 0 ? j9 : j2, j9, j7);
                l();
                return jf3VarArr.length == 0 ? jf3VarArr : p(jf3VarArr);
            }
        }
        return jf3VarArr2;
    }
}
