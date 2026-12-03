package com.bumptech.glide.load.engine;

import android.os.SystemClock;
import android.util.Log;
import defpackage.b84;
import defpackage.ca9;
import defpackage.chb;
import defpackage.di7;
import defpackage.dp4;
import defpackage.ep3;
import defpackage.fu9;
import defpackage.gu9;
import defpackage.h61;
import defpackage.h86;
import defpackage.ha4;
import defpackage.hh3;
import defpackage.ie0;
import defpackage.ih1;
import defpackage.lo3;
import defpackage.lu9;
import defpackage.ms4;
import defpackage.of5;
import defpackage.op4;
import defpackage.oq3;
import defpackage.pm8;
import defpackage.qp4;
import defpackage.qw4;
import defpackage.r59;
import defpackage.r9;
import defpackage.rp4;
import defpackage.rq6;
import defpackage.sp4;
import defpackage.the;
import defpackage.tm8;
import defpackage.vo3;
import defpackage.vq3;
import defpackage.wo3;
import defpackage.xd7;
import defpackage.xh7;
import defpackage.xo3;
import defpackage.zr2;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements wo3, Runnable, Comparable, qw4 {
    public int A1;
    public b84 B1;
    public tm8 C1;
    public qp4 D1;
    public int E1;
    public long F1;
    public Object G1;
    public Thread H1;
    public rq6 I1;
    public rq6 J1;
    public Object K1;
    public vo3 L1;
    public volatile xo3 M1;
    public volatile boolean N1;
    public volatile boolean O1;
    public boolean P1;
    public int Q1;
    public int R1;
    public int S1;
    public of5 X;
    public rq6 Y;
    public ca9 Z;
    public final dp4 d;
    public final r59 e;
    public rp4 y1;
    public int z1;
    public final vq3 a = new vq3();
    public final ArrayList b = new ArrayList();
    public final r9 c = new r9();
    public final zr2 f = new zr2(8, false);
    public final ie0 g = new ie0();

    public a(dp4 dp4Var, zr2 zr2Var) {
        this.d = dp4Var;
        this.e = zr2Var;
    }

    @Override // defpackage.wo3
    public final void a(rq6 rq6Var, Object obj, vo3 vo3Var, int i, rq6 rq6Var2) {
        this.I1 = rq6Var;
        this.K1 = obj;
        this.L1 = vo3Var;
        this.S1 = i;
        this.J1 = rq6Var2;
        this.P1 = rq6Var != this.a.a().get(0);
        if (Thread.currentThread() == this.H1) {
            f();
            return;
        }
        this.R1 = 3;
        qp4 qp4Var = this.D1;
        (qp4Var.z1 ? qp4Var.X : qp4Var.g).execute(this);
    }

    @Override // defpackage.wo3
    public final void b(rq6 rq6Var, Exception exc, vo3 vo3Var, int i) {
        vo3Var.b();
        GlideException glideException = new GlideException("Fetching data failed", Collections.singletonList(exc));
        Class clsA = vo3Var.a();
        glideException.b = rq6Var;
        glideException.c = i;
        glideException.d = clsA;
        this.b.add(glideException);
        if (Thread.currentThread() == this.H1) {
            l();
            return;
        }
        this.R1 = 2;
        qp4 qp4Var = this.D1;
        (qp4Var.z1 ? qp4Var.X : qp4Var.g).execute(this);
    }

    public final fu9 c(vo3 vo3Var, Object obj, int i) {
        if (obj == null) {
            vo3Var.b();
            return null;
        }
        try {
            int i2 = di7.b;
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            fu9 fu9VarE = e(i, obj);
            if (Log.isLoggable("DecodeJob", 2)) {
                i(jElapsedRealtimeNanos, "Decoded result " + fu9VarE, null);
            }
            return fu9VarE;
        } finally {
            vo3Var.b();
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        a aVar = (a) obj;
        int iOrdinal = this.Z.ordinal() - aVar.Z.ordinal();
        return iOrdinal == 0 ? this.E1 - aVar.E1 : iOrdinal;
    }

    @Override // defpackage.qw4
    public final r9 d() {
        return this.c;
    }

    public final fu9 e(int i, Object obj) {
        Class<?> cls = obj.getClass();
        vq3 vq3Var = this.a;
        xd7 xd7VarC = vq3Var.c(cls);
        tm8 tm8Var = this.C1;
        boolean z = i == 4 || vq3Var.r;
        pm8 pm8Var = ha4.i;
        Boolean bool = (Boolean) tm8Var.c(pm8Var);
        if (bool == null || (bool.booleanValue() && !z)) {
            tm8Var = new tm8();
            h61 h61Var = this.C1.b;
            h61 h61Var2 = tm8Var.b;
            h61Var2.g(h61Var);
            h61Var2.put(pm8Var, Boolean.valueOf(z));
        }
        tm8 tm8Var2 = tm8Var;
        ep3 ep3VarG = this.X.a().g(obj);
        try {
            return xd7VarC.a(this.z1, this.A1, ep3VarG, tm8Var2, new the(this, i, 3));
        } finally {
            ep3VarG.b();
        }
    }

    public final void f() {
        fu9 fu9VarC;
        boolean zC;
        if (Log.isLoggable("DecodeJob", 2)) {
            i(this.F1, "Retrieved data", "data: " + this.K1 + ", cache key: " + this.I1 + ", fetcher: " + this.L1);
        }
        xh7 xh7Var = null;
        try {
            fu9VarC = c(this.L1, this.K1, this.S1);
        } catch (GlideException e) {
            rq6 rq6Var = this.J1;
            int i = this.S1;
            e.b = rq6Var;
            e.c = i;
            e.d = null;
            this.b.add(e);
            fu9VarC = null;
        }
        if (fu9VarC == null) {
            l();
            return;
        }
        int i2 = this.S1;
        if (fu9VarC instanceof h86) {
            ((h86) fu9VarC).b();
        }
        int i3 = 1;
        if (((xh7) this.f.d) != null) {
            xh7Var = (xh7) xh7.e.f();
            xh7Var.d = false;
            xh7Var.c = true;
            xh7Var.b = fu9VarC;
            fu9VarC = xh7Var;
        }
        n();
        qp4 qp4Var = this.D1;
        synchronized (qp4Var) {
            qp4Var.A1 = fu9VarC;
            qp4Var.B1 = i2;
        }
        synchronized (qp4Var) {
            try {
                qp4Var.b.a();
                if (qp4Var.H1) {
                    qp4Var.A1.c();
                    qp4Var.f();
                } else {
                    if (qp4Var.a.a.isEmpty()) {
                        throw new IllegalStateException("Received a resource without any callbacks to notify");
                    }
                    if (qp4Var.C1) {
                        throw new IllegalStateException("Already have resource");
                    }
                    qp4Var.F1 = new sp4(qp4Var.A1, qp4Var.y1, true, qp4Var.Z, qp4Var.c);
                    qp4Var.C1 = true;
                    ArrayList arrayList = new ArrayList(qp4Var.a.a);
                    qp4Var.c(arrayList.size() + 1);
                    qp4Var.e.d(qp4Var, qp4Var.Z, qp4Var.F1);
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        op4 op4Var = (op4) obj;
                        op4Var.b.execute(new b(qp4Var, op4Var.a, i3));
                    }
                    qp4Var.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.Q1 = 5;
        try {
            zr2 zr2Var = this.f;
            if (((xh7) zr2Var.d) != null) {
                try {
                    this.d.a().j((rq6) zr2Var.b, new zr2(7, (lu9) zr2Var.c, (xh7) zr2Var.d, this.C1));
                    ((xh7) zr2Var.d).b();
                } catch (Throwable th2) {
                    ((xh7) zr2Var.d).b();
                    throw th2;
                }
            }
            if (xh7Var != null) {
                xh7Var.b();
            }
            ie0 ie0Var = this.g;
            synchronized (ie0Var) {
                ie0Var.b = true;
                zC = ie0Var.c();
            }
            if (zC) {
                k();
            }
        } catch (Throwable th3) {
            if (xh7Var == null) {
                throw th3;
            }
            xh7Var.b();
            throw th3;
        }
    }

    public final xo3 g() {
        int iB = hh3.B(this.Q1);
        vq3 vq3Var = this.a;
        if (iB == 1) {
            return new gu9(vq3Var, this);
        }
        if (iB == 2) {
            return new lo3(vq3Var.a(), vq3Var, this);
        }
        if (iB == 3) {
            return new chb(vq3Var, this);
        }
        if (iB == 5) {
            return null;
        }
        oq3.j("Unrecognized stage: ".concat(ih1.A(this.Q1)));
        return null;
    }

    public final int h(int i) {
        int iB = hh3.B(i);
        boolean z = false;
        if (iB == 0) {
            switch (this.B1.a) {
                case 0:
                case 1:
                    break;
                default:
                    z = true;
                    break;
            }
            if (z) {
                return 2;
            }
            return h(2);
        }
        if (iB != 1) {
            if (iB == 2) {
                return 4;
            }
            if (iB == 3 || iB == 5) {
                return 6;
            }
            oq3.n("Unrecognized stage: ".concat(ih1.A(i)));
            return 0;
        }
        switch (this.B1.a) {
            case 0:
                break;
            case 1:
            default:
                z = true;
                break;
        }
        if (z) {
            return 3;
        }
        return h(3);
    }

    public final void i(long j, String str, String str2) {
        StringBuilder sbL = ih1.l(str, " in ");
        sbL.append(di7.a(j));
        sbL.append(", load key: ");
        sbL.append(this.y1);
        sbL.append(str2 != null ? ", ".concat(str2) : "");
        sbL.append(", thread: ");
        sbL.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sbL.toString());
    }

    public final void j() {
        boolean zC;
        n();
        GlideException glideException = new GlideException("Failed to load resource", new ArrayList(this.b));
        qp4 qp4Var = this.D1;
        synchronized (qp4Var) {
            qp4Var.D1 = glideException;
        }
        synchronized (qp4Var) {
            try {
                qp4Var.b.a();
                if (qp4Var.H1) {
                    qp4Var.f();
                } else {
                    if (qp4Var.a.a.isEmpty()) {
                        throw new IllegalStateException("Received an exception without any callbacks to notify");
                    }
                    if (qp4Var.E1) {
                        throw new IllegalStateException("Already failed once");
                    }
                    qp4Var.E1 = true;
                    rp4 rp4Var = qp4Var.Z;
                    ArrayList arrayList = new ArrayList(qp4Var.a.a);
                    qp4Var.c(arrayList.size() + 1);
                    qp4Var.e.d(qp4Var, rp4Var, null);
                    int size = arrayList.size();
                    int i = 0;
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        op4 op4Var = (op4) obj;
                        op4Var.b.execute(new b(qp4Var, op4Var.a, i));
                    }
                    qp4Var.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ie0 ie0Var = this.g;
        synchronized (ie0Var) {
            ie0Var.c = true;
            zC = ie0Var.c();
        }
        if (zC) {
            k();
        }
    }

    public final void k() {
        ie0 ie0Var = this.g;
        synchronized (ie0Var) {
            ie0Var.b = false;
            ie0Var.a = false;
            ie0Var.c = false;
        }
        zr2 zr2Var = this.f;
        zr2Var.b = null;
        zr2Var.c = null;
        zr2Var.d = null;
        vq3 vq3Var = this.a;
        vq3Var.c = null;
        vq3Var.d = null;
        vq3Var.n = null;
        vq3Var.g = null;
        vq3Var.k = null;
        vq3Var.i = null;
        vq3Var.o = null;
        vq3Var.j = null;
        vq3Var.p = null;
        vq3Var.a.clear();
        vq3Var.l = false;
        vq3Var.b.clear();
        vq3Var.m = false;
        this.N1 = false;
        this.X = null;
        this.Y = null;
        this.C1 = null;
        this.Z = null;
        this.y1 = null;
        this.D1 = null;
        this.Q1 = 0;
        this.M1 = null;
        this.H1 = null;
        this.I1 = null;
        this.K1 = null;
        this.S1 = 0;
        this.L1 = null;
        this.F1 = 0L;
        this.O1 = false;
        this.G1 = null;
        this.b.clear();
        this.e.b(this);
    }

    public final void l() {
        this.H1 = Thread.currentThread();
        int i = di7.b;
        this.F1 = SystemClock.elapsedRealtimeNanos();
        boolean zC = false;
        while (!this.O1 && this.M1 != null && !(zC = this.M1.c())) {
            this.Q1 = h(this.Q1);
            this.M1 = g();
            if (this.Q1 == 4) {
                this.R1 = 2;
                qp4 qp4Var = this.D1;
                (qp4Var.z1 ? qp4Var.X : qp4Var.g).execute(this);
                return;
            }
        }
        if ((this.Q1 == 6 || this.O1) && !zC) {
            j();
        }
    }

    public final void m() {
        String str;
        int iB = hh3.B(this.R1);
        if (iB == 0) {
            this.Q1 = h(1);
            this.M1 = g();
            l();
        } else {
            if (iB == 1) {
                l();
                return;
            }
            if (iB == 2) {
                f();
                return;
            }
            int i = this.R1;
            if (i == 1) {
                str = "INITIALIZE";
            } else if (i != 2) {
                str = i != 3 ? "null" : "DECODE_DATA";
            } else {
                str = "SWITCH_TO_SOURCE_SERVICE";
            }
            oq3.j("Unrecognized run reason: ".concat(str));
        }
    }

    public final void n() {
        this.c.a();
        if (this.N1) {
            ms4.k("Already notified", this.b.isEmpty() ? null : (Throwable) ih1.f(1, this.b));
        } else {
            this.N1 = true;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        vo3 vo3Var = this.L1;
        try {
            try {
                if (this.O1) {
                    j();
                    if (vo3Var != null) {
                        vo3Var.b();
                        return;
                    }
                    return;
                }
                m();
                if (vo3Var != null) {
                    vo3Var.b();
                }
            } catch (Throwable th) {
                if (vo3Var != null) {
                    vo3Var.b();
                }
                throw th;
            }
        } catch (CallbackException e) {
            throw e;
        } catch (Throwable th2) {
            if (Log.isLoggable("DecodeJob", 3)) {
                Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.O1 + ", stage: " + ih1.A(this.Q1), th2);
            }
            if (this.Q1 != 5) {
                this.b.add(th2);
                j();
            }
            if (!this.O1) {
                throw th2;
            }
            throw th2;
        }
    }
}
