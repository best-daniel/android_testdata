package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class htb implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ jtb b;
    public final /* synthetic */ ak0 c;

    public /* synthetic */ htb(jtb jtbVar, ak0 ak0Var, int i) {
        this.a = i;
        this.b = jtbVar;
        this.c = ak0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        ak0 ak0Var = this.c;
        jtb jtbVar = this.b;
        switch (i) {
            case 0:
                jtbVar.d(ak0Var);
                break;
            default:
                jtbVar.d(ak0Var);
                break;
        }
    }
}
