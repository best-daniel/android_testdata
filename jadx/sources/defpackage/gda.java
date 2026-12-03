package defpackage;

import android.app.PendingIntent;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gda {
    public final xh3 a;
    public ekb b;
    public wr9 c;
    public cda d;
    public boolean e;
    public boolean f;

    public gda(xh3 xh3Var) {
        this.a = xh3Var;
    }

    public final void a() throws PendingIntent.CanceledException {
        this.f = true;
        ekb ekbVar = this.b;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        wr9 wr9Var = this.c;
        if (wr9Var != null) {
            wr9Var.invoke();
        }
    }
}
