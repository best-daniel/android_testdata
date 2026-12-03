package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dj1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ q34 b;

    public /* synthetic */ dj1(q34 q34Var, int i) {
        this.a = i;
        this.b = q34Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        q34 q34Var = this.b;
        switch (i) {
            case 0:
                q34Var.p();
                break;
            case 1:
                if (q34Var != null) {
                    q34Var.p();
                }
                break;
            case 2:
                if (q34Var != null) {
                    q34Var.p();
                }
                break;
            case 3:
                q34Var.p();
                break;
            default:
                q34Var.p();
                break;
        }
    }
}
