package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f39 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ grc b;

    public /* synthetic */ f39(grc grcVar, int i) {
        this.a = i;
        this.b = grcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        grc grcVar = this.b;
        switch (i) {
            case 0:
                grcVar.e();
                break;
            case 1:
                grcVar.d();
                break;
            default:
                grcVar.b();
                break;
        }
    }
}
