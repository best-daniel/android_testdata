package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ia4 implements lh3 {
    public final /* synthetic */ lh3 a;
    public final Throwable b;

    public ia4(lh3 lh3Var, Throwable th) {
        this.a = lh3Var;
        this.b = th;
    }

    @Override // defpackage.lh3
    public final Object fold(Object obj, bb5 bb5Var) {
        return this.a.fold(obj, bb5Var);
    }

    @Override // defpackage.lh3
    public final jh3 get(kh3 kh3Var) {
        return this.a.get(kh3Var);
    }

    @Override // defpackage.lh3
    public final lh3 minusKey(kh3 kh3Var) {
        return this.a.minusKey(kh3Var);
    }

    @Override // defpackage.lh3
    public final lh3 plus(lh3 lh3Var) {
        return this.a.plus(lh3Var);
    }
}
