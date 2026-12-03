package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.media3.common.ParserException;
import androidx.media3.common.b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cd9 implements eu7, kw4 {
    public static final Map h2;
    public static final b i2;
    public final b20 A1;
    public final q63 B1;
    public final wc9 C1;
    public final wc9 D1;
    public final Handler E1;
    public du7 F1;
    public q16 G1;
    public yc9[] H1;
    public x8a[] I1;
    public bd9[] J1;
    public boolean K1;
    public boolean L1;
    public boolean M1;
    public boolean N1;
    public ny7 O1;
    public jqa P1;
    public long Q1;
    public boolean R1;
    public int S1;
    public boolean U1;
    public boolean V1;
    public boolean W1;
    public final zr2 X;
    public boolean X1;
    public int Y1;
    public final b Z;
    public final ArrayList Z1;
    public final Uri a;
    public boolean a2;
    public final kp3 b;
    public long b2;
    public final ge4 c;
    public long c2;
    public final gj4 d;
    public boolean d2;
    public final de4 e;
    public int e2;
    public final de4 f;
    public boolean f2;
    public final fd9 g;
    public boolean g2;
    public final long y1;
    public final b20 z1;
    public final long Y = 1048576;
    public long T1 = Long.MIN_VALUE;

    static {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        h2 = Collections.unmodifiableMap(map);
        e75 e75Var = new e75();
        e75Var.a = "icy";
        e75Var.o = vy7.l("application/x-icy");
        i2 = new b(e75Var);
    }

    public cd9(Uri uri, kp3 kp3Var, b20 b20Var, ge4 ge4Var, de4 de4Var, gj4 gj4Var, de4 de4Var2, fd9 fd9Var, zr2 zr2Var, b bVar, long j, a18 a18Var) {
        b20 b20Var2;
        this.a = uri;
        this.b = kp3Var;
        this.c = ge4Var;
        this.f = de4Var;
        this.d = gj4Var;
        this.e = de4Var2;
        this.g = fd9Var;
        this.X = zr2Var;
        this.Z = bVar;
        int i = 1;
        if (a18Var != null) {
            b20Var2 = new b20(a18Var);
        } else {
            String strConcat = "ExoPlayer:Loader:".concat("ProgressiveMediaPeriod");
            String str = mmc.a;
            b20Var2 = new b20(new a18(i, Executors.newSingleThreadExecutor(new m63(strConcat, 1)), new s16(13)));
        }
        this.z1 = b20Var2;
        this.A1 = b20Var;
        this.y1 = j;
        this.B1 = new q63();
        this.C1 = new wc9(this, 1);
        this.D1 = new wc9(this, 2);
        this.E1 = mmc.k(null);
        this.J1 = new bd9[0];
        this.I1 = new x8a[0];
        this.H1 = new yc9[0];
        this.Z1 = new ArrayList();
        this.c2 = -9223372036854775807L;
        this.S1 = 1;
    }

    public final void A(zc9 zc9Var, long j, long j2) {
        if (this.Q1 == -9223372036854775807L && this.P1 != null) {
            long jS = s(true);
            long j3 = jS == Long.MIN_VALUE ? 0L : jS + 10000;
            this.Q1 = j3;
            this.g.t(j3, this.P1, this.R1);
        }
        bmb bmbVar = zc9Var.c;
        vd7 vd7Var = new vd7(zc9Var.a, zc9Var.k, j);
        vd7Var.f = bmbVar.c;
        vd7Var.g = bmbVar.d;
        vd7Var.c = j2;
        vd7Var.d = bmbVar.b;
        wd7 wd7Var = new wd7(vd7Var);
        zt7 zt7Var = new zt7(-1, null, mmc.T(zc9Var.j), mmc.T(this.Q1));
        de4 de4Var = this.e;
        de4Var.a(new pu7(de4Var, wd7Var, zt7Var, 0));
        this.f2 = true;
        du7 du7Var = this.F1;
        du7Var.getClass();
        du7Var.k(this);
    }

    public final ibc B(bd9 bd9Var) {
        int length = this.I1.length;
        for (int i = 0; i < length; i++) {
            if (bd9Var.equals(this.J1[i])) {
                return this.I1[i];
            }
        }
        if (this.K1) {
            q8f.B("ProgressiveMediaPeriod", "Extractor added new track (id=" + bd9Var.a + ") after finishing tracks.");
            return new v74();
        }
        x8a x8aVar = new x8a(this.X, this.c, this.f);
        yc9 yc9Var = new yc9(x8aVar);
        x8aVar.f = this;
        int i3 = length + 1;
        bd9[] bd9VarArr = (bd9[]) Arrays.copyOf(this.J1, i3);
        bd9VarArr[length] = bd9Var;
        String str = mmc.a;
        this.J1 = bd9VarArr;
        x8a[] x8aVarArr = (x8a[]) Arrays.copyOf(this.I1, i3);
        x8aVarArr[length] = x8aVar;
        this.I1 = x8aVarArr;
        yc9[] yc9VarArr = (yc9[]) Arrays.copyOf(this.H1, i3);
        yc9VarArr[length] = yc9Var;
        this.H1 = yc9VarArr;
        return yc9Var;
    }

    public final void C(jqa jqaVar) {
        this.P1 = this.G1 == null ? jqaVar : new cl0(-9223372036854775807L);
        this.Q1 = jqaVar.g();
        boolean z = !this.a2 && jqaVar.g() == -9223372036854775807L;
        this.R1 = z;
        this.S1 = z ? 7 : 1;
        if (this.L1) {
            this.g.t(this.Q1, jqaVar, z);
        } else {
            u();
        }
    }

    public final void D() {
        zc9 zc9Var = new zc9(this, this.a, this.b, this.A1, this, this.B1);
        if (this.L1) {
            crf.q(t());
            long j = this.T1;
            if (j == Long.MIN_VALUE) {
                j = this.Q1;
            }
            if (j != -9223372036854775807L && this.c2 > j) {
                this.f2 = true;
                this.c2 = -9223372036854775807L;
                return;
            }
            jqa jqaVar = this.P1;
            jqaVar.getClass();
            long j2 = jqaVar.e(this.c2).a.b;
            long j3 = this.c2;
            zc9Var.g.a = j2;
            zc9Var.j = j3;
            zc9Var.i = true;
            zc9Var.m = false;
            for (x8a x8aVar : this.I1) {
                x8aVar.t = this.c2;
            }
            this.c2 = -9223372036854775807L;
        }
        this.e2 = k();
        int iO = this.d.o(this.S1);
        b20 b20Var = this.z1;
        b20Var.getClass();
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        b20Var.c = null;
        zd7 zd7Var = new zd7(b20Var, looperMyLooper, zc9Var, this, iO, SystemClock.elapsedRealtime());
        crf.q(((zd7) b20Var.b) == null);
        b20Var.b = zd7Var;
        zd7Var.b();
    }

    public final boolean E() {
        return this.V1 || t();
    }

    @Override // defpackage.eu7
    public final long a(long j) {
        this.T1 = j;
        for (x8a x8aVar : this.I1) {
            x8aVar.s(j);
        }
        return j;
    }

    public final void b() {
        crf.q(this.L1);
        this.O1.getClass();
        this.P1.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:114:0x021a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    @Override // defpackage.eu7
    public final long c(mu4[] mu4VarArr, boolean[] zArr, y8a[] y8aVarArr, boolean[] zArr2, long j) {
        ?? r13;
        boolean z;
        ArrayList arrayList;
        byte[] bArr;
        boolean[] zArr3;
        mu4 mu4Var;
        Object obj;
        Object obj2;
        mu4[] mu4VarArr2 = mu4VarArr;
        long jH = j;
        b();
        ny7 ny7Var = this.O1;
        gbc gbcVar = (gbc) ny7Var.a;
        up9 up9Var = gbcVar.b;
        boolean[] zArr4 = (boolean[]) ny7Var.c;
        int i = this.Y1;
        int i3 = 0;
        while (true) {
            r13 = 1;
            if (i3 >= mu4VarArr2.length) {
                z = false;
                break;
            }
            mu4 mu4Var2 = mu4VarArr2[i3];
            if (mu4Var2 != null) {
                int iIndexOf = up9Var.indexOf(mu4Var2.a());
                if (iIndexOf < 0) {
                    iIndexOf = -1;
                }
                if (Objects.equals(gbcVar.a(iIndexOf).d[0].p, "application/x-itut-t35")) {
                    z = true;
                    break;
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            int length = mu4VarArr2.length;
            arrayList = this.Z1;
            if (i4 >= length) {
                break;
            }
            ?? r14 = y8aVarArr[i4];
            if (r14 != 0) {
                if (mu4VarArr2[i4] == null || !zArr[i4]) {
                    obj2 = null;
                } else if (z) {
                    obj2 = null;
                    if (r14 instanceof jx7) {
                    }
                }
                if (r14 instanceof jx7) {
                    jx7 jx7Var = (jx7) r14;
                    arrayList.remove(jx7Var);
                    int i5 = jx7Var.a.a;
                    crf.q(zArr4[i5]);
                    this.Y1--;
                    zArr4[i5] = false;
                    int i6 = jx7Var.b.a;
                    crf.q(zArr4[i6]);
                    this.Y1--;
                    zArr4[i6] = false;
                } else {
                    int i7 = ((ad9) r14).a;
                    crf.q(zArr4[i7]);
                    this.Y1--;
                    zArr4[i7] = false;
                }
                y8aVarArr[i4] = obj2;
            }
            i4++;
        }
        byte[] bArr2 = null;
        boolean z2 = !this.U1 ? jH == 0 || this.N1 : i != 0;
        int i8 = 0;
        boolean z3 = false;
        while (i8 < mu4VarArr2.length) {
            if (y8aVarArr[i8] != 0 || (mu4Var = mu4VarArr2[i8]) == null) {
                zArr3 = zArr4;
                gbcVar = gbcVar;
                up9Var = up9Var;
            } else {
                crf.q(mu4Var.length() == r13 ? r13 : 0);
                crf.q(mu4Var.e(0) == 0 ? r13 : 0);
                int iIndexOf2 = up9Var.indexOf(mu4Var.a());
                if (iIndexOf2 < 0) {
                    iIndexOf2 = -1;
                }
                crf.q(!zArr4[iIndexOf2]);
                boolean z4 = r13;
                this.Y1++;
                zArr4[iIndexOf2] = z4;
                z3 |= mu4Var.h().v;
                ad9 ad9Var = new ad9(this, iIndexOf2, mu4Var.h().v);
                zArr3 = zArr4;
                if (Build.VERSION.SDK_INT < 37 || z || !vy7.k(mu4Var.h().p)) {
                    obj = ad9Var;
                    break;
                }
                int i9 = 0;
                while (true) {
                    if (i9 >= gbcVar.a) {
                        obj = ad9Var;
                        break;
                    }
                    if (bu2.f(gbcVar.a(i9).d[0])) {
                        crf.q(!zArr3[i9]);
                        this.Y1++;
                        zArr3[i9] = z4;
                        jx7 jx7Var2 = new jx7(ad9Var, new ad9(this, i9, false), mu4Var.h());
                        arrayList.add(jx7Var2);
                        obj = jx7Var2;
                        break;
                    }
                    i9++;
                }
                y8aVarArr[i8] = obj;
                zArr2[i8] = z4;
                if (!z2) {
                    x8a x8aVar = this.I1[iIndexOf2];
                    z2 = (x8aVar.q + x8aVar.s == 0 || x8aVar.r(jH, z4)) ? false : true;
                }
            }
            i8++;
            mu4VarArr2 = mu4VarArr;
            zArr4 = zArr3;
            gbcVar = gbcVar;
            up9Var = up9Var;
            r13 = 1;
        }
        if (this.W1 || !this.U1) {
            this.W1 = z3;
        }
        if (this.Y1 == 0) {
            this.d2 = false;
            this.V1 = false;
            this.W1 = false;
            b20 b20Var = this.z1;
            if (b20Var.O()) {
                for (x8a x8aVar2 : this.I1) {
                    x8aVar2.i();
                }
                zd7 zd7Var = (zd7) b20Var.b;
                zd7Var.getClass();
                zd7Var.a(false);
            } else {
                boolean z5 = false;
                this.f2 = false;
                x8a[] x8aVarArr = this.I1;
                int length2 = x8aVarArr.length;
                int i10 = 0;
                while (i10 < length2) {
                    x8aVarArr[i10].p(z5);
                    i10++;
                    z5 = false;
                }
            }
        } else if (z2) {
            jH = h(jH);
            int i11 = 0;
            while (i11 < y8aVarArr.length) {
                ?? r1 = y8aVarArr[i11];
                if (r1 != 0) {
                    zArr2[i11] = true;
                    if (r1 instanceof jx7) {
                        jx7 jx7Var3 = (jx7) r1;
                        jx7Var3.e.clear();
                        bArr = bArr2;
                        jx7Var3.g = bArr;
                        jx7Var3.X = -9223372036854775807L;
                        jx7Var3.Y = false;
                        jx7Var3.Z = false;
                        jx7Var3.d.m();
                    } else {
                        bArr = bArr2;
                    }
                } else {
                    bArr = bArr2;
                }
                i11++;
                bArr2 = bArr;
            }
        }
        this.U1 = true;
        return jH;
    }

    @Override // defpackage.eu7
    public final void d() {
        this.X1 = true;
    }

    @Override // defpackage.yua
    public final long e() {
        return q();
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00b5 A[RETURN] */
    @Override // defpackage.eu7
    public final long f(long j, kqa kqaVar) {
        b();
        if (!this.P1.b()) {
            return 0L;
        }
        iqa iqaVarE = this.P1.e(j);
        long j2 = iqaVarE.a.a;
        long j3 = iqaVarE.b.a;
        long j4 = kqaVar.b;
        long j5 = kqaVar.a;
        if (j5 == 0 && j4 == 0) {
            return j;
        }
        String str = mmc.a;
        long j6 = j - j5;
        long j7 = Long.MAX_VALUE;
        long j8 = (((j5 ^ j) > 0L ? 1 : ((j5 ^ j) == 0L ? 0 : -1)) >= 0) | (((j ^ j6) > 0L ? 1 : ((j ^ j6) == 0L ? 0 : -1)) >= 0) ? j6 : ((j6 >>> 63) ^ 1) + Long.MAX_VALUE;
        if ((j8 == Long.MIN_VALUE && j6 != Long.MIN_VALUE) || (j8 == Long.MAX_VALUE && j6 != Long.MAX_VALUE)) {
            j8 = Long.MIN_VALUE;
        }
        long jF = x9f.f(j, j4);
        if ((jF != Long.MIN_VALUE || j + j4 == Long.MIN_VALUE) && (jF != Long.MAX_VALUE || j4 + j == Long.MAX_VALUE)) {
            j7 = jF;
        }
        boolean z = j8 <= j2 && j2 <= j7;
        boolean z2 = j8 <= j3 && j3 <= j7;
        if (z && z2) {
            if (Math.abs(j2 - j) <= Math.abs(j3 - j)) {
                return j2;
            }
            return j3;
        }
        if (!z) {
            if (z2) {
                return j3;
            }
            return j8;
        }
        return j2;
    }

    @Override // defpackage.eu7
    public final void g() throws IOException {
        int iO = this.d.o(this.S1);
        b20 b20Var = this.z1;
        IOException iOException = (IOException) b20Var.c;
        if (iOException != null) {
            throw iOException;
        }
        zd7 zd7Var = (zd7) b20Var.b;
        if (zd7Var != null) {
            if (iO == Integer.MIN_VALUE) {
                iO = zd7Var.a;
            }
            IOException iOException2 = zd7Var.e;
            if (iOException2 != null && zd7Var.f > iO) {
                throw iOException2;
            }
        }
        if (this.f2 && !this.L1) {
            throw ParserException.a(null, "Loading finished before preparation is complete.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d6 A[LOOP:2: B:60:0x00d4->B:61:0x00d6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f5 A[LOOP:3: B:65:0x00f3->B:66:0x00f5, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:59:0x00d0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x00eb, please report this as an issue */
    @Override // defpackage.eu7
    public final long h(long j) {
        int i;
        int i3;
        long j2;
        int i4;
        ArrayList arrayList = this.Z1;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            jx7 jx7Var = (jx7) obj;
            jx7Var.e.clear();
            jx7Var.g = null;
            jx7Var.X = -9223372036854775807L;
            jx7Var.Y = false;
            jx7Var.Z = false;
            jx7Var.d.m();
        }
        b();
        boolean[] zArr = (boolean[]) this.O1.b;
        if (!this.P1.b()) {
            j = 0;
        }
        this.V1 = false;
        boolean z = this.b2 == j;
        this.b2 = j;
        if (t()) {
            this.c2 = j;
            return j;
        }
        if (this.S1 == 7 || !(this.f2 || this.z1.O())) {
            this.d2 = false;
            this.c2 = j;
            this.f2 = false;
            this.W1 = false;
            if (this.z1.O()) {
                this.z1.c = null;
                for (x8a x8aVar : this.I1) {
                    x8aVar.p(false);
                }
                break;
            }
            for (x8a x8aVar2 : this.I1) {
                x8aVar2.i();
            }
            zd7 zd7Var = (zd7) this.z1.b;
            zd7Var.getClass();
            zd7Var.a(false);
            return j;
        }
        int length = this.I1.length;
        for (int i6 = 0; i6 < length; i6++) {
            x8a x8aVar3 = this.I1[i6];
            if (!this.H1[i6].d.get()) {
                if (this.N1) {
                    x8aVar3.q(x8aVar3.q);
                } else {
                    synchronized (x8aVar3) {
                        j2 = x8aVar3.p == 0 ? Long.MIN_VALUE : x8aVar3.n[x8aVar3.r];
                    }
                    if (j2 != Long.MIN_VALUE && j <= j2 && (i4 = x8aVar3.q) == 0 && z) {
                        x8aVar3.q(i4);
                    } else if (!x8aVar3.r(j, this.f2) && (zArr[i6] || !this.M1)) {
                        this.d2 = false;
                        this.c2 = j;
                        this.f2 = false;
                        this.W1 = false;
                        if (this.z1.O()) {
                            this.z1.c = null;
                            while (i < r0) {
                                x8aVar.p(false);
                            }
                            break;
                            break;
                        }
                        while (i3 < r1) {
                            x8aVar2.i();
                        }
                        zd7 zd7Var2 = (zd7) this.z1.b;
                        zd7Var2.getClass();
                        zd7Var2.a(false);
                        return j;
                    }
                }
            }
        }
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    @Override // defpackage.eu7
    public final void i(long j) {
        long jH;
        long j2;
        int i;
        if (this.N1) {
            return;
        }
        b();
        if (t()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.O1.c;
        int length = this.I1.length;
        int i3 = 0;
        while (i3 < length) {
            x8a x8aVar = this.I1[i3];
            boolean z = zArr[i3];
            pt4 pt4Var = x8aVar.a;
            synchronized (x8aVar) {
                try {
                    int i4 = x8aVar.p;
                    jH = -1;
                    if (i4 != 0) {
                        long[] jArr = x8aVar.n;
                        int i5 = x8aVar.r;
                        if (j < jArr[i5]) {
                            j2 = j;
                        } else {
                            j2 = j;
                            int iJ = x8aVar.j(i5, (!z || (i = x8aVar.s) == i4) ? i4 : i + 1, j2, false);
                            if (iJ != -1) {
                                jH = x8aVar.h(iJ);
                            }
                        }
                    } else {
                        j2 = j;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            pt4Var.a(jH);
            i3++;
            j = j2;
        }
    }

    @Override // defpackage.yua
    public final boolean j() {
        boolean z;
        if (this.f2 || !this.z1.O()) {
            return false;
        }
        q63 q63Var = this.B1;
        synchronized (q63Var) {
            z = q63Var.b;
        }
        return z;
    }

    public final int k() {
        int i = 0;
        for (x8a x8aVar : this.I1) {
            i += x8aVar.q + x8aVar.p;
        }
        return i;
    }

    @Override // defpackage.eu7
    public final long l() {
        if (!this.X1 && this.W1) {
            this.W1 = false;
            return this.b2;
        }
        if (!this.V1) {
            return -9223372036854775807L;
        }
        if (!this.f2 && k() <= this.e2) {
            return -9223372036854775807L;
        }
        this.V1 = false;
        return this.b2;
    }

    @Override // defpackage.eu7
    public final void m(du7 du7Var, long j) {
        this.F1 = du7Var;
        b bVar = this.Z;
        if (bVar == null) {
            this.B1.e();
            D();
        } else {
            v(0, 3).g(bVar);
            C(new h76(-9223372036854775807L, new long[]{0}, new long[]{0}));
            n();
            this.c2 = j;
        }
    }

    @Override // defpackage.kw4
    public final void n() {
        this.K1 = true;
        this.E1.post(this.C1);
    }

    @Override // defpackage.eu7
    public final gbc o() {
        b();
        return (gbc) this.O1.a;
    }

    @Override // defpackage.yua
    public final boolean p(ge7 ge7Var) {
        if (this.f2) {
            return false;
        }
        b20 b20Var = this.z1;
        if (((IOException) b20Var.c) != null || this.d2) {
            return false;
        }
        if ((this.L1 || this.Z != null) && this.Y1 == 0) {
            return false;
        }
        boolean zE = this.B1.e();
        if (b20Var.O()) {
            return zE;
        }
        D();
        return true;
    }

    @Override // defpackage.yua
    public final long q() {
        long jS;
        boolean z;
        long j;
        b();
        if (this.f2 || this.Y1 == 0) {
            return Long.MIN_VALUE;
        }
        if (t()) {
            return this.c2;
        }
        if (this.M1) {
            int length = this.I1.length;
            jS = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                ny7 ny7Var = this.O1;
                if (((boolean[]) ny7Var.b)[i] && ((boolean[]) ny7Var.c)[i]) {
                    x8a x8aVar = this.I1[i];
                    synchronized (x8aVar) {
                        z = x8aVar.z;
                    }
                    if (z) {
                        continue;
                    } else {
                        x8a x8aVar2 = this.I1[i];
                        synchronized (x8aVar2) {
                            j = x8aVar2.w;
                        }
                        jS = Math.min(jS, j);
                    }
                }
            }
        } else {
            jS = Long.MAX_VALUE;
        }
        if (jS == Long.MAX_VALUE) {
            jS = s(false);
        }
        return jS == Long.MIN_VALUE ? this.b2 : jS;
    }

    @Override // defpackage.yua
    public final void r(long j) {
        boolean z;
        if (this.Y1 <= 0 || t()) {
            return;
        }
        boolean z2 = false;
        if (this.T1 != Long.MIN_VALUE) {
            b();
            boolean z3 = true;
            int i = 0;
            while (true) {
                x8a[] x8aVarArr = this.I1;
                if (i >= x8aVarArr.length) {
                    break;
                }
                ny7 ny7Var = this.O1;
                if (((boolean[]) ny7Var.c)[i] && (((boolean[]) ny7Var.b)[i] || !this.M1)) {
                    x8a x8aVar = x8aVarArr[i];
                    synchronized (x8aVar) {
                        z = x8aVar.x != -1;
                    }
                    z3 &= z;
                }
                i++;
            }
            z2 = z3;
        }
        if (z2) {
            this.f2 = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x001c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public final long s(boolean z) {
        x8a x8aVar;
        long jMax = Long.MIN_VALUE;
        for (int i = 0; i < this.I1.length; i++) {
            if (z) {
                x8aVar = this.I1[i];
                synchronized (x8aVar) {
                    jMax = Math.max(jMax, x8aVar.w);
                }
            } else {
                ny7 ny7Var = this.O1;
                ny7Var.getClass();
                if (((boolean[]) ny7Var.c)[i]) {
                    x8aVar = this.I1[i];
                    synchronized (x8aVar) {
                    }
                    jMax = Math.max(jMax, x8aVar.w);
                } else {
                    continue;
                }
            }
        }
        return jMax;
    }

    public final boolean t() {
        return this.c2 != -9223372036854775807L;
    }

    public final void u() {
        long j;
        char c;
        if (this.g2 || this.L1 || !this.K1 || this.P1 == null) {
            return;
        }
        for (x8a x8aVar : this.I1) {
            if (x8aVar.l() == null) {
                return;
            }
        }
        this.B1.d();
        int length = this.I1.length;
        int i = -1;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            char c2 = 1;
            if (i3 >= length) {
                break;
            }
            b bVarL = this.I1[i3].l();
            bVarL.getClass();
            int iG = vy7.g(bVarL.p);
            if (iG == 1) {
                c = 3;
            } else if (iG == 2) {
                c = 4;
            } else if (iG != 3) {
                c = iG != 4 ? (char) 0 : (char) 2;
            } else {
                c = 1;
            }
            if (i == 1) {
                c2 = 3;
            } else if (i == 2) {
                c2 = 4;
            } else if (i != 3) {
                c2 = i != 4 ? (char) 0 : (char) 2;
            }
            if (c > c2) {
                i4 = i3;
                i = iG;
            }
            i3++;
        }
        fbc[] fbcVarArr = new fbc[length];
        boolean[] zArr = new boolean[length];
        int i5 = 0;
        while (true) {
            j = this.y1;
            if (i5 >= length) {
                break;
            }
            b bVarL2 = this.I1[i5].l();
            bVarL2.getClass();
            String str = bVarL2.p;
            boolean zH = vy7.h(str);
            boolean z = zH || vy7.k(str);
            zArr[i5] = z;
            this.M1 |= z;
            this.N1 = j != -9223372036854775807L && length == 1 && vy7.i(str);
            q16 q16Var = this.G1;
            if (q16Var != null) {
                int i6 = q16Var.a;
                if (zH || this.J1[i5].b) {
                    zx7 zx7Var = bVarL2.m;
                    zx7 zx7Var2 = zx7Var == null ? new zx7(q16Var) : zx7Var.a(q16Var);
                    e75 e75VarA = bVarL2.a();
                    e75VarA.l = zx7Var2;
                    bVarL2 = new b(e75VarA);
                }
                if (zH && bVarL2.i == -1 && bVarL2.j == -1 && i6 != -1) {
                    e75 e75VarA2 = bVarL2.a();
                    e75VarA2.i = i6;
                    bVarL2 = new b(e75VarA2);
                }
            }
            int iD = this.c.d(bVarL2);
            e75 e75VarA3 = bVarL2.a();
            e75VarA3.S = iD;
            b bVar = new b(e75VarA3);
            if (i5 != i4) {
                e75 e75VarA4 = bVar.a();
                e75VarA4.m = Integer.toString(i4);
                bVar = new b(e75VarA4);
            }
            fbcVarArr[i5] = new fbc(Integer.toString(i5), bVar);
            this.I1[i5].s(this.T1);
            i5++;
        }
        gbc gbcVar = new gbc(fbcVarArr);
        ny7 ny7Var = new ny7();
        ny7Var.a = gbcVar;
        ny7Var.b = zArr;
        int i7 = gbcVar.a;
        ny7Var.c = new boolean[i7];
        ny7Var.d = new boolean[i7];
        this.O1 = ny7Var;
        if (this.N1 && this.Q1 == -9223372036854775807L) {
            this.Q1 = j;
            this.P1 = new xc9(this, this.P1);
        }
        this.g.t(this.Q1, this.P1, this.R1);
        this.L1 = true;
        du7 du7Var = this.F1;
        du7Var.getClass();
        du7Var.b(this);
    }

    @Override // defpackage.kw4
    public final ibc v(int i, int i3) {
        return B(new bd9(i, false));
    }

    public final void w(int i) {
        b();
        ny7 ny7Var = this.O1;
        boolean[] zArr = (boolean[]) ny7Var.d;
        if (zArr[i]) {
            return;
        }
        b bVar = ((gbc) ny7Var.a).a(i).d[0];
        zt7 zt7Var = new zt7(vy7.g(bVar.p), bVar, mmc.T(this.b2), -9223372036854775807L);
        de4 de4Var = this.e;
        de4Var.a(new q00(12, de4Var, zt7Var));
        zArr[i] = true;
    }

    public final void x(int i) {
        b();
        if (this.d2) {
            if ((!this.M1 || ((boolean[]) this.O1.b)[i]) && !this.I1[i].m(false)) {
                this.c2 = 0L;
                this.d2 = false;
                this.V1 = true;
                this.b2 = 0L;
                this.e2 = 0;
                for (x8a x8aVar : this.I1) {
                    x8aVar.p(false);
                }
                du7 du7Var = this.F1;
                du7Var.getClass();
                du7Var.k(this);
            }
        }
    }

    @Override // defpackage.kw4
    public final void y(jqa jqaVar) {
        this.E1.post(new dn7(19, this, jqaVar));
    }

    public final void z(zc9 zc9Var, long j, long j2, boolean z) {
        bmb bmbVar = zc9Var.c;
        vd7 vd7Var = new vd7(zc9Var.a, zc9Var.k, j);
        vd7Var.f = bmbVar.c;
        vd7Var.g = bmbVar.d;
        vd7Var.c = j2;
        vd7Var.d = bmbVar.b;
        wd7 wd7Var = new wd7(vd7Var);
        zt7 zt7Var = new zt7(-1, null, mmc.T(zc9Var.j), mmc.T(this.Q1));
        de4 de4Var = this.e;
        de4Var.a(new pu7(de4Var, wd7Var, zt7Var, 1));
        if (z) {
            return;
        }
        for (x8a x8aVar : this.I1) {
            x8aVar.p(false);
        }
        if (this.Y1 > 0) {
            du7 du7Var = this.F1;
            du7Var.getClass();
            du7Var.k(this);
        }
    }
}
