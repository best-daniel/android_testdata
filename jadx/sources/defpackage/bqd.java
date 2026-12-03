package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bqd implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ iqd b;
    public final /* synthetic */ oo6 c;
    public final /* synthetic */ gqd d;

    public /* synthetic */ bqd(iqd iqdVar, oo6 oo6Var, gqd gqdVar, int i) {
        this.a = i;
        this.b = iqdVar;
        this.c = oo6Var;
        this.d = gqdVar;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        int i = this.a;
        gqd gqdVar = this.d;
        oo6 oo6Var = this.c;
        iqd iqdVar = this.b;
        switch (i) {
            case 0:
                iqdVar.f(oo6Var, gqdVar);
                break;
            default:
                iqdVar.f(oo6Var, gqdVar);
                break;
        }
    }
}
