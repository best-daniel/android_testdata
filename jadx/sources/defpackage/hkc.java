package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hkc implements ze9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ikc b;

    public /* synthetic */ hkc(ikc ikcVar, int i) {
        this.a = i;
        this.b = ikcVar;
    }

    @Override // defpackage.ze9
    public final Object get() {
        int i = this.a;
        ikc ikcVar = this.b;
        switch (i) {
            case 0:
                return (oe1) ikcVar.a.invoke(((ke1) ikcVar.d.getValue()).a);
            default:
                return ((ke1) ikcVar.d.getValue()).b;
        }
    }
}
