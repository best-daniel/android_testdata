package defpackage;

import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.engine.a;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ep4 {
    public static final boolean h = Log.isLoggable("Engine", 2);
    public final gp3 a;
    public final uue b;
    public final em7 c;
    public final x23 d;
    public final lx0 e;
    public final jn f;
    public final b20 g;

    public ep4(em7 em7Var, o26 o26Var, rf5 rf5Var, rf5 rf5Var2, rf5 rf5Var3, rf5 rf5Var4) {
        this.c = em7Var;
        dp4 dp4Var = new dp4(o26Var);
        b20 b20Var = new b20(7);
        this.g = b20Var;
        synchronized (this) {
            synchronized (b20Var) {
                b20Var.c = this;
            }
        }
        this.b = new uue();
        this.a = new gp3(1);
        x23 x23Var = new x23();
        x23Var.g = o0f.d(150, new vz9(x23Var, 23));
        x23Var.a = rf5Var;
        x23Var.b = rf5Var2;
        x23Var.c = rf5Var3;
        x23Var.d = rf5Var4;
        x23Var.e = this;
        x23Var.f = this;
        this.d = x23Var;
        this.f = new jn(dp4Var);
        this.e = new lx0(5);
        em7Var.d = this;
    }

    public static void c(String str, long j, rp4 rp4Var) {
        StringBuilder sbL = ih1.l(str, " in ");
        sbL.append(di7.a(j));
        sbL.append("ms, key: ");
        sbL.append(rp4Var);
        Log.v("Engine", sbL.toString());
    }

    public static void f(fu9 fu9Var) {
        if (fu9Var instanceof sp4) {
            ((sp4) fu9Var).d();
        } else {
            oq3.n("Cannot release anything but an EngineResource");
        }
    }

    public final zr2 a(of5 of5Var, Object obj, rq6 rq6Var, int i, int i2, Class cls, Class cls2, ca9 ca9Var, b84 b84Var, h61 h61Var, boolean z, boolean z2, tm8 tm8Var, boolean z3, boolean z4, l7b l7bVar, o74 o74Var) {
        long jElapsedRealtimeNanos;
        if (h) {
            int i3 = di7.b;
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        } else {
            jElapsedRealtimeNanos = 0;
        }
        this.b.getClass();
        rp4 rp4Var = new rp4(obj, rq6Var, i, i2, h61Var, cls, cls2, tm8Var);
        synchronized (this) {
            try {
                sp4 sp4VarB = b(rp4Var, z3, jElapsedRealtimeNanos);
                if (sp4VarB == null) {
                    return g(of5Var, obj, rq6Var, i, i2, cls, cls2, ca9Var, b84Var, h61Var, z, z2, tm8Var, z3, z4, l7bVar, o74Var, rp4Var, jElapsedRealtimeNanos);
                }
                l7bVar.i(sp4VarB, 5);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final sp4 b(rp4 rp4Var, boolean z, long j) {
        sp4 sp4Var;
        Object obj;
        ep4 ep4Var;
        rp4 rp4Var2;
        sp4 sp4Var2;
        if (z) {
            b20 b20Var = this.g;
            synchronized (b20Var) {
                hb hbVar = (hb) ((HashMap) b20Var.a).get(rp4Var);
                if (hbVar == null) {
                    sp4Var = null;
                } else {
                    sp4Var = (sp4) hbVar.get();
                    if (sp4Var == null) {
                        b20Var.u(hbVar);
                    }
                }
            }
            if (sp4Var != null) {
                sp4Var.b();
            }
            if (sp4Var != null) {
                if (h) {
                    c("Loaded resource from active resources", j, rp4Var);
                }
                return sp4Var;
            }
            em7 em7Var = this.c;
            synchronized (em7Var) {
                dm7 dm7Var = (dm7) ((LinkedHashMap) em7Var.c).remove(rp4Var);
                if (dm7Var == null) {
                    obj = null;
                } else {
                    em7Var.b -= (long) dm7Var.b;
                    obj = dm7Var.a;
                }
            }
            fu9 fu9Var = (fu9) obj;
            if (fu9Var == null) {
                ep4Var = this;
                rp4Var2 = rp4Var;
                sp4Var2 = null;
            } else if (fu9Var instanceof sp4) {
                sp4Var2 = (sp4) fu9Var;
                ep4Var = this;
                rp4Var2 = rp4Var;
            } else {
                ep4Var = this;
                rp4Var2 = rp4Var;
                sp4Var2 = new sp4(fu9Var, true, true, rp4Var2, ep4Var);
            }
            if (sp4Var2 != null) {
                sp4Var2.b();
                ep4Var.g.e(rp4Var2, sp4Var2);
            }
            if (sp4Var2 != null) {
                if (h) {
                    c("Loaded resource from cache", j, rp4Var2);
                }
                return sp4Var2;
            }
        }
        return null;
    }

    public final synchronized void d(qp4 qp4Var, rp4 rp4Var, sp4 sp4Var) {
        if (sp4Var != null) {
            try {
                if (sp4Var.a) {
                    this.g.e(rp4Var, sp4Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        gp3 gp3Var = this.a;
        gp3Var.getClass();
        qp4Var.getClass();
        HashMap map = gp3Var.a;
        if (qp4Var == map.get(rp4Var)) {
            map.remove(rp4Var);
        }
    }

    public final void e(rq6 rq6Var, sp4 sp4Var) {
        b20 b20Var = this.g;
        synchronized (b20Var) {
            hb hbVar = (hb) ((HashMap) b20Var.a).remove(rq6Var);
            if (hbVar != null) {
                hbVar.c = null;
                hbVar.clear();
            }
        }
        if (sp4Var.a) {
        } else {
            this.e.s(sp4Var, false);
        }
    }

    public final zr2 g(of5 of5Var, Object obj, rq6 rq6Var, int i, int i2, Class cls, Class cls2, ca9 ca9Var, b84 b84Var, h61 h61Var, boolean z, boolean z2, tm8 tm8Var, boolean z3, boolean z4, l7b l7bVar, Executor executor, rp4 rp4Var, long j) {
        rf5 rf5Var;
        qp4 qp4Var = (qp4) this.a.a.get(rp4Var);
        if (qp4Var != null) {
            qp4Var.a(l7bVar, executor);
            if (h) {
                c("Added to existing load", j, rp4Var);
            }
            return new zr2(this, l7bVar, qp4Var);
        }
        qp4 qp4Var2 = (qp4) ((zr2) this.d.g).f();
        synchronized (qp4Var2) {
            qp4Var2.Z = rp4Var;
            qp4Var2.y1 = z3;
            qp4Var2.z1 = z4;
        }
        jn jnVar = this.f;
        a aVar = (a) ((zr2) jnVar.d).f();
        int i3 = jnVar.b;
        jnVar.b = i3 + 1;
        vq3 vq3Var = aVar.a;
        dp4 dp4Var = aVar.d;
        vq3Var.c = of5Var;
        vq3Var.d = obj;
        vq3Var.n = rq6Var;
        vq3Var.e = i;
        vq3Var.f = i2;
        vq3Var.p = b84Var;
        vq3Var.g = cls;
        vq3Var.h = dp4Var;
        vq3Var.k = cls2;
        vq3Var.o = ca9Var;
        vq3Var.i = tm8Var;
        vq3Var.j = h61Var;
        vq3Var.q = z;
        vq3Var.r = z2;
        aVar.X = of5Var;
        aVar.Y = rq6Var;
        aVar.Z = ca9Var;
        aVar.y1 = rp4Var;
        aVar.z1 = i;
        aVar.A1 = i2;
        aVar.B1 = b84Var;
        aVar.C1 = tm8Var;
        aVar.D1 = qp4Var2;
        aVar.E1 = i3;
        aVar.R1 = 1;
        aVar.G1 = obj;
        gp3 gp3Var = this.a;
        gp3Var.getClass();
        gp3Var.a.put(rp4Var, qp4Var2);
        qp4Var2.a(l7bVar, executor);
        synchronized (qp4Var2) {
            qp4Var2.G1 = aVar;
            int iH = aVar.h(1);
            if (iH == 2 || iH == 3) {
                rf5Var = qp4Var2.f;
            } else {
                rf5Var = qp4Var2.z1 ? qp4Var2.X : qp4Var2.g;
            }
            rf5Var.execute(aVar);
        }
        if (h) {
            c("Started new load", j, rp4Var);
        }
        return new zr2(this, l7bVar, qp4Var2);
    }
}
