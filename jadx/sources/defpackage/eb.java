package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class eb {
    public final bk a;
    public final Set b;
    public uuc c;
    public final q80 d;

    public eb(bk bkVar, Set set, xh3 xh3Var, c08 c08Var) {
        bkVar.getClass();
        xh3Var.getClass();
        this.a = bkVar;
        this.b = set;
        this.d = new q80(xh3Var, new m8(1, c08Var, this));
        wye.e(xh3Var, null, null, new db(this, (jf3) null, 0), 3);
    }

    public final o78 a() {
        q80 q80Var = this.d;
        synchronized (q80Var.f) {
            try {
                if (q80Var.c) {
                    return null;
                }
                int i = q80Var.b + 1;
                q80Var.b = i;
                if (i == 1) {
                    ekb ekbVar = (ekb) q80Var.g;
                    if (ekbVar != null) {
                        ekbVar.cancel(null);
                    }
                    q80Var.g = null;
                }
                return new o78(q80Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object b(kf3 kf3Var) {
        int i = 2;
        Object objG = pj1.g(this.a.t, new p8(i, null, i), kf3Var);
        iic iicVar = iic.a;
        zh3 zh3Var = zh3.a;
        if (objG != zh3Var) {
            objG = iicVar;
        }
        return objG == zh3Var ? objG : iicVar;
    }

    public final void c() {
        this.d.release();
        this.a.a();
    }

    public final iic d(uuc uucVar, o78 o78Var) {
        iic iicVar = iic.a;
        uuc uucVar2 = this.c;
        this.c = uucVar;
        jf3 jf3Var = null;
        if (uucVar2 != null) {
            uucVar2.a(null);
        }
        clb clbVar = this.a.t;
        synchronized (uucVar.e) {
            if (uucVar.f) {
                o78Var.b();
            } else {
                uucVar.k = wye.e(uucVar.c, null, null, new s6b(clbVar, uucVar, jf3Var, 10), 3);
                uucVar.l = o78Var;
            }
        }
        return iicVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActiveCamera(cameraId=");
        sb.append((Object) te1.b(this.a.a));
        sb.append(")@");
        int iHashCode = hashCode();
        g5f.b(16);
        String string = Integer.toString(iHashCode, 16);
        string.getClass();
        sb.append(string);
        return sb.toString();
    }
}
