package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dc1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ jc1 b;
    public final /* synthetic */ mt9 c;

    public /* synthetic */ dc1(jc1 jc1Var, ic1 ic1Var, mt9 mt9Var, int i) {
        this.a = i;
        this.b = jc1Var;
        this.c = mt9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.e(ic1.d(this.c));
                break;
            default:
                this.b.a(ic1.d(this.c));
                break;
        }
    }
}
