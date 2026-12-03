package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hpc extends mv6 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ cp5[] b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hpc(cp5[] cp5VarArr, int i) {
        super(2);
        this.a = i;
        this.b = cp5VarArr;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        cp5[] cp5VarArr = this.b;
        switch (i) {
            case 0:
                return Float.valueOf(ekd.b((o09) obj, true, cp5VarArr, ((Number) obj2).floatValue()));
            default:
                return Float.valueOf(ekd.b((o09) obj, false, cp5VarArr, ((Number) obj2).floatValue()));
        }
    }
}
