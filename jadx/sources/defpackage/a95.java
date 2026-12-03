package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a95 implements xa5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ iw4 b;

    public /* synthetic */ a95(iw4 iw4Var, int i) {
        this.a = i;
        this.b = iw4Var;
    }

    @Override // defpackage.xa5
    public final Object apply(Object obj) {
        int i = this.a;
        iw4 iw4Var = this.b;
        switch (i) {
            case 0:
                e95 e95Var = (e95) iw4Var;
                wac wacVar = (wac) obj;
                if (wacVar == null) {
                    return null;
                }
                if ((e95Var.b & 2048) == 0 || !bu2.f(wacVar.g)) {
                    return wacVar;
                }
                return null;
            default:
                t38 t38Var = (t38) iw4Var;
                wac wacVar2 = (wac) obj;
                if (wacVar2 == null) {
                    return null;
                }
                if ((t38Var.b & 1024) == 0 || !bu2.f(wacVar2.g)) {
                    return wacVar2;
                }
                return null;
        }
    }
}
