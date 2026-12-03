package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cx6 extends t08 implements ks8 {
    public float C1;
    public boolean D1;

    @Override // defpackage.ks8
    public final Object b(p24 p24Var, Object obj) {
        x1a x1aVar = obj instanceof x1a ? (x1a) obj : null;
        if (x1aVar == null) {
            x1aVar = new x1a();
        }
        x1aVar.a = this.C1;
        x1aVar.b = this.D1;
        return x1aVar;
    }
}
