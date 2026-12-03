package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g2 implements jh3 {
    public final kh3 a;

    public g2(kh3 kh3Var) {
        kh3Var.getClass();
        this.a = kh3Var;
    }

    @Override // defpackage.lh3
    public final Object fold(Object obj, bb5 bb5Var) {
        return bb5Var.invoke(obj, this);
    }

    @Override // defpackage.lh3
    public /* bridge */ jh3 get(kh3 kh3Var) {
        return jkf.j(this, kh3Var);
    }

    @Override // defpackage.jh3
    public final kh3 getKey() {
        return this.a;
    }

    @Override // defpackage.lh3
    public /* bridge */ lh3 minusKey(kh3 kh3Var) {
        return jkf.q(this, kh3Var);
    }

    @Override // defpackage.lh3
    public final /* bridge */ lh3 plus(lh3 lh3Var) {
        return jkf.u(this, lh3Var);
    }
}
