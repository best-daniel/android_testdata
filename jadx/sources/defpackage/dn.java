package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dn implements ni5 {
    public final zk a;
    public final Object b = new Object();
    public boolean c;
    public final bn d;

    public dn(zk zkVar) {
        this.a = zkVar;
        bn bnVar = new bn();
        this.d = bnVar;
        if (zkVar.isAttachedToWindow()) {
            Context context = zkVar.getContext();
            if (!this.c) {
                context.getApplicationContext().registerComponentCallbacks(bnVar);
                this.c = true;
            }
        }
        zkVar.addOnAttachStateChangeListener(new cn(this, 0));
    }

    @Override // defpackage.ni5
    public final void a(pi5 pi5Var) {
        synchronized (this.b) {
            if (!pi5Var.s) {
                pi5Var.s = true;
                pi5Var.b();
            }
        }
    }

    @Override // defpackage.ni5
    public final pi5 b() {
        pi5 pi5Var;
        synchronized (this.b) {
            this.a.getUniqueDrawingId();
            pi5Var = new pi5(new ti5());
        }
        return pi5Var;
    }
}
