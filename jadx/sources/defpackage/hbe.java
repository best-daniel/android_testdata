package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hbe implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ sbe b;

    public /* synthetic */ hbe(sbe sbeVar, int i) {
        this.a = i;
        this.b = sbeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                sbe sbeVar = this.b;
                sbeVar.q = null;
                sbeVar.j.a(2, "CONNECTING after backoff");
                sbeVar.g(l2e.a);
                sbeVar.f();
                break;
            case 1:
                sbe sbeVar2 = this.b;
                if (sbeVar2.x.a == l2e.d) {
                    sbeVar2.j.a(2, "CONNECTING as requested");
                    sbeVar2.g(l2e.a);
                    sbeVar2.f();
                }
                break;
            default:
                sbe sbeVar3 = this.b;
                sbeVar3.j.a(2, "Terminated");
                sce sceVar = sbeVar3.d.b.j;
                sceVar.A.remove(sbeVar3);
                sceVar.k();
                break;
        }
    }
}
