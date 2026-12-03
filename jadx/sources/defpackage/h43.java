package defpackage;

import android.os.CancellationSignal;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h43 implements CancellationSignal.OnCancelListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h43(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((ekb) obj).cancel(null);
                break;
            default:
                l3c l3cVar = (l3c) obj;
                if (l3cVar != null) {
                    t17 t17Var = l3cVar.d;
                    if (t17Var != null) {
                        t17Var.e(p5c.b);
                    }
                    t17 t17Var2 = l3cVar.d;
                    if (t17Var2 != null) {
                        t17Var2.f(p5c.b);
                    }
                }
                break;
        }
    }
}
