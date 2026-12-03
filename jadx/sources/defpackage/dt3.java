package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dt3 {
    public final Context a;
    public final t53 b;
    public final mcc c;
    public final mnf d;
    public final hx3 e;
    public final yt2 f;
    public final b66 g;
    public final nn6 h;
    public final v7 i;
    public final hxb j;
    public final LogSessionId k;
    public final boolean l;
    public final pm7 m;
    public final String n;
    public final ru4 o = new ru4();
    public final vz9 p = new vz9(this, 17);
    public ycc q;

    public dt3(Context context, t53 t53Var, mcc mccVar, mnf mnfVar, hx3 hx3Var, yt2 yt2Var, b66 b66Var, nn6 nn6Var, v7 v7Var, hxb hxbVar, LogSessionId logSessionId, boolean z, pm7 pm7Var, String str) {
        this.a = context;
        this.b = t53Var;
        this.c = mccVar;
        this.d = mnfVar;
        this.e = hx3Var;
        this.f = yt2Var;
        this.g = b66Var;
        this.h = nn6Var;
        this.i = v7Var;
        this.j = hxbVar;
        this.k = logSessionId;
        this.m = pm7Var;
        this.n = str;
        this.l = z;
    }

    public final void a() {
        ycc yccVar = this.q;
        if (yccVar != null) {
            synchronized (yccVar.s) {
                try {
                    if (yccVar.B) {
                        return;
                    }
                    yccVar.d();
                    yccVar.i.c(4, 1, null, 0).b();
                    yccVar.o.b();
                    yccVar.o.d();
                    RuntimeException runtimeException = yccVar.y;
                    if (runtimeException != null) {
                        throw runtimeException;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final int b(td0 td0Var) {
        int i;
        ycc yccVar = this.q;
        if (yccVar == null) {
            return 0;
        }
        synchronized (yccVar.q) {
            try {
                i = yccVar.z;
                if (i == 2) {
                    td0Var.b = yccVar.A;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }
}
