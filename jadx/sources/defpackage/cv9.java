package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class cv9 extends rp0 {
    public cv9(jf3 jf3Var) {
        super(jf3Var);
        if (jf3Var == null || jf3Var.getContext() == ym4.a) {
            return;
        }
        oq3.n("Coroutines with restricted suspension must have EmptyCoroutineContext");
        throw null;
    }

    @Override // defpackage.jf3
    public final lh3 getContext() {
        return ym4.a;
    }
}
