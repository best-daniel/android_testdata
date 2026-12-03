package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cl4 implements Runnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ dl4 b;

    public /* synthetic */ cl4(dl4 dl4Var) {
        this.b = dl4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        dl4 dl4Var = this.b;
        switch (i) {
            case 0:
                dl4Var.a.c();
                break;
            default:
                dl4Var.a.b();
                break;
        }
    }

    public /* synthetic */ cl4(dl4 dl4Var, Throwable th) {
        this.b = dl4Var;
    }
}
