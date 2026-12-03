package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dz9 implements x25 {
    public final /* synthetic */ int a;
    public final /* synthetic */ mz9 b;

    public /* synthetic */ dz9(mz9 mz9Var, int i) {
        this.a = i;
        this.b = mz9Var;
    }

    @Override // defpackage.x25
    public final Object emit(Object obj, jf3 jf3Var) {
        int i = this.a;
        iic iicVar = iic.a;
        mz9 mz9Var = this.b;
        switch (i) {
            case 0:
                ((Boolean) obj).getClass();
                mz9Var.l();
                break;
            default:
                mz9Var.k();
                break;
        }
        return iicVar;
    }
}
