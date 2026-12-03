package androidx.concurrent.futures;

import defpackage.q91;
import defpackage.zt9;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public Object a;
    public q91 b;
    public zt9 c;
    public boolean d;

    public final boolean a(Object obj) {
        this.d = true;
        q91 q91Var = this.b;
        boolean z = q91Var != null && q91Var.b.k(obj);
        if (z) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
        return z;
    }

    public final void b() {
        this.d = true;
        q91 q91Var = this.b;
        if (q91Var == null || !q91Var.b.cancel(true)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final boolean c(Throwable th) {
        this.d = true;
        q91 q91Var = this.b;
        boolean z = q91Var != null && q91Var.b.l(th);
        if (z) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
        return z;
    }

    public final void finalize() {
        zt9 zt9Var;
        q91 q91Var = this.b;
        if (q91Var != null && !q91Var.b.isDone()) {
            q91Var.c(new CallbackToFutureAdapter$FutureGarbageCollectedException("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a));
        }
        if (this.d || (zt9Var = this.c) == null) {
            return;
        }
        zt9Var.k(null);
    }
}
