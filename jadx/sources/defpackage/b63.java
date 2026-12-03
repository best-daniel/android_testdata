package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b63 implements u53 {
    public final q68 A1;
    public q68 B1;
    public boolean C1;
    public m5b D1;
    public qv8 E1;
    public b63 F1;
    public int G1;
    public final yn7 H1;
    public final bn1 I1;
    public final qc5 J1;
    public int K1;
    public final r68 X;
    public final r68 Y;
    public final q68 Z;
    public final v53 a;
    public final g1 b;
    public final AtomicReference c = new AtomicReference(null);
    public final Object d = new Object();
    public final u68 e;
    public final x9b f;
    public final q68 g;
    public final ro1 y1;
    public final ro1 z1;

    public b63(v53 v53Var, g1 g1Var) {
        this.a = v53Var;
        this.b = g1Var;
        u68 u68Var = new u68(new r68());
        this.e = u68Var;
        x9b x9bVar = new x9b();
        if (v53Var.d()) {
            x9bVar.y1 = new o58();
        }
        if (v53Var.f()) {
            x9bVar.c();
        }
        this.f = x9bVar;
        this.g = tpd.c();
        this.X = new r68();
        this.Y = new r68();
        this.Z = tpd.c();
        ro1 ro1Var = new ro1();
        this.y1 = ro1Var;
        ro1 ro1Var2 = new ro1();
        this.z1 = ro1Var2;
        this.A1 = tpd.c();
        this.B1 = tpd.c();
        yn7 yn7Var = new yn7(v53Var, 17);
        this.H1 = yn7Var;
        this.I1 = new bn1(3);
        qc5 qc5Var = new qc5(g1Var, v53Var, z9b.a(x9bVar), u68Var, ro1Var, ro1Var2, yn7Var, this);
        v53Var.p(qc5Var);
        this.J1 = qc5Var;
    }

    public final void A(bb5 bb5Var) {
        boolean zJ = j();
        q();
        v53 v53Var = this.a;
        if (!zJ) {
            v53Var.a(this, bb5Var);
            return;
        }
        qc5 qc5Var = this.J1;
        qc5Var.z = 0;
        qc5Var.y = true;
        v53Var.a(this, bb5Var);
        qc5Var.v();
    }

    @Override // defpackage.u53
    public final void a() {
        synchronized (this.d) {
            try {
                if (this.J1.F) {
                    h69.b("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (this.K1 != 3) {
                    this.K1 = 3;
                    ro1 ro1Var = this.J1.L;
                    if (ro1Var != null) {
                        f(ro1Var);
                    }
                    boolean z = this.f.b == 0;
                    if (!z || !this.e.a.g()) {
                        bn1 bn1Var = this.I1;
                        try {
                            bn1Var.i(this.e, this.J1.E());
                            if (!z) {
                                x9b x9bVar = this.f;
                                bn1 bn1Var2 = this.I1;
                                aab aabVarH = x9bVar.h();
                                try {
                                    aabVarH.m(aabVarH.t, new eo(bn1Var2, 19));
                                    aabVarH.G();
                                    aabVarH.e(true);
                                    this.b.a();
                                    this.b.n();
                                    bn1Var.d();
                                } catch (Throwable th) {
                                    aabVarH.e(false);
                                    throw th;
                                }
                            }
                            bn1Var.c();
                            bn1Var.b();
                        } catch (Throwable th2) {
                            bn1Var.b();
                            throw th2;
                        }
                    }
                    qc5 qc5Var = this.J1;
                    qc5Var.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        qc5Var.b.u(qc5Var);
                        qc5Var.E.clear();
                        qc5Var.s.clear();
                        qc5Var.e.a.e();
                        qc5Var.v = null;
                        qc5Var.a.a();
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        this.a.v(this);
    }

    public final void b() {
        this.c.set(null);
        this.y1.a.e();
        this.z1.a.e();
        u68 u68Var = this.e;
        if (u68Var.a.g()) {
            return;
        }
        bn1 bn1Var = this.I1;
        try {
            bn1Var.i(u68Var, this.J1.E());
            bn1Var.c();
        } finally {
            bn1Var.b();
        }
    }

    public final void c(Object obj, boolean z) {
        Object objG = this.g.g(obj);
        if (objG == null) {
            return;
        }
        boolean z2 = objG instanceof r68;
        bh6 bh6Var = bh6.a;
        r68 r68Var = this.X;
        r68 r68Var2 = this.Y;
        q68 q68Var = this.A1;
        if (!z2) {
            sm9 sm9Var = (sm9) objG;
            if (tpd.p(q68Var, obj, sm9Var) || sm9Var.b(obj) == bh6Var) {
                return;
            }
            if (sm9Var.g == null || z) {
                r68Var.a(sm9Var);
                return;
            } else {
                r68Var2.a(sm9Var);
                return;
            }
        }
        r68 r68Var3 = (r68) objG;
        Object[] objArr = r68Var3.b;
        long[] jArr = r68Var3.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        sm9 sm9Var2 = (sm9) objArr[(i << 3) + i3];
                        if (!tpd.p(q68Var, obj, sm9Var2) && sm9Var2.b(obj) != bh6Var) {
                            if (sm9Var2.g == null || z) {
                                r68Var.a(sm9Var2);
                            } else {
                                r68Var2.a(sm9Var2);
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:220:0x0122 A[EDGE_INSN: B:220:0x0122->B:215:0x0122 BREAK  A[LOOP:13: B:63:0x0151->B:74:0x0185], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0183 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0185 A[LOOP:13: B:63:0x0151->B:74:0x0185, LOOP_END] */
    public final void d(Set set, boolean z) {
        long j;
        long j2;
        long j3;
        char c;
        long[] jArr;
        long[] jArr2;
        long j4;
        boolean zC;
        long[] jArr3;
        long j5;
        long[] jArr4;
        long[] jArr5;
        long j6;
        boolean zG;
        long[] jArr6;
        long j7;
        long[] jArr7;
        long[] jArr8;
        char c2;
        long j8;
        int i;
        int i2;
        boolean z2 = set instanceof uaa;
        q68 q68Var = this.Z;
        Object obj = null;
        int i3 = 8;
        if (z2) {
            r68 r68Var = ((uaa) set).a;
            Object[] objArr = r68Var.b;
            long[] jArr9 = r68Var.a;
            int length = jArr9.length - 2;
            if (length >= 0) {
                int i4 = 0;
                j = 128;
                j2 = 255;
                while (true) {
                    long j9 = jArr9[i4];
                    char c3 = 7;
                    j3 = -9187201950435737472L;
                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        int i6 = 0;
                        while (i6 < i5) {
                            if ((j9 & 255) < 128) {
                                Object obj2 = objArr[(i4 << 3) + i6];
                                c2 = c3;
                                if (obj2 instanceof sm9) {
                                    ((sm9) obj2).b(obj);
                                } else {
                                    c(obj2, z);
                                    Object objG = q68Var.g(obj2);
                                    if (objG != null) {
                                        if (objG instanceof r68) {
                                            r68 r68Var2 = (r68) objG;
                                            Object[] objArr2 = r68Var2.b;
                                            long[] jArr10 = r68Var2.a;
                                            int length2 = jArr10.length - 2;
                                            if (length2 >= 0) {
                                                int i7 = i3;
                                                i = length;
                                                int i8 = 0;
                                                while (true) {
                                                    long j10 = jArr10[i8];
                                                    j8 = j9;
                                                    long[] jArr11 = jArr10;
                                                    if ((((~j10) << c2) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i9 = 8 - ((~(i8 - length2)) >>> 31);
                                                        int i10 = 0;
                                                        while (i10 < i9) {
                                                            if ((j10 & 255) < 128) {
                                                                c((c34) objArr2[(i8 << 3) + i10], z);
                                                            }
                                                            j10 >>= i7;
                                                            i10++;
                                                            jArr9 = jArr9;
                                                        }
                                                        jArr8 = jArr9;
                                                        if (i9 != i7) {
                                                            break;
                                                        }
                                                    } else {
                                                        jArr8 = jArr9;
                                                    }
                                                    if (i8 == length2) {
                                                        break;
                                                    }
                                                    i8++;
                                                    jArr10 = jArr11;
                                                    j9 = j8;
                                                    jArr9 = jArr8;
                                                    i7 = 8;
                                                }
                                            }
                                        } else {
                                            jArr8 = jArr9;
                                            j8 = j9;
                                            i = length;
                                            c((c34) objG, z);
                                        }
                                    }
                                    i2 = 8;
                                }
                                jArr8 = jArr9;
                                j8 = j9;
                                i = length;
                                i2 = 8;
                            } else {
                                jArr8 = jArr9;
                                c2 = c3;
                                j8 = j9;
                                i = length;
                                i2 = i3;
                            }
                            j9 = j8 >> i2;
                            i6++;
                            length = i;
                            i3 = i2;
                            c3 = c2;
                            jArr9 = jArr8;
                            obj = null;
                        }
                        jArr7 = jArr9;
                        c = c3;
                        int i11 = length;
                        if (i5 != i3) {
                            break;
                        } else {
                            length = i11;
                        }
                    } else {
                        jArr7 = jArr9;
                        c = 7;
                    }
                    if (i4 == length) {
                        break;
                    }
                    i4++;
                    jArr9 = jArr7;
                    obj = null;
                    i3 = 8;
                }
            } else {
                j = 128;
                j2 = 255;
                j3 = -9187201950435737472L;
                c = 7;
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
            for (Object obj3 : set) {
                if (obj3 instanceof sm9) {
                    ((sm9) obj3).b(null);
                } else {
                    c(obj3, z);
                    Object objG2 = q68Var.g(obj3);
                    if (objG2 != null) {
                        if (objG2 instanceof r68) {
                            r68 r68Var3 = (r68) objG2;
                            Object[] objArr3 = r68Var3.b;
                            long[] jArr12 = r68Var3.a;
                            int length3 = jArr12.length - 2;
                            if (length3 >= 0) {
                                int i12 = 0;
                                while (true) {
                                    long j11 = jArr12[i12];
                                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i12 != length3) {
                                            break;
                                            break;
                                        }
                                        i12++;
                                    } else {
                                        int i13 = 8 - ((~(i12 - length3)) >>> 31);
                                        for (int i14 = 0; i14 < i13; i14++) {
                                            if ((j11 & 255) < 128) {
                                                c((c34) objArr3[(i12 << 3) + i14], z);
                                            }
                                            j11 >>= 8;
                                        }
                                        if (i13 != 8) {
                                            break;
                                        } else if (i12 != length3) {
                                            break;
                                        } else {
                                            i12++;
                                        }
                                    }
                                }
                            }
                        } else {
                            c((c34) objG2, z);
                        }
                    }
                }
            }
        }
        q68 q68Var2 = this.g;
        r68 r68Var4 = this.X;
        if (z) {
            r68 r68Var5 = this.Y;
            if (r68Var5.h()) {
                long[] jArr13 = q68Var2.a;
                int length4 = jArr13.length - 2;
                if (length4 >= 0) {
                    int i15 = 0;
                    while (true) {
                        long j12 = jArr13[i15];
                        if ((((~j12) << c) & j12 & j3) != j3) {
                            int i16 = 8 - ((~(i15 - length4)) >>> 31);
                            int i17 = 0;
                            while (i17 < i16) {
                                if ((j12 & j2) < j) {
                                    int i18 = (i15 << 3) + i17;
                                    Object obj4 = q68Var2.b[i18];
                                    Object obj5 = q68Var2.c[i18];
                                    if (obj5 instanceof r68) {
                                        r68 r68Var6 = (r68) obj5;
                                        Object[] objArr4 = r68Var6.b;
                                        long[] jArr14 = r68Var6.a;
                                        int length5 = jArr14.length - 2;
                                        if (length5 >= 0) {
                                            j6 = j12;
                                            int i19 = 0;
                                            while (true) {
                                                long j13 = jArr14[i19];
                                                Object[] objArr5 = objArr4;
                                                long[] jArr15 = jArr14;
                                                if ((((~j13) << c) & j13 & j3) != j3) {
                                                    int i20 = 8 - ((~(i19 - length5)) >>> 31);
                                                    int i21 = 0;
                                                    while (i21 < i20) {
                                                        if ((j13 & j2) < j) {
                                                            jArr6 = jArr13;
                                                            int i22 = (i19 << 3) + i21;
                                                            j7 = j13;
                                                            sm9 sm9Var = (sm9) objArr5[i22];
                                                            if (r68Var5.c(sm9Var) || r68Var4.c(sm9Var)) {
                                                                r68Var6.m(i22);
                                                            }
                                                        } else {
                                                            jArr6 = jArr13;
                                                            j7 = j13;
                                                        }
                                                        j13 = j7 >> 8;
                                                        i21++;
                                                        jArr13 = jArr6;
                                                    }
                                                    jArr5 = jArr13;
                                                    if (i20 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    jArr5 = jArr13;
                                                }
                                                if (i19 == length5) {
                                                    break;
                                                }
                                                i19++;
                                                objArr4 = objArr5;
                                                jArr14 = jArr15;
                                                jArr13 = jArr5;
                                            }
                                        } else {
                                            jArr5 = jArr13;
                                            j6 = j12;
                                        }
                                        zG = r68Var6.g();
                                    } else {
                                        jArr5 = jArr13;
                                        j6 = j12;
                                        obj5.getClass();
                                        sm9 sm9Var2 = (sm9) obj5;
                                        zG = r68Var5.c(sm9Var2) || r68Var4.c(sm9Var2);
                                    }
                                    if (zG) {
                                        q68Var2.l(i18);
                                    }
                                } else {
                                    jArr5 = jArr13;
                                    j6 = j12;
                                }
                                j12 = j6 >> 8;
                                i17++;
                                jArr13 = jArr5;
                            }
                            jArr4 = jArr13;
                            if (i16 != 8) {
                                break;
                            }
                        } else {
                            jArr4 = jArr13;
                        }
                        if (i15 == length4) {
                            break;
                        }
                        i15++;
                        jArr13 = jArr4;
                    }
                }
                r68Var5.b();
                i();
                return;
            }
        }
        if (r68Var4.h()) {
            long[] jArr16 = q68Var2.a;
            int length6 = jArr16.length - 2;
            if (length6 >= 0) {
                int i23 = 0;
                while (true) {
                    long j14 = jArr16[i23];
                    if ((((~j14) << c) & j14 & j3) != j3) {
                        int i24 = 8 - ((~(i23 - length6)) >>> 31);
                        int i25 = 0;
                        while (i25 < i24) {
                            if ((j14 & j2) < j) {
                                int i26 = (i23 << 3) + i25;
                                Object obj6 = q68Var2.b[i26];
                                Object obj7 = q68Var2.c[i26];
                                if (obj7 instanceof r68) {
                                    r68 r68Var7 = (r68) obj7;
                                    Object[] objArr6 = r68Var7.b;
                                    long[] jArr17 = r68Var7.a;
                                    int length7 = jArr17.length - 2;
                                    if (length7 >= 0) {
                                        j4 = j14;
                                        int i27 = 0;
                                        while (true) {
                                            long j15 = jArr17[i27];
                                            Object[] objArr7 = objArr6;
                                            long[] jArr18 = jArr17;
                                            if ((((~j15) << c) & j15 & j3) != j3) {
                                                int i28 = 8 - ((~(i27 - length7)) >>> 31);
                                                int i29 = 0;
                                                while (i29 < i28) {
                                                    if ((j15 & j2) < j) {
                                                        jArr3 = jArr16;
                                                        int i30 = (i27 << 3) + i29;
                                                        j5 = j15;
                                                        if (r68Var4.c((sm9) objArr7[i30])) {
                                                            r68Var7.m(i30);
                                                        }
                                                    } else {
                                                        jArr3 = jArr16;
                                                        j5 = j15;
                                                    }
                                                    j15 = j5 >> 8;
                                                    i29++;
                                                    jArr16 = jArr3;
                                                }
                                                jArr2 = jArr16;
                                                if (i28 != 8) {
                                                    break;
                                                }
                                            } else {
                                                jArr2 = jArr16;
                                            }
                                            if (i27 == length7) {
                                                break;
                                            }
                                            i27++;
                                            objArr6 = objArr7;
                                            jArr17 = jArr18;
                                            jArr16 = jArr2;
                                        }
                                    } else {
                                        jArr2 = jArr16;
                                        j4 = j14;
                                    }
                                    zC = r68Var7.g();
                                } else {
                                    jArr2 = jArr16;
                                    j4 = j14;
                                    obj7.getClass();
                                    zC = r68Var4.c((sm9) obj7);
                                }
                                if (zC) {
                                    q68Var2.l(i26);
                                }
                            } else {
                                jArr2 = jArr16;
                                j4 = j14;
                            }
                            j14 = j4 >> 8;
                            i25++;
                            jArr16 = jArr2;
                        }
                        jArr = jArr16;
                        if (i24 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr16;
                    }
                    if (i23 == length6) {
                        break;
                    }
                    i23++;
                    jArr16 = jArr;
                }
            }
            i();
            r68Var4.b();
        }
    }

    public final void e() {
        synchronized (this.d) {
            try {
                f(this.y1);
                o();
            } catch (Throwable th) {
                try {
                    if (!this.e.a.g()) {
                        bn1 bn1Var = this.I1;
                        try {
                            bn1Var.i(this.e, this.J1.E());
                            bn1Var.c();
                        } finally {
                            bn1Var.b();
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    b();
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:160:0x0136 A[EDGE_INSN: B:160:0x0136->B:78:0x0136 BREAK  A[LOOP:2: B:146:0x00e9->B:76:0x012c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x012a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x012c A[Catch: all -> 0x011c, LOOP:2: B:146:0x00e9->B:76:0x012c, LOOP_END, TryCatch #6 {all -> 0x011c, blocks: (B:60:0x00e9, B:62:0x00f8, B:64:0x0102, B:66:0x0108, B:68:0x0118, B:72:0x0121, B:78:0x0136, B:86:0x0158, B:89:0x016b, B:76:0x012c, B:81:0x0140, B:95:0x0189, B:97:0x0195), top: B:146:0x00e9 }] */
    public final void f(ro1 ro1Var) throws Throwable {
        bn1 bn1Var;
        long[] jArr;
        int i;
        long[] jArr2;
        bn1 bn1Var2;
        long j;
        char c;
        long j2;
        int i2;
        boolean zG;
        long j3;
        ro1 ro1Var2 = this.z1;
        qc5 qc5Var = this.J1;
        z53 z53VarE = qc5Var.E();
        bn1 bn1Var3 = this.I1;
        bn1Var3.i(this.e, z53VarE);
        try {
            if (ro1Var.a.g()) {
                try {
                    if (ro1Var2.a.g() && this.E1 == null) {
                        bn1Var3.c();
                    }
                    return;
                } finally {
                    bn1Var3.b();
                }
            }
            qv8 qv8Var = this.E1;
            q30 q30Var = qv8Var != null ? qv8Var.l : this.b;
            try {
                Trace.beginSection(q30Var.equals(qv8Var != null ? qv8Var.l : null) ? "Compose:recordChanges" : "Compose:applyChanges");
                try {
                    qv8 qv8Var2 = this.E1;
                    bn1 bn1Var4 = qv8Var2 != null ? qv8Var2.k : bn1Var3;
                    x9b x9bVar = this.f;
                    z53 z53VarE2 = qc5Var.E();
                    aab aabVarH = z9b.a(x9bVar).h();
                    int i3 = 0;
                    try {
                        ro1Var.c(q30Var, aabVarH, bn1Var4, z53VarE2);
                        aabVarH.e(true);
                        q30Var.n();
                        Trace.endSection();
                        bn1Var3.d();
                        bn1Var3.e();
                        if (this.C1) {
                            Trace.beginSection("Compose:unobserve");
                            try {
                                this.C1 = false;
                                q68 q68Var = this.g;
                                long[] jArr3 = q68Var.a;
                                int length = jArr3.length - 2;
                                if (length >= 0) {
                                    int i4 = 0;
                                    while (true) {
                                        long j4 = jArr3[i4];
                                        char c2 = 7;
                                        long j5 = -9187201950435737472L;
                                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i5 = 8;
                                            int i6 = 8 - ((~(i4 - length)) >>> 31);
                                            int i7 = i3;
                                            while (i7 < i6) {
                                                if ((j4 & 255) < 128) {
                                                    c = c2;
                                                    int i8 = (i4 << 3) + i7;
                                                    j2 = j5;
                                                    Object obj = q68Var.b[i8];
                                                    Object obj2 = q68Var.c[i8];
                                                    if (obj2 instanceof r68) {
                                                        r68 r68Var = (r68) obj2;
                                                        Object[] objArr = r68Var.b;
                                                        long[] jArr4 = r68Var.a;
                                                        int i9 = i5;
                                                        int length2 = jArr4.length - 2;
                                                        i = i7;
                                                        jArr2 = jArr3;
                                                        bn1Var2 = bn1Var3;
                                                        if (length2 >= 0) {
                                                            int i10 = 0;
                                                            while (true) {
                                                                try {
                                                                    long j6 = jArr4[i10];
                                                                    j = j4;
                                                                    long[] jArr5 = jArr4;
                                                                    if ((((~j6) << c) & j6 & j2) == j2) {
                                                                        if (i10 != length2) {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        i10++;
                                                                        jArr4 = jArr5;
                                                                        j4 = j;
                                                                        i9 = 8;
                                                                    } else {
                                                                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                                                        for (int i12 = 0; i12 < i11; i12++) {
                                                                            if ((j6 & 255) < 128) {
                                                                                j3 = j6;
                                                                                int i13 = (i10 << 3) + i12;
                                                                                if (!((sm9) objArr[i13]).a()) {
                                                                                    r68Var.m(i13);
                                                                                }
                                                                            } else {
                                                                                j3 = j6;
                                                                            }
                                                                            j6 = j3 >> i9;
                                                                        }
                                                                        if (i11 != i9) {
                                                                            break;
                                                                        }
                                                                        if (i10 != length2) {
                                                                            break;
                                                                        }
                                                                        i10++;
                                                                        jArr4 = jArr5;
                                                                        j4 = j;
                                                                        i9 = 8;
                                                                    }
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    Trace.endSection();
                                                                    throw th;
                                                                }
                                                            }
                                                        } else {
                                                            j = j4;
                                                        }
                                                        zG = r68Var.g();
                                                    } else {
                                                        i = i7;
                                                        jArr2 = jArr3;
                                                        bn1Var2 = bn1Var3;
                                                        j = j4;
                                                        obj2.getClass();
                                                        zG = !((sm9) obj2).a();
                                                    }
                                                    if (zG) {
                                                        q68Var.l(i8);
                                                    }
                                                    i2 = 8;
                                                } else {
                                                    i = i7;
                                                    jArr2 = jArr3;
                                                    bn1Var2 = bn1Var3;
                                                    j = j4;
                                                    c = c2;
                                                    j2 = j5;
                                                    i2 = i5;
                                                }
                                                j4 = j >> i2;
                                                i7 = i + 1;
                                                i5 = i2;
                                                c2 = c;
                                                j5 = j2;
                                                bn1Var3 = bn1Var2;
                                                jArr3 = jArr2;
                                            }
                                            jArr = jArr3;
                                            bn1Var = bn1Var3;
                                            if (i6 != i5) {
                                                break;
                                            }
                                        } else {
                                            jArr = jArr3;
                                            bn1Var = bn1Var3;
                                        }
                                        if (i4 == length) {
                                            break;
                                        }
                                        i4++;
                                        bn1Var3 = bn1Var;
                                        jArr3 = jArr;
                                        i3 = 0;
                                    }
                                } else {
                                    bn1Var = bn1Var3;
                                }
                                i();
                                Trace.endSection();
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } else {
                            bn1Var = bn1Var3;
                        }
                        try {
                            if (ro1Var2.a.g() && this.E1 == null) {
                                bn1Var.c();
                            }
                            return;
                        } finally {
                            bn1Var.b();
                        }
                    } catch (Throwable th3) {
                        try {
                            aabVarH.e(false);
                            throw th3;
                        } catch (Throwable th4) {
                            th = th4;
                            Trace.endSection();
                            throw th;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
        }
        try {
            if (ro1Var2.a.g() && this.E1 == null) {
                bn1Var3.c();
            }
            throw th;
        } finally {
            bn1Var3.b();
        }
    }

    public final void g() {
        synchronized (this.d) {
            try {
                ro1 ro1Var = this.z1;
                ro1Var.getClass();
                if (!ro1Var.a.g()) {
                    f(this.z1);
                }
            } catch (Throwable th) {
                try {
                    if (!this.e.a.g()) {
                        bn1 bn1Var = this.I1;
                        try {
                            bn1Var.i(this.e, this.J1.E());
                            bn1Var.c();
                        } finally {
                            bn1Var.b();
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    b();
                    throw th2;
                }
            }
        }
    }

    public final void h() {
        synchronized (this.d) {
            try {
                this.J1.v = null;
                if (!this.e.a.g()) {
                    bn1 bn1Var = this.I1;
                    try {
                        bn1Var.i(this.e, this.J1.E());
                        bn1Var.c();
                        bn1Var.b();
                    } catch (Throwable th) {
                        bn1Var.b();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                try {
                    if (!this.e.a.g()) {
                        bn1 bn1Var2 = this.I1;
                        try {
                            bn1Var2.i(this.e, this.J1.E());
                            bn1Var2.c();
                        } finally {
                            bn1Var2.b();
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    b();
                    throw th3;
                }
            }
        }
    }

    public final void i() {
        long j;
        char c;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int i;
        int i2;
        long j4;
        char c2;
        long j5;
        long j6;
        int i3;
        boolean zG;
        int i4;
        int i5;
        q68 q68Var = this.Z;
        long[] jArr3 = q68Var.a;
        int length = jArr3.length - 2;
        long j7 = 255;
        char c3 = 7;
        long j8 = -9187201950435737472L;
        int i6 = 8;
        if (length >= 0) {
            int i7 = 0;
            while (true) {
                long j9 = jArr3[i7];
                j3 = 128;
                if ((((~j9) << c3) & j9 & j8) != j8) {
                    int i8 = 8 - ((~(i7 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j9 & j7) < 128) {
                            j4 = j7;
                            int i10 = (i7 << 3) + i9;
                            Object obj = q68Var.b[i10];
                            Object obj2 = q68Var.c[i10];
                            c2 = c3;
                            boolean z = obj2 instanceof r68;
                            j5 = j8;
                            q68 q68Var2 = this.g;
                            if (z) {
                                r68 r68Var = (r68) obj2;
                                Object[] objArr = r68Var.b;
                                long[] jArr4 = r68Var.a;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    int i11 = i6;
                                    j6 = j9;
                                    int i12 = 0;
                                    while (true) {
                                        long j10 = jArr4[i12];
                                        jArr2 = jArr3;
                                        i = length;
                                        if ((((~j10) << c2) & j10 & j5) != j5) {
                                            int i13 = 8 - ((~(i12 - length2)) >>> 31);
                                            int i14 = 0;
                                            while (i14 < i13) {
                                                if ((j10 & j4) < 128) {
                                                    i4 = i14;
                                                    int i15 = (i12 << 3) + i4;
                                                    i5 = i9;
                                                    if (!q68Var2.c((c34) objArr[i15])) {
                                                        r68Var.m(i15);
                                                    }
                                                } else {
                                                    i4 = i14;
                                                    i5 = i9;
                                                }
                                                j10 >>= i11;
                                                i14 = i4 + 1;
                                                i9 = i5;
                                            }
                                            i2 = i9;
                                            if (i13 != i11) {
                                                break;
                                            }
                                        } else {
                                            i2 = i9;
                                        }
                                        if (i12 == length2) {
                                            break;
                                        }
                                        i12++;
                                        jArr3 = jArr2;
                                        length = i;
                                        i9 = i2;
                                        i11 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    i = length;
                                    i2 = i9;
                                    j6 = j9;
                                }
                                zG = r68Var.g();
                            } else {
                                jArr2 = jArr3;
                                i = length;
                                i2 = i9;
                                j6 = j9;
                                obj2.getClass();
                                zG = !q68Var2.c((c34) obj2);
                            }
                            if (zG) {
                                q68Var.l(i10);
                            }
                            i3 = 8;
                        } else {
                            jArr2 = jArr3;
                            i = length;
                            i2 = i9;
                            j4 = j7;
                            c2 = c3;
                            j5 = j8;
                            j6 = j9;
                            i3 = i6;
                        }
                        j9 = j6 >> i3;
                        i9 = i2 + 1;
                        i6 = i3;
                        c3 = c2;
                        j7 = j4;
                        j8 = j5;
                        jArr3 = jArr2;
                        length = i;
                    }
                    jArr = jArr3;
                    int i16 = length;
                    j = j7;
                    c = c3;
                    j2 = j8;
                    if (i8 != i6) {
                        break;
                    } else {
                        length = i16;
                    }
                } else {
                    jArr = jArr3;
                    j = j7;
                    c = c3;
                    j2 = j8;
                }
                if (i7 == length) {
                    break;
                }
                i7++;
                c3 = c;
                j7 = j;
                j8 = j2;
                jArr3 = jArr;
                i6 = 8;
            }
        } else {
            j = 255;
            c = 7;
            j2 = -9187201950435737472L;
            j3 = 128;
        }
        r68 r68Var2 = this.Y;
        if (!r68Var2.h()) {
            return;
        }
        Object[] objArr2 = r68Var2.b;
        long[] jArr5 = r68Var2.a;
        int length3 = jArr5.length - 2;
        if (length3 < 0) {
            return;
        }
        int i17 = 0;
        while (true) {
            long j11 = jArr5[i17];
            if ((((~j11) << c) & j11 & j2) != j2) {
                int i18 = 8 - ((~(i17 - length3)) >>> 31);
                for (int i19 = 0; i19 < i18; i19++) {
                    if ((j11 & j) < j3) {
                        int i20 = (i17 << 3) + i19;
                        if (((sm9) objArr2[i20]).g == null) {
                            r68Var2.m(i20);
                        }
                    }
                    j11 >>= 8;
                }
                if (i18 != 8) {
                    return;
                }
            }
            if (i17 == length3) {
                return;
            } else {
                i17++;
            }
        }
    }

    public final boolean j() {
        boolean z;
        synchronized (this.d) {
            z = true;
            if (this.K1 != 1) {
                z = false;
            }
            if (z) {
                this.K1 = 0;
            }
        }
        return z;
    }

    public final void k(bb5 bb5Var) {
        try {
            synchronized (this.d) {
                n();
                q68 q68Var = this.B1;
                this.B1 = tpd.c();
                try {
                    qc5 qc5Var = this.J1;
                    m5b m5bVar = this.D1;
                    if (!qc5Var.e.a.g()) {
                        a53.a("Expected applyChanges() to have been called");
                    }
                    qc5Var.P = m5bVar;
                    try {
                        qc5Var.o(q68Var, bb5Var);
                        qc5Var.P = null;
                    } catch (Throwable th) {
                        qc5Var.P = null;
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.B1 = q68Var;
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                if (!this.e.a.g()) {
                    bn1 bn1Var = this.I1;
                    try {
                        bn1Var.i(this.e, this.J1.E());
                        bn1Var.c();
                    } finally {
                        bn1Var.b();
                    }
                }
                throw th3;
            } catch (Throwable th4) {
                b();
                throw th4;
            }
        }
    }

    public final qv8 l(boolean z, bb5 bb5Var) {
        if (this.E1 != null) {
            h69.b("A pausable composition is in progress");
        }
        qv8 qv8Var = new qv8(this, this.a, this.J1, this.e, bb5Var, z, this.b, this.d);
        this.E1 = qv8Var;
        return qv8Var;
    }

    public final void m() {
        synchronized (this.d) {
            try {
                if (this.E1 != null) {
                    h69.b("Deactivate is not supported while pausable composition is in progress");
                }
                boolean z = this.f.b == 0;
                if (!z || !this.e.a.g()) {
                    Trace.beginSection("Compose:deactivate");
                    try {
                        bn1 bn1Var = this.I1;
                        try {
                            bn1Var.i(this.e, this.J1.E());
                            if (!z) {
                                x9b x9bVar = this.f;
                                bn1 bn1Var2 = this.I1;
                                aab aabVarH = x9bVar.h();
                                try {
                                    aabVarH.m(aabVarH.t, new zv3(4, bn1Var2, aabVarH));
                                    aabVarH.e(true);
                                    this.b.n();
                                    bn1Var.d();
                                } catch (Throwable th) {
                                    aabVarH.e(false);
                                    throw th;
                                }
                            }
                            bn1Var.c();
                            bn1Var.b();
                            Trace.endSection();
                        } catch (Throwable th2) {
                            bn1Var.b();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
                this.g.a();
                this.Z.a();
                this.B1.a();
                this.y1.a.e();
                this.z1.a.e();
                qc5 qc5Var = this.J1;
                qc5Var.E.clear();
                qc5Var.s.clear();
                qc5Var.e.a.e();
                qc5Var.v = null;
                this.K1 = 1;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public final void n() {
        AtomicReference atomicReference = this.c;
        Object obj = gwe.a;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                a53.b("pending composition has not been applied");
                rr3.d();
                return;
            }
            if (andSet instanceof Set) {
                d((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                a53.b("corrupt pendingModifications drain: " + atomicReference);
                rr3.d();
                return;
            }
            for (Set set : (Set[]) andSet) {
                d(set, true);
            }
        }
    }

    public final void o() {
        AtomicReference atomicReference = this.c;
        Object andSet = atomicReference.getAndSet(null);
        if (rg6.d(andSet, gwe.a)) {
            return;
        }
        if (andSet instanceof Set) {
            d((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                d(set, false);
            }
            return;
        }
        if (andSet == null) {
            if (this.E1 == null) {
                a53.a("calling recordModificationsOf and applyChanges concurrently is not supported");
            }
        } else {
            a53.b("corrupt pendingModifications drain: " + atomicReference);
            rr3.d();
        }
    }

    public final void p() {
        fn4 fn4Var = fn4.a;
        AtomicReference atomicReference = this.c;
        Object andSet = atomicReference.getAndSet(fn4Var);
        if (rg6.d(andSet, gwe.a) || andSet == null) {
            return;
        }
        if (andSet instanceof Set) {
            d((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            a53.b("corrupt pendingModifications drain: " + atomicReference);
            rr3.d();
            return;
        }
        for (Set set : (Set[]) andSet) {
            d(set, false);
        }
    }

    public final void q() {
        String str;
        int i = this.K1;
        if (i != 0) {
            if (i == 1) {
                str = "The composition should be activated before setting content.";
            } else if (i != 2) {
                str = i != 3 ? "" : "The composition is disposed";
            } else {
                str = "A previous pausable composition for this composition was cancelled. This composition must be disposed.";
            }
            h69.b(str);
        }
        if (this.E1 == null) {
            return;
        }
        h69.b("A pausable composition is in progress");
    }

    public final void r(ArrayList arrayList) {
        u68 u68Var = this.e;
        qc5 qc5Var = this.J1;
        if (arrayList.size() > 0) {
            ((j38) ((lr8) arrayList.get(0)).a).getClass();
            a53.a("Check failed");
        }
        try {
            qc5Var.getClass();
            Trace.beginSection("Compose:insertMovableContent");
            try {
                try {
                    qc5Var.H(arrayList);
                    qc5Var.j();
                    Trace.endSection();
                } catch (Throwable th) {
                    qc5Var.a();
                    throw th;
                }
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                if (!u68Var.a.g()) {
                    bn1 bn1Var = this.I1;
                    try {
                        bn1Var.i(u68Var, qc5Var.E());
                        bn1Var.c();
                    } finally {
                        bn1Var.b();
                    }
                }
                throw th3;
            } catch (Throwable th4) {
                b();
                throw th4;
            }
        }
    }

    public final bh6 s(sm9 sm9Var, Object obj) {
        b63 b63Var;
        int i = sm9Var.b;
        if ((i & 2) != 0) {
            sm9Var.b = i | 4;
        }
        mc5 mc5Var = sm9Var.c;
        if (mc5Var == null || !mc5Var.a()) {
            return bh6.a;
        }
        x9b x9bVar = this.f;
        x9bVar.getClass();
        mc5 mc5Var2 = sm9Var.c;
        if (mc5Var2 != null && x9bVar.i(r5d.a(mc5Var2))) {
            if (sm9Var.d == null) {
                return bh6.a;
            }
            bh6 bh6VarT = t(sm9Var, mc5Var, obj);
            if (bh6VarT != bh6.a) {
                this.H1.t();
            }
            return bh6VarT;
        }
        synchronized (this.d) {
            b63Var = this.F1;
        }
        if (b63Var != null) {
            qc5 qc5Var = b63Var.J1;
            if (qc5Var.F && qc5Var.k0(sm9Var, obj)) {
                return bh6.d;
            }
        }
        return bh6.a;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00c1 A[Catch: all -> 0x0044, LOOP:0: B:48:0x008a->B:60:0x00c1, LOOP_END, TryCatch #0 {all -> 0x0044, blocks: (B:4:0x0009, B:6:0x000e, B:8:0x0016, B:10:0x001d, B:14:0x0027, B:16:0x0031, B:13:0x0022, B:25:0x0049, B:27:0x004f, B:32:0x005a, B:36:0x0060, B:37:0x0068, B:40:0x006e, B:41:0x0074, B:43:0x007a, B:45:0x007e, B:48:0x008a, B:50:0x009a, B:52:0x00a6, B:54:0x00af, B:57:0x00b9, B:60:0x00c1, B:61:0x00c4, B:64:0x00c9), top: B:77:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00c9 A[Catch: all -> 0x0044, EDGE_INSN: B:64:0x00c9->B:65:0x00ce BREAK  A[LOOP:0: B:48:0x008a->B:60:0x00c1], TRY_LEAVE, TryCatch #0 {all -> 0x0044, blocks: (B:4:0x0009, B:6:0x000e, B:8:0x0016, B:10:0x001d, B:14:0x0027, B:16:0x0031, B:13:0x0022, B:25:0x0049, B:27:0x004f, B:32:0x005a, B:36:0x0060, B:37:0x0068, B:40:0x006e, B:41:0x0074, B:43:0x007a, B:45:0x007e, B:48:0x008a, B:50:0x009a, B:52:0x00a6, B:54:0x00af, B:57:0x00b9, B:60:0x00c1, B:61:0x00c4, B:64:0x00c9), top: B:77:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x00c9 A[SYNTHETIC] */
    public final bh6 t(sm9 sm9Var, mc5 mc5Var, Object obj) {
        synchronized (this.d) {
            try {
                b63 b63Var = this.F1;
                b63 b63Var2 = null;
                if (b63Var != null) {
                    x9b x9bVar = this.f;
                    int i = this.G1;
                    if (x9bVar.g) {
                        a53.a("Writer is active");
                    }
                    if (i < 0 || i >= x9bVar.b) {
                        a53.a("Invalid group index");
                    }
                    mc5 mc5VarA = r5d.a(mc5Var);
                    if (x9bVar.i(mc5VarA)) {
                        int i2 = x9bVar.a[(i * 5) + 3] + i;
                        int i3 = mc5VarA.a;
                        if (i > i3 || i3 >= i2) {
                            b63Var = null;
                        }
                    } else {
                        b63Var = null;
                    }
                    b63Var2 = b63Var;
                }
                if (b63Var2 == null) {
                    qc5 qc5Var = this.J1;
                    if (qc5Var.F && qc5Var.k0(sm9Var, obj)) {
                        return bh6.d;
                    }
                    if (obj != null) {
                        boolean z = obj instanceof c34;
                        q68 q68Var = this.B1;
                        if (z) {
                            Object objG = q68Var.g(sm9Var);
                            if (objG == null) {
                                tpd.b(this.B1, sm9Var, obj);
                                break;
                            }
                            if (objG instanceof r68) {
                                r68 r68Var = (r68) objG;
                                Object[] objArr = r68Var.b;
                                long[] jArr = r68Var.a;
                                int length = jArr.length - 2;
                                if (length < 0) {
                                    tpd.b(this.B1, sm9Var, obj);
                                    break;
                                }
                                int i4 = 0;
                                loop0: while (true) {
                                    long j = jArr[i4];
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                                        for (int i6 = 0; i6 < i5; i6++) {
                                            if ((255 & j) < 128 && objArr[(i4 << 3) + i6] == mm5.K1) {
                                                break loop0;
                                            }
                                            j >>= 8;
                                        }
                                        if (i5 == 8) {
                                            if (i4 == length) {
                                                i4++;
                                            }
                                        }
                                        tpd.b(this.B1, sm9Var, obj);
                                        break;
                                    }
                                    if (i4 == length) {
                                        tpd.b(this.B1, sm9Var, obj);
                                        break;
                                    }
                                    i4++;
                                }
                            } else {
                                if (objG != mm5.K1) {
                                    tpd.b(this.B1, sm9Var, obj);
                                    break;
                                }
                            }
                        } else {
                            q68Var.m(sm9Var, mm5.K1);
                        }
                    } else {
                        this.B1.m(sm9Var, mm5.K1);
                    }
                }
                if (b63Var2 != null) {
                    return b63Var2.t(sm9Var, mc5Var, obj);
                }
                this.a.l(this);
                return this.J1.F ? bh6.c : bh6.b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void u(Object obj) {
        Object objG = this.g.g(obj);
        if (objG == null) {
            return;
        }
        boolean z = objG instanceof r68;
        bh6 bh6Var = bh6.d;
        q68 q68Var = this.A1;
        if (!z) {
            sm9 sm9Var = (sm9) objG;
            if (sm9Var.b(obj) == bh6Var) {
                tpd.b(q68Var, obj, sm9Var);
                return;
            }
            return;
        }
        r68 r68Var = (r68) objG;
        Object[] objArr = r68Var.b;
        long[] jArr = r68Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        sm9 sm9Var2 = (sm9) objArr[(i << 3) + i3];
                        if (sm9Var2.b(obj) == bh6Var) {
                            tpd.b(q68Var, obj, sm9Var2);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x005b A[LOOP:0: B:7:0x001c->B:21:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x007b A[SYNTHETIC] */
    public final boolean v(Set set) {
        boolean z = set instanceof uaa;
        q68 q68Var = this.Z;
        q68 q68Var2 = this.g;
        if (z) {
            r68 r68Var = ((uaa) set).a;
            Object[] objArr = r68Var.b;
            long[] jArr = r68Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                loop0: while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                Object obj = objArr[(i << 3) + i3];
                                if (q68Var2.c(obj) || q68Var.c(obj)) {
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 == 8) {
                            if (i != length) {
                                i++;
                            }
                        }
                    } else if (i != length) {
                        i++;
                    }
                }
                return true;
            }
        } else {
            for (Object obj2 : set) {
                if (q68Var2.c(obj2) || q68Var.c(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean w() {
        synchronized (this.d) {
            qv8 qv8Var = this.E1;
            boolean z = false;
            if (qv8Var != null && (qv8Var.h.get() != sv8.e || qv8Var.i != kq7.c())) {
                AtomicReference atomicReference = qv8Var.h;
                sv8 sv8Var = sv8.f;
                sv8 sv8Var2 = sv8.d;
                while (!atomicReference.compareAndSet(sv8Var, sv8Var2) && atomicReference.get() == sv8Var) {
                }
                qv8Var.l.a.a(9);
                return false;
            }
            n();
            try {
                q68 q68Var = this.B1;
                this.B1 = tpd.c();
                try {
                    qc5 qc5Var = this.J1;
                    m5b m5bVar = this.D1;
                    nm8 nm8Var = qc5Var.e.a;
                    if (!nm8Var.g()) {
                        a53.a("Expected applyChanges() to have been called");
                    }
                    if (q68Var.e > 0 || !qc5Var.s.isEmpty()) {
                        qc5Var.P = m5bVar;
                        try {
                            qc5Var.o(q68Var, null);
                            qc5Var.P = null;
                            z = !nm8Var.g();
                        } catch (Throwable th) {
                            qc5Var.P = null;
                            throw th;
                        }
                    }
                    if (!z) {
                        o();
                    }
                    return z;
                } catch (Throwable th2) {
                    this.B1 = q68Var;
                    throw th2;
                }
            } catch (Throwable th3) {
                try {
                    if (!this.e.a.g()) {
                        bn1 bn1Var = this.I1;
                        try {
                            bn1Var.i(this.e, this.J1.E());
                            bn1Var.c();
                        } finally {
                            bn1Var.b();
                        }
                    }
                    throw th3;
                } catch (Throwable th4) {
                    b();
                    throw th4;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x(uaa uaaVar) {
        Object obj;
        while (true) {
            Object obj2 = this.c.get();
            if (obj2 == null || obj2.equals(gwe.a)) {
                obj = uaaVar;
            } else if (obj2 instanceof Set) {
                obj = new Set[]{obj2, uaaVar};
            } else {
                if (!(obj2 instanceof Object[])) {
                    x21.j(this.c, "corrupt pendingModifications: ");
                    return;
                }
                Set[] setArr = (Set[]) obj2;
                int length = setArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(setArr, length + 1);
                objArrCopyOf[length] = uaaVar;
                obj = objArrCopyOf;
            }
            AtomicReference atomicReference = this.c;
            do {
                if (atomicReference.compareAndSet(obj2, obj)) {
                    if (obj2 == null) {
                        synchronized (this.d) {
                            o();
                        }
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c5 A[LOOP:0: B:30:0x0077->B:45:0x00c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c8 A[EDGE_INSN: B:52:0x00c8->B:46:0x00c8 BREAK  A[LOOP:0: B:30:0x0077->B:45:0x00c5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    public final void y(Object obj) {
        sm9 sm9VarC;
        int i;
        boolean z;
        qc5 qc5Var = this.J1;
        if (qc5Var.A <= 0 && (sm9VarC = qc5Var.C()) != null) {
            int i2 = sm9VarC.b | 1;
            sm9VarC.b = i2;
            if ((i2 & 32) == 0) {
                c68 c68Var = sm9VarC.f;
                if (c68Var == null) {
                    c68Var = new c68();
                    sm9VarC.f = c68Var;
                }
                int i3 = sm9VarC.e;
                int iC = c68Var.c(obj);
                if (iC < 0) {
                    iC = ~iC;
                    i = -1;
                } else {
                    i = c68Var.c[iC];
                }
                c68Var.b[iC] = obj;
                c68Var.c[iC] = i3;
                if (i == sm9VarC.e) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            this.H1.t();
            if (z) {
                return;
            }
            if (obj instanceof plb) {
                ((plb) obj).j(1);
            }
            tpd.b(this.g, obj, sm9VarC);
            if (obj instanceof c34) {
                c34 c34Var = (c34) obj;
                b34 b34VarM = c34Var.m();
                q68 q68Var = this.Z;
                tpd.q(q68Var, obj);
                c68 c68Var2 = b34VarM.e;
                Object[] objArr = c68Var2.b;
                long[] jArr = c68Var2.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    while (true) {
                        long j = jArr[i4];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i4 != length) {
                                break;
                                break;
                            }
                            i4++;
                        } else {
                            int i5 = 8;
                            int i6 = 8 - ((~(i4 - length)) >>> 31);
                            int i7 = 0;
                            while (i7 < i6) {
                                if ((j & 255) < 128) {
                                    olb olbVar = (olb) objArr[(i4 << 3) + i7];
                                    if (olbVar instanceof plb) {
                                        ((plb) olbVar).j(1);
                                    }
                                    tpd.b(q68Var, olbVar, obj);
                                }
                                j >>= i5;
                                i7++;
                                i5 = i5;
                            }
                            if (i6 != i5) {
                                break;
                            } else if (i4 != length) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                Object obj2 = b34VarM.f;
                q68 q68Var2 = sm9VarC.g;
                if (q68Var2 == null) {
                    q68Var2 = new q68();
                    sm9VarC.g = q68Var2;
                }
                q68Var2.m(c34Var, obj2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[Catch: all -> 0x004f, LOOP:0: B:11:0x001f->B:23:0x0059, LOOP_END, TryCatch #0 {all -> 0x004f, blocks: (B:4:0x0003, B:6:0x000e, B:8:0x0012, B:11:0x001f, B:13:0x002f, B:15:0x003b, B:17:0x0044, B:20:0x0051, B:23:0x0059, B:24:0x005c), top: B:29:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0061 A[EDGE_INSN: B:31:0x0061->B:25:0x0061 BREAK  A[LOOP:0: B:11:0x001f->B:23:0x0059], SYNTHETIC] */
    public final void z(Object obj) {
        synchronized (this.d) {
            try {
                u(obj);
                Object objG = this.Z.g(obj);
                if (objG != null) {
                    if (objG instanceof r68) {
                        r68 r68Var = (r68) objG;
                        Object[] objArr = r68Var.b;
                        long[] jArr = r68Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i = 0;
                            while (true) {
                                long j = jArr[i];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i != length) {
                                        break;
                                        break;
                                    }
                                    i++;
                                } else {
                                    int i2 = 8 - ((~(i - length)) >>> 31);
                                    for (int i3 = 0; i3 < i2; i3++) {
                                        if ((255 & j) < 128) {
                                            u((c34) objArr[(i << 3) + i3]);
                                        }
                                        j >>= 8;
                                    }
                                    if (i2 != 8) {
                                        break;
                                    } else if (i != length) {
                                        break;
                                    } else {
                                        i++;
                                    }
                                }
                            }
                        }
                    } else {
                        u((c34) objG);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
