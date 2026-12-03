package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bk extends CameraDevice.StateCallback {
    public final String a;
    public final gf1 b;
    public final int c;
    public final long d;
    public final oxb e;
    public final rb1 f;
    public final ob1 g;
    public final vb1 h;
    public final f7c i;
    public final af0 j;
    public final CameraDevice.StateCallback k;
    public final pz0 l;
    public final int m;
    public final Object n;
    public boolean o;
    public ak p;
    public final CountDownLatch q;
    public final long r;
    public m8c s;
    public final clb t;

    public bk(String str, gf1 gf1Var, int i, long j, oxb oxbVar, rb1 rb1Var, ob1 ob1Var, vb1 vb1Var, f7c f7cVar, af0 af0Var, CameraDevice.StateCallback stateCallback, pz0 pz0Var) {
        str.getClass();
        gf1Var.getClass();
        oxbVar.getClass();
        rb1Var.getClass();
        ob1Var.getClass();
        vb1Var.getClass();
        f7cVar.getClass();
        af0Var.getClass();
        this.a = str;
        this.b = gf1Var;
        this.c = i;
        this.d = j;
        this.e = oxbVar;
        this.f = rb1Var;
        this.g = ob1Var;
        this.h = vb1Var;
        this.i = f7cVar;
        this.j = af0Var;
        this.k = stateCallback;
        this.l = pz0Var;
        f90 f90Var = tuc.b;
        f90Var.getClass();
        this.m = f90.b.incrementAndGet(f90Var);
        this.n = new Object();
        this.q = new CountDownLatch(1);
        this.t = anf.a(ch1.a);
        Log.i("CXCP", "Opening " + ((Object) te1.b(str)));
        this.r = i != 1 ? SystemClock.elapsedRealtimeNanos() : j;
    }

    public static void d(vb1 vb1Var, String str) {
        vb1Var.getClass();
        str.getClass();
        vb1Var.b.getClass();
    }

    public final void a() {
        rg1 rg1Var = (rg1) this.t.getValue();
        rd1 rd1Var = rg1Var instanceof wg1 ? ((wg1) rg1Var).a : null;
        b(rd1Var != null ? (CameraDevice) rd1Var.l(yo9.a(CameraDevice.class)) : null, new ak(wt2.a, null, null, 14));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0023  */
    public final void b(CameraDevice cameraDevice, ak akVar) {
        rg1 rg1Var = (rg1) this.t.getValue();
        rd1 rd1Var = rg1Var instanceof wg1 ? ((wg1) rg1Var).a : null;
        synchronized (this.n) {
            if (this.p == null) {
                this.p = akVar;
                if (this.o) {
                    akVar = null;
                }
            } else {
                akVar = null;
            }
        }
        if (akVar != null) {
            ae1 ae1Var = akVar.c;
            if (ae1Var != null && akVar.a != wt2.f) {
                this.f.a(this.a, ae1Var.a, false);
            }
            this.t.k(null, new vg1(akVar.c));
            if (akVar.a != wt2.c) {
                d(this.h, this.a);
                ob1 ob1Var = this.g;
                af0 af0Var = this.j;
                d(this.h, this.a);
                ob1Var.a(rd1Var, cameraDevice, this, af0Var);
            }
            this.t.k(null, c(akVar));
        }
    }

    public final ug1 c(ak akVar) {
        this.e.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        m8c m8cVar = this.s;
        long j = akVar.b;
        bf4 bf4Var = m8cVar != null ? new bf4(m8cVar.a - this.d) : null;
        bf4 bf4Var2 = m8cVar != null ? new bf4(m8cVar.a - this.r) : null;
        bf4 bf4Var3 = m8cVar == null ? null : new bf4(j - m8cVar.a);
        long j2 = jElapsedRealtimeNanos - j;
        wt2 wt2Var = akVar.a;
        int i = this.c - 1;
        return new ug1(this.a, wt2Var, Integer.valueOf(i), bf4Var, akVar.d, bf4Var2, bf4Var3, new bf4(j2), akVar.c);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        cameraDevice.getClass();
        if (!rg6.d(cameraDevice.getId(), this.a)) {
            oq3.j("Check failed.");
            return;
        }
        Log.d("CXCP", ((Object) te1.b(this.a)) + ": onClosed");
        this.q.countDown();
        synchronized (this.n) {
        }
        Trace.beginSection(((Object) te1.b(this.a)) + "#onFinalized");
        Log.d("CXCP", this + ": onFinalized");
        b(cameraDevice, new ak(wt2.c, null, null, 14));
        CameraDevice.StateCallback stateCallback = this.k;
        if (stateCallback != null) {
            stateCallback.onClosed(cameraDevice);
        }
        Trace.endSection();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        cameraDevice.getClass();
        String id = cameraDevice.getId();
        String str = this.a;
        if (!rg6.d(id, str)) {
            oq3.j("Check failed.");
            return;
        }
        Trace.beginSection(((Object) te1.b(str)) + "#onDisconnected");
        Log.d("CXCP", ((Object) te1.b(str)) + ": onDisconnected");
        this.q.countDown();
        b(cameraDevice, new ak(wt2.d, new ae1(6), null, 10));
        CameraDevice.StateCallback stateCallback = this.k;
        if (stateCallback != null) {
            stateCallback.onDisconnected(cameraDevice);
        }
        Trace.endSection();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        cameraDevice.getClass();
        String id = cameraDevice.getId();
        String str = this.a;
        if (!rg6.d(id, str)) {
            oq3.j("Check failed.");
            return;
        }
        Trace.beginSection(((Object) te1.b(str)) + "#onError-" + i);
        Log.d("CXCP", ((Object) te1.b(str)) + ": onError " + i);
        this.q.countDown();
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    i2 = 4;
                    if (i != 4) {
                        i2 = 5;
                        if (i != 5) {
                            oq3.n(oe9.j(i, "Unexpected StateCallback error code: "));
                            return;
                        }
                    }
                }
            }
        }
        b(cameraDevice, new ak(wt2.e, new ae1(i2), null, 10));
        CameraDevice.StateCallback stateCallback = this.k;
        if (stateCallback != null) {
            stateCallback.onError(cameraDevice, i);
        }
        Trace.endSection();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        String strH;
        ak akVar;
        ak akVar2;
        cameraDevice.getClass();
        if (!rg6.d(cameraDevice.getId(), this.a)) {
            oq3.j("Check failed.");
            return;
        }
        this.e.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        this.s = new m8c(jElapsedRealtimeNanos);
        Trace.beginSection(((Object) te1.b(this.a)) + "#onOpened");
        long j = jElapsedRealtimeNanos - this.r;
        long j2 = jElapsedRealtimeNanos - this.d;
        int i = this.c;
        String str = this.a;
        jf3 jf3Var = null;
        if (i == 1) {
            StringBuilder sb = new StringBuilder("Opened ");
            sb.append((Object) te1.b(str));
            sb.append(" in ");
            strH = hh3.o(new Object[]{Double.valueOf(j / 1000000.0d)}, 1, null, "%.3f ms", sb);
        } else {
            StringBuilder sb2 = new StringBuilder("Opened ");
            sb2.append((Object) te1.b(str));
            sb2.append(" in ");
            sb2.append(String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{Double.valueOf(j / 1000000.0d)}, 1)));
            sb2.append(" (");
            sb2.append(String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{Double.valueOf(j2 / 1000000.0d)}, 1)));
            sb2.append(" total) after ");
            strH = ch0.h(this.c, " attempts.", sb2);
        }
        Log.i("CXCP", strH);
        synchronized (this.n) {
            akVar = this.p;
            if (akVar == null) {
                this.o = true;
            }
        }
        CameraDevice.StateCallback stateCallback = this.k;
        if (stateCallback != null) {
            stateCallback.onOpened(cameraDevice);
        }
        if (akVar != null) {
            ob1 ob1Var = this.g;
            af0 af0Var = this.j;
            d(this.h, this.a);
            d(this.h, this.a);
            ob1Var.a(null, cameraDevice, this, af0Var);
            return;
        }
        wj wjVar = new wj(this.b, cameraDevice, this.a, this.f, this.l, this.i);
        af0 af0Var2 = this.j;
        af0Var2.getClass();
        if (Build.VERSION.SDK_INT >= 30) {
            synchronized (af0Var2.c) {
                af0Var2.e.add(wjVar);
                bf0 bf0VarA = af0Var2.a();
                if (bf0VarA != null) {
                    uf5 uf5Var = af0Var2.b;
                    cf3 cf3Var = af0Var2.a;
                    m6 m6Var = new m6(wjVar, bf0VarA, jf3Var, 16);
                    uf5Var.getClass();
                    cf3Var.getClass();
                    wye.e(cf3Var, null, bi3.d, new er5(uf5Var, m6Var, jf3Var, 11), 1);
                }
            }
        }
        this.t.k(null, new wg1(wjVar));
        synchronized (this.n) {
            this.o = false;
            akVar2 = this.p;
        }
        if (akVar2 != null) {
            this.t.k(null, new vg1(akVar2.c));
            ob1 ob1Var2 = this.g;
            af0 af0Var3 = this.j;
            d(this.h, this.a);
            d(this.h, this.a);
            ob1Var2.a(wjVar, cameraDevice, this, af0Var3);
            this.t.k(null, c(akVar2));
        }
        Trace.endSection();
    }

    public final String toString() {
        return "CameraState-" + this.m;
    }
}
