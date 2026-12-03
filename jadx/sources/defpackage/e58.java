package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e58 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ float b;
    public final /* synthetic */ gqc c;

    public /* synthetic */ e58(gqc gqcVar, float f, int i) {
        this.a = i;
        this.c = gqcVar;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        float f = this.b;
        gqc gqcVar = this.c;
        switch (i) {
            case 0:
                ((i58) ((o26) gqcVar).b).d.d(f);
                break;
            default:
                ((g7b) ((zq) gqcVar).c).d.d(f);
                break;
        }
    }
}
