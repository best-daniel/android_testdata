package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cf3 implements xh3 {
    public final lh3 a;

    public cf3(lh3 lh3Var) {
        this.a = lh3Var;
    }

    @Override // defpackage.xh3
    public final lh3 t() {
        return this.a;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.a + ')';
    }
}
