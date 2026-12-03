package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g58 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ gqc d;

    public /* synthetic */ g58(gqc gqcVar, long j, boolean z, int i) {
        this.a = i;
        this.d = gqcVar;
        this.b = j;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        boolean z = this.c;
        long j = this.b;
        gqc gqcVar = this.d;
        switch (i) {
            case 0:
                ((i58) ((o26) gqcVar).b).d.c(j, z);
                break;
            default:
                ((g7b) ((zq) gqcVar).c).d.c(j, z);
                break;
        }
    }
}
