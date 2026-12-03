package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dl1 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ w4b b;

    public /* synthetic */ dl1(w4b w4bVar, int i) {
        this.a = i;
        this.b = w4bVar;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        w4b w4bVar = this.b;
        switch (i) {
            case 0:
                return (y4b) ((c34) w4bVar.d.j).getValue();
            default:
                return w4bVar.c;
        }
    }
}
