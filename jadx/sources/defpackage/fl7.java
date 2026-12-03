package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fl7 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ j2c b;

    public /* synthetic */ fl7(j2c j2cVar, int i) {
        this.a = i;
        this.b = j2cVar;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        iic iicVar = iic.a;
        j2c j2cVar = this.b;
        switch (i) {
            case 0:
                j2cVar.f();
                break;
            default:
                j2cVar.onCancel();
                break;
        }
        return iicVar;
    }
}
